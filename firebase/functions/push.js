const WARSAW_HOUR_FORMAT = new Intl.DateTimeFormat("en-GB", {
  timeZone: "Europe/Warsaw",
  hour: "2-digit",
  hourCycle: "h23",
});

const NOTIFICATIONS = {
  WILD_BOAR: {
    title: "Dzik w obserwowanym obszarze",
    body: "W wybranym promieniu jest nowe zgłoszenie dzika.",
  },
  MISSING_DOG: {
    title: "Zgubiony pies w obserwowanym obszarze",
    body: "W wybranym promieniu jest nowe zgłoszenie zgubionego psa.",
  },
  DOG_WITHOUT_LEASH: {
    title: "Pies bez smyczy w obserwowanym obszarze",
    body: "W wybranym promieniu jest nowe zgłoszenie psa bez smyczy.",
  },
  OBSTACLE_ON_PATH: {
    title: "Przeszkoda na ścieżce w obserwowanym obszarze",
    body: "W wybranym promieniu jest nowe zgłoszenie przeszkody na ścieżce.",
  },
  OTHER_DANGERS: {
    title: "Zagrożenie w obserwowanym obszarze",
    body: "W wybranym promieniu jest nowe zgłoszenie innego zagrożenia.",
  },
};

function notificationFor(category) {
  if (typeof category !== "string" || !Object.hasOwn(NOTIFICATIONS, category)) {
    return null;
  }
  const notification = NOTIFICATIONS[category];
  return { title: notification.title, body: notification.body };
}

function warsawHour(date) {
  const hourPart = WARSAW_HOUR_FORMAT.formatToParts(date).find((part) => part.type === "hour");
  return Number(hourPart.value);
}

function isQuietHour(watch, hour) {
  const startHour = watch.quietStartHour;
  const endHour = watch.quietEndHour;
  if (!Number.isInteger(startHour) || !Number.isInteger(endHour) || startHour === endHour) {
    return false;
  }
  if (startHour < endHour) {
    return hour >= startHour && hour < endHour;
  }
  return hour >= startHour || hour < endHour;
}

function isQuietNow(watch, date) {
  return isQuietHour(watch, warsawHour(date));
}

module.exports = { notificationFor, warsawHour, isQuietHour, isQuietNow };
