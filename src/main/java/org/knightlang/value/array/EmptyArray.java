package org.knightlang.value.array;

import org.knightlang.value.Array;
import org.knightlang.value.Value;
import java.util.Iterator;
import java.util.Collections;

public class EmptyArray extends Array {
	public static EmptyArray INSTANCE = new EmptyArray();

	private EmptyArray() {}

	@Override
	public Iterator<Value> iterator() {
		return Collections.emptyIterator();
	}

	@Override
	public int length() {
		return 0;
	}
}
