package org.knightlang.function;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import java.util.NoSuchElementException;

import org.knightlang.Knight;
import org.knightlang.value.Value;
import org.knightlang.value.Text;
import org.knightlang.value.Bool;
import org.knightlang.value.Null;
import org.knightlang.value.array.ListArray;
import org.knightlang.value.Number;
import org.knightlang.value.Variable;
import org.knightlang.exception.RunException;
import org.knightlang.functions.*;

public class KnFunction implements Function {
	private static final Map<Character, KnFunction> FUNCTIONS = new HashMap<>();

	private char name;
	private int arity;
	private java.util.function.Function<Value[], Value> func;

	public KnFunction(char name, int arity, java.util.function.Function<Value[], Value> func) {
		this.name = name;
		this.arity = arity;
		this.func = func;
	}

	@Override
	public int getArity() {
		return arity;
	}

	@Override
	public Value execute(Value... args) {
		assert args.length == arity;
		return func.apply(args);
	}

	@Override
	public String toString() {
		return name + "";
	}

	public static KnFunction fetch(char name) {
		return FUNCTIONS.get(name);
	}

	public static void register(KnFunction func) {
		FUNCTIONS.put(func.name, func);
	}

	public static void register1(char name, java.util.function.Supplier<Value> func) {
		FUNCTIONS.put(name, new KnFunction(name, 0, (args) -> func.get()));
	}
	public static void register1(char name, java.util.function.Function<Value, Value> func) {
		FUNCTIONS.put(name, new KnFunction(name, 1, (args) -> func.apply(args[0])));
	}

	public static void register1(char name, java.util.function.BiFunction<Value, Value, Value> func) {
		FUNCTIONS.put(name, new KnFunction(name, 2, (args) -> func.apply(args[0], args[1])));
	}

	public static void register(char name, int arity, java.util.function.Function<Value[], Value> func) {
		FUNCTIONS.put(name, new KnFunction(name, arity, func));
	}

	private static final Random RANDOM = new Random();

