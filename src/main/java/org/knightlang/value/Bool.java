package org.knightlang.value;

import java.util.Iterator;
import java.util.Collections;

public final class Bool extends Literal<Boolean> {
	public Bool(boolean bool) {
		super(bool);
	}

	@Override
	public void dump() {
		System.out.print(this);
	}

	@Override
	public long toLong() {
		return data ? 1 : 0;
	}

	@Override
	public String toString() {
		return "" + data;
	}

	@Override
	public boolean toBoolean() {
		return data;
	}

	@Override
	public Iterator<Value> iterator() {
		return data ? Collections.singletonList((Value) this).iterator() : Collections.emptyIterator();
	}

	@Override
	public int compareTo(Value rhs) {
		return (data ? 1 : 0) - (rhs.toBoolean() ? 1 : 0);
	}

	@Override
	public boolean equals(Object rhs) {
		return rhs instanceof Bool && ((Bool) rhs).data == data;
	}
}
