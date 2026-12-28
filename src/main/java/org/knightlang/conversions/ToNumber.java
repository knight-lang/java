package org.knightlang.conversions;

import org.knightlang.value.Number;

/**
 * Represents the ability to be converted to a {@code Number}.
 **/
public interface ToNumber {
	/**
	 * Converts {@code this} into a {@code Number}, according to the Knight specs.
	 **/
	public Number toNumber();

	// /**
	//  * Converts {@code this} into a {@code long}, according to the Knight specs.
	//  **/
	// public default long toLong() {
	// 	return toLong().getData();
	// }
}
