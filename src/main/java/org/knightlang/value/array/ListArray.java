package org.knightlang.value.array;

import org.knightlang.exception.RunException;
import org.knightlang.functions.Addable;
import org.knightlang.functions.Multipliable;
import org.knightlang.functions.Exponentable;
import org.knightlang.functions.Indexable;
import org.knightlang.value.Array;
import org.knightlang.value.Value;
import org.knightlang.value.Bool;
import org.knightlang.value.Text;

import java.lang.Iterable;
import java.lang.StringBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Iterator;

/**
 * The list class in knight is
 **/
public class ListArray
	extends Array
	implements Addable, Multipliable, Exponentable, Indexable, Comparable<Value>
{
	private final List<Value> data;

	public ListArray(List<Value> list) {
		data = list;
	}

	public ListArray(Value... array) {
		data = Arrays.asList(array);
	}

	@Override
	public int length() {
		return data.size();
	}

	@Override
	public Iterator<Value> iterator() {
		return data.iterator();
	}

	@Override
	public boolean equals(Object rhs) {
		if (!(rhs instanceof ListArray)) {
			return false;
		}

		return data.equals(((ListArray) rhs).data);
	}


	@Override
	public ListArray add(Value rhs) {
		List<Value> list = new ArrayList<Value>(data);
		for (Value v : rhs)
			list.add(v);
		return new ListArray(list);
	}

	@Override
	public ListArray multiply(Value rhs) {
		int amount = (int) rhs.toLong();

		if (amount < 0) {
			throw new RunException("cannot multiply a list by a negative amount.");
		}

		List<Value> list = new ArrayList<Value>(data.size() * amount);

		while (amount-- != 0) {
			list.addAll(data);
		}

		return new ListArray(list);
	}

	@Override
	public Text exponentiate(Value rhs) {
		String sep = rhs.toString();

		return new Text(join(sep));
	}

	@Override
	public ListArray get(int start, int length) throws RunException {
		return new ListArray(data.subList(start, start + length));
	}

	@Override
	public ListArray set(int start, int length, Value replacement) {
		List<Value> list = new ArrayList<Value>();
		list.addAll(data.subList(0, start));
		for (Value v : replacement)
			list.add(v);
		list.addAll(data.subList(start + length, data.size()));
		return new ListArray(list);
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
