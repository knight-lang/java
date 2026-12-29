package org.knightlang.value;

import org.knightlang.exception.RunException;
import org.knightlang.conversions.ToBool;
import org.knightlang.conversions.ToArray;
import org.knightlang.conversions.ToNumber;

public interface Value extends ToBool, ToArray, ToNumber {
	public Value run() throws RunException;
	public void dump();

	public String toString() throws RunException;
}
