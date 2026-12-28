package org.knightlang.value;

import org.knightlang.Knight;
import org.knightlang.function.KnFunction;
import org.knightlang.exception.RunException;

public final class Func extends NonIdempotent {
	private final Value[] args;
	private final KnFunction function;

	public Func(Value[] args, KnFunction function) {
		assert args.length == function.getArity();

		this.args = args;
		this.function = function;
	}

	@Override
	public Value run() throws RunException {
		return function.getFunc().apply(args);
	}

	@Override
	public void dump() {
		System.out.printf("KnFunction(%c", function.getName());

		for (Value value : args) {
			System.out.print(", ");
			value.dump();
		}

		System.out.print(")");
	}
}
