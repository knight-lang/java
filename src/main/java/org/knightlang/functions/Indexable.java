package org.knightlang.functions;

import org.knightlang.value.Value;

/**
 * Represents the ability to be used in the {@code [}, {@code ]}, {@code LENGTH}, {@code GET},
 * and {@code SET} functions.
 **/
public interface Indexable extends Value {
	/**
	 * Returns the amount of elements in the indexable collection.
	 **/
	public int length();

	/**
	 * Returns the elements from {@code start} to {@code length}.
	 **/
	public Indexable get(int start, int length);

	/**
	 * Returns the first value in {@code this}, or returns `null` if it's empty.
	 **/
	public Value head();

	public default Value tail() {
		return get(1, length() - 1);
	}

	/**
	 * Returns the elements from {@code start} to {@code length}.
	 **/
	public default Indexable set(int start, int length, Value replacement) {
		return null;
	}
}
