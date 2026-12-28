package org.knightlang.value;

import java.util.Iterator;
import java.util.Collections;

public final class Null extends Idempotent {
	@Override
	public void dump() {
		System.out.print("null");
	}

	@Override
	public long toLong() {
		return 0;
	}

	@Override
	public String toString() {
		return "";
	}

	@Override
	public boolean toBoolean() {
		return false;
	}

	@Override
	public Iterator<Value> iterator() {
		return Collections.emptyIterator();
	}

	@Override
	public boolean equals(Object rhs) {
		return rhs instanceof Null;
	}
}
