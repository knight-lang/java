package org.knightlang.conversions;

import org.knightlang.value.Array;

/**
 * Represents the ability to be converted to a {@code Array}.
 **/
public interface ToArray {
	/**
	 * Converts {@code this} into a {@code Array}, according to the Knight specs.
	 **/
	public Array toArray();

	// /**
	//  * Converts {@code this} into a {@code Array}, according to the Knight specs.
	//  **/
	// public default Array toArray() {
	// 	return toArray().getData();
	// }
}
