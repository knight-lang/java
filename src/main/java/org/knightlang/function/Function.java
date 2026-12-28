package org.knightlang.function;

import org.knightlang.value.Value;
import org.knightlang.exception.RunException;

/**
 * Represents a function that can be executed within Knight, such
 * as <code>RANDOM</code> or <code>WHILE</code>.
 **/
public interface Function {
	/**
	 * Returns the amount of arguments the `execute` function accepts.
	 **/
	public int getArity();

	/**
	 * Runs the function. `args` must contain exactly `getArity()` arguments.
	 **/
	public Value execute(Value... args) throws RunException;
}
