package org.knightlang.conversions;

import org.knightlang.value.Text;

/**
 * Represents the ability to be converted to a {@code Text}.
 **/
public interface ToText {
	/**
	 * Converts {@code this} into a {@code Text}, according to the Knight specs.
	 **/
	public Text toText();

	// /**
	//  * Converts {@code this} into a {@code String}, according to the Knight specs.
	//  **/
	// public default String toString() {
	// 	return toString().getData();
	// }
}
