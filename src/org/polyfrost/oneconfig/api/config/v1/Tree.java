package org.polyfrost.oneconfig.api.config.v1;

/** Settings tree; nobody looks at it without a GUI, so it stays empty. */
public final class Tree {
	public final String id;

	private Tree(String id) {
		this.id = id;
	}

	public static Tree tree(String id) {
		return new Tree(id);
	}
}
