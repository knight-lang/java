package org.knightlang.value;

import org.knightlang.exception.RunException;

import java.util.Iterator;
import java.lang.StringBuilder;

public final class Text extends Idempotent {
	private final String text;

	public Text(String text) {
		this.text = text;
	}

	@Override
	public void dump() {
		System.out.print('"');

		for (int i = 0; i < text.length(); i++) {
			char c = text.charAt(i);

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
	public long toLong() {
		int beginIndex = 0;

		// Find the first non-whitespace beginIndex.
		while (beginIndex < text.length() && Character.isWhitespace(text.charAt(beginIndex))) {
			beginIndex++;
		}

		// End index starts at the beginning index, then we work onward from there
		int endIndex = beginIndex;

		// Allow for a leading `-` or `+`
		if (text.charAt(beginIndex) == '-' || text.charAt(beginIndex) == '+') {
			endIndex++;
		}

		// Find as many digits as we can.
		boolean digitFound = false;
		while (Character.isDigit(text.charAt(endIndex))) {
			digitFound = true;
			endIndex++;
		}

		// If the start and end are equal, then
		return !digitFound ? 0 : Long.parseLong(text.substring(beginIndex, endIndex));
	}

	@Override
	public String toString() {
		return text;
	}

	@Override
	public boolean toBoolean() {
		return !text.isEmpty();
	}

	@Override
	public Iterator<Value> iterator() {
		return text.codePoints()
			.<Value>mapToObj(c -> new Text(new String(Character.toChars(c))))
			.iterator();
	}

	@Override
	public boolean equals(Object rhs) {
		return rhs instanceof Text && text.equals(((Text) rhs).text);
	}

	@Override
	public int compareTo(Value rhs) {
		return text.compareTo(rhs.toString());
	}

	@Override
	public Text add(Value rhs) {
		return new Text(text + rhs);
	}

	@Override
	public Text multiply(Value rhs) {
		StringBuilder stringBuilder = new StringBuilder();
		long amnt = rhs.toLong();

		if (amnt < 0) {
			throw new RunException("cannot multiply a string by a negative amount.");
		}

		while (amnt-- != 0) {
			stringBuilder.append(this);
		}

		return new Text(stringBuilder.toString());
	}
}
