package org.knightlang.value;

import org.knightlang.exception.RunException;
import org.knightlang.conversions.ToBool;
import org.knightlang.conversions.ToArray;

public interface Value extends ToBool, ToArray {
	public Value run() throws RunException;
	public void dump();

	public long toLong() throws RunException;
	public String toString() throws RunException;
}
