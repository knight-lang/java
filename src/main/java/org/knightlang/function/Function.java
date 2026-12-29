package org.knightlang.function;

import org.knightlang.value.Value;
import org.knightlang.exception.RunException;

/**
 * Represents a function that can be executed within Knight, such
 * as {@code RANDOM} or {@code WHILE}.
 **/
public interface Function {
	/**
	 * Returns the amount of arguments the {@code execute} function accepts.
	 **/
	public int getArity();

	/**
	 * Runs the function. {@code args} must contain exactly {@code getArity()} arguments.
	 **/
	public Value execute(Value... args) throws RunException;
}