	static {
		// arity zero
		register1('P', () -> {
			StringBuilder lineBuilder = new StringBuilder();
			int nextByte;

			try {
				while ((nextByte = System.in.read()) != -1 && nextByte != '\n') {
					lineBuilder.append((char) nextByte);
				}
			} catch (java.io.IOException exception) {
				throw new RunException("unable to read from stdin: " + exception);
			}

			if (nextByte == -1 && lineBuilder.length() == 0) {
				return Null.INSTANCE;
			}

			if (lineBuilder.length() != 0 && lineBuilder.charAt(lineBuilder.length() - 1) == '\r') {
				lineBuilder.deleteCharAt(lineBuilder.length() - 1);
			}

			return new Text(lineBuilder.toString());
		});
		register(new KnFunction('R', 0, (Value[] args) -> new Number(Math.abs(RANDOM.nextLong()))));

		// arity one
		register(new KnFunction('E', 1, (Value[] args) -> Knight.run(args[0].castToString())));
		register1('B', (block) -> block);
		register1('C', (block) -> block.run().run());

		register(new KnFunction('`', 1, (Value[] args) -> {
			Runtime rt = Runtime.getRuntime();
			String[] commands = {"/bin/sh", "-c", args[0].castToString()};
			Process proc;

			try {
				proc = rt.exec(commands);
			} catch (IOException err) {
				throw new RunException("Cannot run command: " + err);
			}

			InputStream stdout = proc.getInputStream();

			String result = "";
			byte[] buf = new byte[2048];
			int read;

			try {
				while ((read = stdout.read(buf)) != -1)
					result += new String(buf, 0, read);
			} catch (IOException err) {
				throw new RunException("Cannot read stdout: " + err);
			}

			return new Text(result);
		}));

		register('Q', 1, (Value[] args) -> {
			System.exit((int) args[0].castToLong());
			return null; // just to appease the type checker
		});

		register(new KnFunction('!', 1, (Value[] args) -> Bool.of(!args[0].castToBoolean())));
		register1('L', (arg) -> new Number(arg.toArray().length()));

		register(new KnFunction('D', 1, (Value[] args) -> {
			Value arg = args[0].run();
			arg.dump();
			return arg;
		}));

		register1('[', value -> ((Indexable) value.run()).head());
		register1(']', value -> ((Indexable) value.run()).tail());

		register1(',', value -> new ListArray(value.run()));
		register1('~', value -> new Number(-value.castToLong()));
		register1('A', value -> {
			Value ran = value.run();

			if (ran instanceof Text) {
				return new Number(((Text)ran).getData().codePointAt(0));
			} else {
				return new Text((int) ran.castToLong());
			}
		});

		register(new KnFunction('O', 1, (Value[] args) -> {
			String str = args[0].castToString();

			if (str.isEmpty()) {
				System.out.println();
			} else if (str.charAt(str.length() - 1) == '\\') {
				System.out.print(str.substring(0, str.length() - 1));
				System.out.flush();
			} else {
				System.out.println(str);
			}

			return Null.INSTANCE;
		}));

		register1('+', (lhs, rhs) -> {
			Value lhsRan = lhs.run();
			return ((Addable) lhsRan).add(rhs.run());
		});

		register1('-', (lhs, rhs) -> {
			Value lhsRan = lhs.run();
			return ((Subtractable) lhsRan).subtract(rhs.run());
		});

		register1('*', (lhs, rhs) -> {
			Value lhsRan = lhs.run();
			return ((Multipliable) lhsRan).multiply(rhs.run());
		});

		register1('/', (lhs, rhs) -> {
			Value lhsRan = lhs.run();
			return ((Divisible) lhsRan).divide(rhs.run());
		});

		register1('%', (lhs, rhs) -> {
			Value lhsRan = lhs.run();
			return ((Remainderable) lhsRan).remainder(rhs.run());
		});

		register1('^', (lhs, rhs) -> {
			Value lhsRan = lhs.run();
			return ((Exponentable) lhsRan).exponentiate(rhs.run());
		});

		register(new KnFunction('?', 2, (Value[] args) -> Bool.of(args[0].run().equals(args[1].run()))));

		register1('<', (lhs, rhs) -> Bool.of(((Comparable<Value>) lhs.run()).compareTo(rhs.run()) < 0));
		register1('>', (lhs, rhs) -> Bool.of(((Comparable<Value>) lhs.run()).compareTo(rhs.run()) > 0));
		register(new KnFunction('&', 2, (Value[] args) -> {
			Value lhs = args[0].run();

			return lhs.castToBoolean() ? args[1].run() : lhs;
		}));

		register(new KnFunction('|', 2, (Value[] args) -> {
			Value lhs = args[0].run();

			return lhs.castToBoolean() ? lhs : args[1].run();
		}));

		register(new KnFunction(';', 2, (Value[] args) -> {
			args[0].run();
			return args[1].run();
		}));

		register(new KnFunction('=', 2, (Value[] args) -> {
			Value ret = args[1].run();
			((Variable) args[0]).assign(ret);
			return ret;
		}));

		register(new KnFunction('W', 2, (Value[] args) -> {
			while (args[0].castToBoolean())
				args[1].run();

			return Null.INSTANCE;
		}));

		// arity three
		register(new KnFunction('I', 3, (Value[] args) -> {
			return args[0].castToBoolean() ? args[1].run() : args[2].run();
		}));

		register(new KnFunction('G', 3, (Value[] args) -> {
			return ((Indexable) args[0].run()).get(
				(int) args[1].castToLong(),
				(int) args[2].castToLong()
			);
		}));

		// arity four
		register(new KnFunction('S', 4, (Value[] args) -> {
			return ((Indexable) args[0].run()).set(
				(int) args[1].castToLong(),
				(int) args[2].castToLong(),
				args[3].run()
			);
		}));
	}
}
