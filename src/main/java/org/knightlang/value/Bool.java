package org.knightlang.value;

import java.util.Iterator;
import java.util.Collections;
import org.knightlang.conversions.ToBool;
import org.knightlang.value.array.EmptyArray;

/**
 * The {@code Bool} class represents the {@code TRUE} and {@code FALSE} values within Knight.
 **/
public final class Bool extends Literal<Boolean> implements Comparable<ToBool> {
	public static final Bool TRUE = new Bool(true);
	public static final Bool FALSE = new Bool(false);

	/**
	 * Creates a new {@code Bool} from the given boolean.
	 **/
	public static Bool of(boolean bool) {
		return bool ? TRUE : FALSE;
	}

	private Bool(boolean bool) {
		super(bool);
	}

	@Override
	public void dump() {
		System.out.print(this);
	}

	public boolean isTrue () {
		return data;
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
	public Bool toBool() {
		return this;
	}

	@Override
	public boolean toBoolean() {
		return isTrue();
	}

	@Override
	public Array toArray() {
		return data ? new org.knightlang.value.array.ListArray(this) : EmptyArray.INSTANCE;
	}

	@Override
	public int compareTo(ToBool rhs) {
		return (data ? 1 : 0) - (rhs.toBoolean() ? 1 : 0);
	}

	@Override
	public boolean equals(Object rhs) {
		return rhs instanceof Bool && ((Bool) rhs).data == data;
	}
}
