package org.knightlang.value;

import org.knightlang.exception.RunException;
import org.knightlang.functions.Addable;
import org.knightlang.functions.Multipliable;
import org.knightlang.functions.Exponentable;
import org.knightlang.functions.Indexable;
import org.knightlang.value.array.ListArray;

import java.lang.Iterable;
import java.lang.StringBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Iterator;

/**
 * The list class in knight is 
 **/
public abstract class Array
	implements Value, Indexable, Addable, Multipliable, Exponentable,
	           Comparable<Value>, Iterable<Value> {
	@Override
	public Value run() {
		return this;
	}

	@Override
	public void dump() {
		System.out.print("[");
		boolean isFirst = true;

		for (Value element : this) {
			if (!isFirst) {
				System.out.print(", ");
			}

			element.dump();
			isFirst = false;
		}

		System.out.print("]");
	}

	@Override
	public Number toNumber() {
		return new Number(length());
	}

	@Override
	public abstract int length();

	@Override
	public Text toText() {
		return new Text(join("\n"));
	}

	public String join(String separator) {
		StringBuilder stringBuilder = new StringBuilder();
		boolean isFirst = true;

		for (Value element : this) {
			if (!isFirst) {
				stringBuilder.append(separator);
			}

			stringBuilder.append(element.castToString());
			isFirst = false;
		}

		return stringBuilder.toString();
	}

	@Override
	public Bool toBool() {
		return Bool.of(length() != 0);
	}

	@Override
	public Array toArray() {
		return this;
	}

	@Override
	public abstract Iterator<Value> iterator();

	@Override
	public boolean equals(Object rhs) {
		if (!(rhs instanceof Array)) {
			return false;
		}

		Iterator<Value> lhsIter = iterator();
		Iterator<Value> rhsIter = ((Array) rhs).iterator();

		while (lhsIter.hasNext() && rhsIter.hasNext()) {
			if (!lhsIter.next().equals(rhsIter.next())) {
				return false;
			}
		}

		return lhsIter.hasNext() == rhsIter.hasNext();
	}


	@Override
	public Array add(Value rhs) {
		List<Value> list = new ArrayList<Value>();
		for (Value v : this) list.add(v);
		for (Value v : rhs.toArray()) list.add(v);
		return new ListArray(list);
	}

	@Override
	public Array multiply(Value rhs) {
		int amount = (int) rhs.castToLong();

		if (amount < 0) {
			throw new RunException("cannot multiply a list by a negative amount.");
		}

		List<Value> list = new ArrayList<Value>();

		while (amount-- != 0) {
			for (Value v : this) list.add(v);
		}

		return new ListArray(list);
	}

	@Override
	public Text exponentiate(Value rhs) {
		String sep = rhs.castToString();

		return new Text(join(sep));
	}

	@Override
	public Array get(int start, int length) throws RunException {
		Iterator<Value> iter = iterator();
		while (iter.hasNext() && start-- != 0) {
			iter.next();
		}
		List<Value> list = new ArrayList<Value>(length);
		while (iter.hasNext() && length-- != 0) {
			list.add(iter.next());
		}
		return new ListArray(list);
	}

	@Override
	public Array set(int start, int length, Value replacement) {
		List<Value> list = new ArrayList<Value>();
		Iterator<Value> iter = iterator();

		while (iter.hasNext() && start-- != 0) {
			list.add(iter.next());
		}

		for (Value v : replacement.toArray()) {
			list.add(v);
		}

		while (iter.hasNext() && length-- != 0) {
			iter.next();
		}

		iter.forEachRemaining(list::add);

		return new ListArray(list);
	}

	@Override
	public Value head() {
		return iterator().next();
	}

	@Override
	public int compareTo(Value rhs) throws RunException {
		Iterator<Value> lhsIter = iterator();
		Iterator<Value> rhsIter = rhs.toArray().iterator();

		while (lhsIter.hasNext() && rhsIter.hasNext()) {
			int cmp = ((Comparable<Value>) lhsIter.next()).compareTo(rhsIter.next());
			if (cmp != 0) {
				return cmp;
			}
		}

		return Bool.of(lhsIter.hasNext()).compareTo(Bool.of(rhsIter.hasNext()));
	}
}
