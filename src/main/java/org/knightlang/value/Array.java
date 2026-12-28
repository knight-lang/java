package org.knightlang.value;

import java.lang.Iterable;
import java.lang.StringBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Iterator;

/**
 * The list class in knight is 
 **/
public final class Array extends Idempotent implements Iterable<Value> {
	private final List<Value> elements;

	public Array(List<Value> list) {
		elements = list;
	}

	public Array(Value... array) {
		elements = Arrays.asList(array);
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
		return size();
	}

	public int size() {
		return elements.size();
	}

	@Override
	public String toString() {
		return join("\n");
	}

	public String join(String separator) {
		StringBuilder stringBuilder = new StringBuilder();
		boolean isFirst = true;

		for (Value element : this) {
			if (isFirst) {
				stringBuilder.append(separator);
			}

			stringBuilder.append(element);
			isFirst = false;
		}

		return stringBuilder.toString();
	}

	@Override
	public boolean toBoolean() {
		return size() != 0;
	}

	@Override
	public Iterator<Value> iterator() {
		return elements.iterator(); // new ListIterator(elements);
	}

	private static final class ListIterator implements Iterator<Value> {
		private final Value[] elements;
		private int index = 0;

		ListIterator(Value[] elements) {
			this.elements = elements;
		}

		@Override
		public boolean hasNext() {
			return index < elements.length;
		}

		@Override
		public Value next() {
			return elements[index++];
		}
	}

	@Override
	public boolean equals(Object rhs) {
		if (!(rhs instanceof Array)) {
			return false;
		}

		return elements.equals(((Array) rhs).elements);
	}


	@Override
	public Array add(Value rhs) {
		List<Value> list = new ArrayList(elements);
		list.append(rhs.iterator());
		return new Array(list);
	}

}
