package org.knightlang.value.array;

import org.knightlang.value.Array;
import org.knightlang.value.Value;
import org.knightlang.value.Text;

import java.util.Iterator;

public class TextArray extends Array {
	private final String string;

	public TextArray(String string) {
		this.string = string;
	}

	@Override
	public Iterator<Value> iterator() {
		return string.codePoints()
			.<Value>mapToObj(c -> new Text(c))
			.iterator();
	}

	@Override
	public int length() {
		return string.length();
	}
}
