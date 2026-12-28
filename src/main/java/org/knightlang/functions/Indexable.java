package org.knightlang.functions;

import org.knightlang.value.Value;

/**
 * Represents the ability to be used in the {@code [}, {@code ]}, {@code LENGTH}, {@code GET},
 * and {@code SET} functions.
 **/
public interface Indexable {
	public int length();
}
