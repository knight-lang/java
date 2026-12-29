package org.knightlang.value;

import org.knightlang.value.array.EmptyArray;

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
	public Number toNumber() {
		return new Number(0);
	}

	@Override
	public Text toText() {
		return new Text("");
	}

	@Override
	public Bool toBool() {
		return Bool.FALSE;
	}

	@Override
	public Array toArray() {
		return EmptyArray.INSTANCE;
	}

	@Override
	public boolean equals(Object rhs) {
		return rhs instanceof Null;
	}
}
