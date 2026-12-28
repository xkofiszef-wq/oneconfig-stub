package org.polyfrost.oneconfig.api.config.v1;

/**
 * Stand-in without a GUI: only as much API as Polydium calls. Polydium's settings are static fields with default
 * values, so nothing has to read or save them.
 */
public abstract class Config {
	public final String id;
	public final String title;
	public final Category category;

	public Config(String id, String title, Category category) {
		this.id = id;
		this.title = title;
		this.category = category;
	}

	/** Polydium 1.5 and later pass an icon path as the second argument; the stub has no GUI, so it is dropped. */
	public Config(String id, String icon, String title, Category category) {
		this(id, title, category);
	}

	protected abstract Tree makeTree();

	/** Loads nothing: the settings keep their default values. */
	public void preload() {
	}

	/** Called when settings are saved (for example from Sodium's screen); saves nothing. */
	public void save() {
	}

	/** Options never change without a GUI, so the callback is never used. */
	public void addCallback(String id, Runnable callback) {
	}

	public enum Category {
		COMBAT, QOL, HUD, HYPIXEL, OTHER, PERFORMANCE
	}
}
