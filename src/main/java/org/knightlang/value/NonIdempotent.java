package org.knightlang.value;
import java.util.Iterator;
import org.knightlang.exception.KnightException;

public abstract class NonIdempotent implements Value {
	@Override
	public Number toNumber() throws KnightException {
		return run().toNumber();
	}

	@Override
	public Text toText() throws KnightException {
		return run().toText();
	}

	@Override
	public Bool toBool() throws KnightException {
		return run().toBool();
	}

	@Override
	public Array toArray() throws KnightException {
		return run().toArray();
	}

	@Override
	public boolean equals(Object rhs) {
		return rhs instanceof Value && run().equals(((Value) rhs).run());
	}
}
