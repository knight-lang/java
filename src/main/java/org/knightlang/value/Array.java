package org.knightlang.value;

import org.knightlang.exception.RunException;
import org.knightlang.functions.Addable;
import org.knightlang.functions.Multipliable;
import org.knightlang.functions.Exponentable;
import org.knightlang.functions.Indexable;

import java.lang.Iterable;
import java.lang.StringBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Iterator;

/**
 * The list class in knight is 
 **/
public final class Array
	extends Literal<List<Value>>
	implements Addable, Multipliable, Exponentable, Indexable, Comparable<Value>
{
	public Array(List<Value> list) {
		super(list);
	}

	public Array(Value... array) {
		super(Arrays.asList(array));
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
	public long toLong() {
		return length();
	}

	@Override
	public int length() {
		return data.size();
	}

	@Override
	public String toString() {
		return join("\n");
	}

	public String join(String separator) {
		StringBuilder stringBuilder = new StringBuilder();
		boolean isFirst = true;

		for (Value element : this) {
			if (!isFirst) {
				stringBuilder.append(separator);
			}

			stringBuilder.append(element);
			isFirst = false;
		}

		return stringBuilder.toString();
	}

	@Override
	public Bool toBool() {
		return Bool.of(length() != 0);
	}

	@Override
	public Iterator<Value> iterator() {
		return data.iterator();
	}

	@Override
	public boolean equals(Object rhs) {
		if (!(rhs instanceof Array)) {
			return false;
		}

		return data.equals(((Array) rhs).data);
	}


	@Override
	public Array add(Value rhs) {
		List<Value> list = new ArrayList<Value>(data);
		for (Value v : rhs)
			list.add(v);
		return new Array(list);
	}

	@Override
	public Array multiply(Value rhs) {
		int amount = (int) rhs.toLong();

		if (amount < 0) {
			throw new RunException("cannot multiply a list by a negative amount.");
		}

		List<Value> list = new ArrayList<Value>(data.size() * amount);

		while (amount-- != 0) {
			list.addAll(data);
		}

		return new Array(list);
	}

	@Override
	public Text exponentiate(Value rhs) {
		String sep = rhs.toString();

		return new Text(join(sep));
	}

	@Override
	public Array get(int start, int length) throws RunException {
		return new Array(data.subList(start, start + length));
	}

	@Override
	public Array set(int start, int length, Value replacement) {
		List<Value> list = new ArrayList<Value>();
		list.addAll(data.subList(0, start));
		for (Value v : replacement)
			list.add(v);
		list.addAll(data.subList(start + length, data.size()));
		return new Array(list);
	}

	@Override
	public Value head() {
		return data.get(0);
	}

	@Override
	public int compareTo(Value rhs) throws RunException {
		List<Value> list = new ArrayList<Value>();
		for (Value v : rhs)
			list.add(v);

		int maxIndex = length() < list.size() ? length() : list.size();
		for (int i = 0; i < maxIndex; i++) {
			int cmp = ((Comparable<Value>) data.get(i)).compareTo(list.get(i));
			if (cmp != 0)
				return cmp;
		}

		return length() - list.size();
	}
}
