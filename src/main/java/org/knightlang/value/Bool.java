package org.knightlang.value;

import java.util.Iterator;
import java.util.Collections;

/**
 * The {@code Bool} class represents the {@code TRUE} and {@code FALSE} values within Knight.
 **/
public final class Bool extends Literal<Boolean> {
	/**
	 * Creates a new {@code Bool} from the given boolean.
	 **/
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
