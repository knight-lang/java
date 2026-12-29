package org.knightlang.value;

import java.util.Iterator;
import java.util.Collections;
import org.knightlang.exception.RunException;
import org.knightlang.functions.Addable;
import org.knightlang.functions.Subtractable;
import org.knightlang.functions.Multipliable;
import org.knightlang.functions.Divisible;
import org.knightlang.functions.Remainderable;
import org.knightlang.functions.Exponentable;
import org.knightlang.value.array.ListArray;

public final class Number extends Literal<Long>
	implements Addable, Subtractable, Multipliable, Divisible,
	           Remainderable, Exponentable, Comparable<Value>
{
	public Number(long number) {
		super(number);
	}

	@Override
	public void dump() {
		System.out.print(data);
	}

	@Override
	public Number toNumber() {
		return this;
	}

	@Override
	public Text toText() {
		return new Text(data + "");
	}

	@Override
	public Bool toBool() {
		return Bool.of(data != 0);
	}

	@Override
	public Array toArray() {
		if (data == 0) {
			return new ListArray(this);
		}

		Iterator<Value> iter = new Iterator<Value>() {
			private long n = data;

			@Override
			public boolean hasNext() {
				return n != 0;
			}

			@Override
			public Value next() {
				long ret = n % 10;
				n /= 10;
				return new Number(ret);
			}
		};

		java.util.List<Value> items = new java.util.ArrayList<>();
		iter.forEachRemaining(items::add);

		Collections.reverse(items);
		return new ListArray(items);
	}

	@Override
	public Number add(Value rhs) {
		return new Number(data + rhs.castToLong());
	}

	@Override
	public Number subtract(Value rhs) {
		return new Number(data - rhs.castToLong());
	}

	@Override
	public Number multiply(Value rhs) {
		return new Number(data * rhs.castToLong());
	}

	@Override
	public Number divide(Value rhs) {
		long rnum = rhs.toNumber().getData();

		if (rnum == 0) {
			throw new RunException("cannot divide by zero");
		}

		return new Number(data / rnum);
	}

	@Override
	public Number remainder(Value rhs) {
		long rnum = rhs.toNumber().getData();

		if (rnum == 0) {
			throw new RunException("cannot remainder by zero");
		}

		return new Number(data % rnum);
	}

	@Override
	public Value exponentiate(Value rhs) {
		long power = rhs.toNumber().getData();

		if (power < 0) {
			switch ((int) (long) data) {
				case 1:
					return new Number(1);
				case -1:
					return new Number(power % 2 == 0 ? 1 : -1);
				case 0:
					 throw new RunException("cannot exponentiate zero to a negative power");
				default:
					return new Number(0);
			}
		}

		long result = 1;

		for (; power != 0; power--) {
			result *= data;
		}

		return new Number(result);
	}

	@Override
	public int compareTo(Value rhs) {
		return Long.compare(data, rhs.castToLong());
	}

	@Override
	public boolean equals(Object rhs) {
		return rhs instanceof Number && data.equals(((Number) rhs).data);
	}
}
