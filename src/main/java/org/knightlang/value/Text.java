package org.knightlang.value;

import org.knightlang.exception.RunException;
import org.knightlang.functions.Addable;
import org.knightlang.functions.Multipliable;
import org.knightlang.functions.Indexable;

import java.util.Iterator;
import java.lang.StringBuilder;

public final class Text
	extends Literal<String>
	implements Addable, Multipliable, Indexable, Comparable<Value>
{
	public Text(String text) {
		super(text);
	}

	public Text(char[] codepoints) {
		super(new String(codepoints));
	}

	public Text(int codepoint) {
		this(Character.toChars(codepoint));
	}

	@Override
	public void dump() {
		System.out.print('"');

		for (int i = 0; i < data.length(); i++) {
			char c = data.charAt(i);

			switch (c) {
			case '\n': System.out.print("\\n"); break;
			case '\r': System.out.print("\\r"); break;
			case '\t': System.out.print("\\t"); break;

			case '\\':
			case '\"':
				System.out.print('\\');
				// fallthrough
			default:
				System.out.print(c);
			}
		}

		System.out.print('"');
	}

	@Override
	public Number toNumber() {
		return new Number(parseLong());
	}

	public long parseLong() {
		int beginIndex = 0;

		// Find the first non-whitespace beginIndex.
		while (beginIndex < data.length() && Character.isWhitespace(data.charAt(beginIndex))) {
			beginIndex++;
		}

		if (beginIndex >= data.length()){
			return 0;
		}

		// End index starts at the beginning index, then we work onward from there
		int endIndex = beginIndex;

		// Allow for a leading `-` or `+`
		if (data.charAt(beginIndex) == '-' || data.charAt(beginIndex) == '+') {
			endIndex++;
		}

		// Find as many digits as we can.
		boolean digitFound = false;
		while (endIndex < data.length() && Character.isDigit(data.charAt(endIndex))) {
			digitFound = true;
			endIndex++;
		}

		// If the start and end are equal, then
		return !digitFound ? 0 : Long.parseLong(data.substring(beginIndex, endIndex));
	}

	@Override
	public Text toText() {
		return new Text(data);
	}

	@Override
	public Bool toBool() {
		return Bool.of(!data.isEmpty());
	}

	@Override
	public int length() {
		return data.length();
	}

	@Override
	public Array toArray() {
		return new org.knightlang.value.array.TextArray(data);
	}

	@Override
	public boolean equals(Object rhs) {
		return rhs instanceof Text && data.equals(((Text) rhs).data);
	}

	@Override
	public int compareTo(Value rhs) {
		return data.compareTo(rhs.castToString());
	}

	@Override
	public Text add(Value rhs) {
		return new Text(data + rhs.castToString());
	}

	@Override
	public Text multiply(Value rhs) {
		StringBuilder stringBuilder = new StringBuilder();
		long amnt = rhs.toNumber().getData();

		if (amnt < 0) {
			throw new RunException("cannot multiply a string by a negative amount.");
		}

		while (amnt-- != 0) {
			stringBuilder.append(data);
		}

		return new Text(stringBuilder.toString());
	}

	@Override
	public Text get(int start, int length) throws RunException {
		// if (length == -1)
		// 	return new Text(dataa.substring(start, ))
		return new Text(data.substring(start, start + length));
	}

	@Override
	public Text head() {
		return new Text(data.substring(0, 1));
	}

	@Override
	public Text set(int start, int length, Value replacement) {
		String replacementString = replacement.castToString();

		String prefix = data.substring(0, start);
		String suffix = start + length > data.length() ? "" : data.substring(start + length);

		return new Text(prefix + replacementString + suffix);
	}
}
