package org.knightlang.value;

import java.util.Iterator;
import java.util.Collections;

public final class Null extends Literal<Null.Unit> {
	public static class Unit {
		private static Unit INSTANCE = new Unit();
	}

	public static Null INSTANCE = new Null();

	private Null() {
		super(Unit.INSTANCE);
	}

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
	public Bool toBool() {
		return Bool.FALSE;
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
