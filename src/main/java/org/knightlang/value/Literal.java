package org.knightlang.value;

import java.util.Iterator;
import java.util.Collections;

public abstract class Literal<T> implements Value {
	protected final T data;

	protected Literal(T data) {
		this.data = data;
	}

	public T getData() {
		return data;
	}

	@Override
	public Value run() {
		return this;
	}
}
