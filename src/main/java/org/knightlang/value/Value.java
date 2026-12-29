package org.knightlang.value;

import org.knightlang.exception.RunException;
import org.knightlang.conversions.ToBool;
import java.util.Iterator;
import java.lang.Iterable;

public interface Value extends Iterable<Value>, ToBool {
	public Value run() throws RunException;
	public void dump();

	public long toLong() throws RunException;
	public String toString() throws RunException;

	// @Override
	// public default int compareTo(Value rhs) throws RunException {
	// 	throw new UnsupportedOperationException("cannot compare");
	// }
}
