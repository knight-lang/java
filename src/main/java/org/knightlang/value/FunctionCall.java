package org.knightlang.value;

import org.knightlang.function.Function;
import org.knightlang.exception.RunException;

public final class FunctionCall extends NonIdempotent {
	private final Value[] arguments;
	private final Function function;

	public FunctionCall(Function function, Value[] arguments) {
		assert arguments.length == function.getArity();

		this.arguments = arguments;
		this.function = function;
	}

	@Override
	public Value run() throws RunException {
		// System.out.println("run: " + function);
		return function.execute(arguments);
	}

	@Override
	public void dump() {
		System.out.print("FunctionCall(");
		System.out.print(function);

		for (Value value : arguments) {
			System.out.print(", ");
			value.dump();
		}

		System.out.print(")");
	}
}
