package org.knightlang.conversions;

import org.knightlang.value.Bool;

/**
 * Represents the ability to be converted to a {@code Bool}.
 **/
public interface ToBool {
	/**
	 * Converts {@code this} into a {@code Bool}, according to the Knight specs.
	 **/
	public Bool toBool();

	/**
	 * Convenience function to convert directly to a {@code boolean}.
	 **/
	public default boolean castToBoolean() {
		return toBool().castToBoolean();
	}
}
