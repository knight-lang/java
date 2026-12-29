package org.knightlang.value.array;

import org.knightlang.value.Array;
import org.knightlang.value.Value;

import java.util.List;
import java.util.Arrays;
import java.util.Iterator;

/**
 * The list class in knight is
 **/
public class ListArray extends Array {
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
}
