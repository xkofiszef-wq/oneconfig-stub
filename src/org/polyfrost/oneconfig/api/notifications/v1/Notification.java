package org.polyfrost.oneconfig.api.notifications.v1;

public final class Notification {
	public final String title;
	public final String message;

	public Notification(String title, String message) {
		this.title = title;
		this.message = message;
	}
}
