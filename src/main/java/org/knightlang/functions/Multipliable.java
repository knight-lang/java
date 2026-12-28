package org.knightlang.functions;

import org.knightlang.value.Value;

/**
 * Represents the ability to be used in the {@code *} function.
 **/
public interface Multipliable {
	/**
	 * Returns the result of {@code * this other}
	 */
	public Value multiply(Value other);
}
