const test = require("node:test");
const assert = require("node:assert/strict");
const { notificationFor, warsawHour, isQuietHour, isQuietNow } = require("./push");

const PUBLIC_CATEGORIES = ["WILD_BOAR", "MISSING_DOG", "DOG_WITHOUT_LEASH", "OBSTACLE_ON_PATH", "OTHER_DANGERS"];

test("every public category gets its own push text", () => {
  const titles = PUBLIC_CATEGORIES.map((category) => {
    const notification = notificationFor(category);
    assert.ok(notification.title.length > 0);
    assert.ok(notification.body.length > 0);
    return notification.title;
  });
  assert.equal(new Set(titles).size, PUBLIC_CATEGORIES.length);
  assert.equal(notificationFor("WILD_BOAR").title, "Dzik w obserwowanym obszarze");
});

test("unknown category sends no push", () => {
  assert.equal(notificationFor("UNKNOWN"), null);
  assert.equal(notificationFor("constructor"), null);
  assert.equal(notificationFor(undefined), null);
});

test("watch without quiet hours always gets a push", () => {
  for (let hour = 0; hour < 24; hour += 1) {
    assert.equal(isQuietHour({}, hour), false);
  }
});

test("quiet hours inside one day include the start and exclude the end", () => {
  const watch = { quietStartHour: 13, quietEndHour: 15 };
  assert.equal(isQuietHour(watch, 12), false);
  assert.equal(isQuietHour(watch, 13), true);
  assert.equal(isQuietHour(watch, 14), true);
  assert.equal(isQuietHour(watch, 15), false);
});

test("quiet hours can cross midnight", () => {
  const watch = { quietStartHour: 22, quietEndHour: 6 };
  [22, 23, 0, 5].forEach((hour) => assert.equal(isQuietHour(watch, hour), true));
  [6, 12, 21].forEach((hour) => assert.equal(isQuietHour(watch, hour), false));
});

test("same start and end never silence the whole day", () => {
  const watch = { quietStartHour: 8, quietEndHour: 8 };
  for (let hour = 0; hour < 24; hour += 1) {
    assert.equal(isQuietHour(watch, hour), false);
  }
});

test("hour is read in Warsaw time in winter and summer", () => {
  assert.equal(warsawHour(new Date("2026-01-15T22:30:00Z")), 23);
  assert.equal(warsawHour(new Date("2026-07-15T22:30:00Z")), 0);
});

test("quiet hours follow Warsaw time, not the server clock", () => {
  const watch = { quietStartHour: 23, quietEndHour: 7 };
  assert.equal(isQuietNow(watch, new Date("2026-01-15T22:30:00Z")), true);
  assert.equal(isQuietNow(watch, new Date("2026-01-15T06:30:00Z")), false);
});
