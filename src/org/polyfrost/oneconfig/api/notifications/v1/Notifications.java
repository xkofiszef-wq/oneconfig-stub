package org.polyfrost.oneconfig.api.notifications.v1;

/** Notifications go to the game log instead of the screen. */
public final class Notifications {
	private static final System.Logger LOG = System.getLogger("oneconfig-stub");

	private Notifications() {
	}

	public static Notification info(String title, String message, float durationMs) {
		LOG.log(System.Logger.Level.INFO, title + ": " + message);
		return new Notification(title, message);
	}
}
