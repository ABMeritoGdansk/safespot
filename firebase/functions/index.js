const { onDocumentCreated } = require("firebase-functions/v2/firestore");
const { initializeApp } = require("firebase-admin/app");
const { getFirestore } = require("firebase-admin/firestore");
const { getMessaging } = require("firebase-admin/messaging");
const { logger } = require("firebase-functions");
const { notificationFor, isQuietNow } = require("./push");

initializeApp();

const EARTH_METERS = 6_371_000;

exports.onSightingCreated = onDocumentCreated(
  {
    document: "sightings/{sightingId}",
    region: "europe-central2",
  },
  async (event) => {
    const sighting = event.data?.data();
    if (!sighting || sighting.workspaceId !== "dziki-w-gdansku") {
      return;
    }
    const notification = notificationFor(sighting.category);
    if (!notification) {
      return;
    }
    const latitude = sighting.latitude;
    const longitude = sighting.longitude;
    if (typeof latitude !== "number" || typeof longitude !== "number") {
      return;
    }
    const authorId = String(event.params.sightingId).split("_")[0];
    const snapshot = await getFirestore().collection("watches").where("enabled", "==", true).get();
    const targets = [];
    const now = new Date();
    let quietSkipped = 0;
    snapshot.forEach((doc) => {
      if (doc.id === authorId) {
        return;
      }
      const watch = doc.data();
      if (!insideWatch(latitude, longitude, watch)) {
        return;
      }
      if (isQuietNow(watch, now)) {
        quietSkipped += 1;
        return;
      }
      targets.push({ id: doc.id, token: watch.token });
    });
    if (quietSkipped > 0) {
      logger.info("Pominięto telefony w cichych godzinach", { skipped: quietSkipped });
    }
    if (targets.length === 0) {
      return;
    }
    const messaging = getMessaging();
    for (let offset = 0; offset < targets.length; offset += 500) {
      const chunk = targets.slice(offset, offset + 500);
      const result = await messaging.sendEachForMulticast({
        tokens: chunk.map((target) => target.token),
        notification,
        android: {
          priority: "high",
          notification: {
            channelId: "sightings",
          },
        },
      });
      const stale = [];
      result.responses.forEach((response, index) => {
        const code = response.error?.code;
        if (
          code === "messaging/registration-token-not-registered" ||
          code === "messaging/invalid-registration-token"
        ) {
          stale.push(chunk[index].id);
        }
      });
      await Promise.all(
        stale.map((id) => getFirestore().collection("watches").doc(id).set({ enabled: false }, { merge: true })),
      );
      logger.info("Wysłano powiadomienia", { sent: chunk.length, failed: result.failureCount });
    }
  },
);

function insideWatch(latitude, longitude, watch) {
  if (typeof watch.token !== "string" || watch.token.length < 20) {
    return false;
  }
  if (typeof watch.latitude !== "number" || typeof watch.longitude !== "number") {
    return false;
  }
  if (typeof watch.radiusMeters !== "number") {
    return false;
  }
  return distanceMeters(latitude, longitude, watch.latitude, watch.longitude) <= watch.radiusMeters;
}

function distanceMeters(lat1, lon1, lat2, lon2) {
  const r1 = (lat1 * Math.PI) / 180;
  const r2 = (lat2 * Math.PI) / 180;
  const dLat = ((lat2 - lat1) * Math.PI) / 180;
  const dLon = ((lon2 - lon1) * Math.PI) / 180;
  const a = Math.sin(dLat / 2) ** 2 + Math.cos(r1) * Math.cos(r2) * Math.sin(dLon / 2) ** 2;
  return 2 * EARTH_METERS * Math.asin(Math.min(1, Math.sqrt(a)));
}
