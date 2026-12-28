package org.knightlang.value;
import java.util.Iterator;
import org.knightlang.exception.KnightException;

public abstract class NonIdempotent implements Value {
	@Override
	public long toLong() throws KnightException {
		return run().toLong();
	}

	@Override
	public String toString() throws KnightException {
		return run().toString();
	}

	@Override
	public boolean toBoolean() throws KnightException {
		return run().toBoolean();
	}

	@Override
	public Iterator<Value> iterator() {
		return run().iterator();
	}

	@Override
	public Value get(int start, int length) {
		return run().get(start, length);
	}

	@Override
	public Value set(int start, int length, Value replacement) {
		return run().set(start, length, replacement);
	}

	@Override
	public int compareTo(Value rhs) {
		return run().compareTo(rhs.run());
	}

	@Override
	public boolean equals(Object rhs) {
		return rhs instanceof Value && run().equals(((Value) rhs).run());
	}
}
