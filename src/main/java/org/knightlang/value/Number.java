package org.knightlang.value;

import java.util.Iterator;
import java.util.Collections;
import org.knightlang.exception.RunException;

public final class Number extends Idempotent {
	private final long number;

	public Number(long number) {
		this.number = number;
	}

	@Override
	public void dump() {
		System.out.print(number);
	}

	@Override
	public long toLong() {
		return number;
	}

	@Override
	public String toString() {
		return "" + number;
	}

	@Override
	public boolean toBoolean() {
		return number != 0;
	}

	@Override
	public Iterator<Value> iterator() {
		if (number == 0) {
			return Collections.singletonList((Value) this).iterator();
		}

		Iterator<Value> iter = new Iterator<Value>() {
			private long n = number;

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
		return items.iterator();
	}

	@Override
	public Number add(Value rhs) {
		return new Number(number + rhs.toLong());
	}

	@Override
	public Number subtract(Value rhs) {
		return new Number(number - rhs.toLong());
	}

	@Override
	public Number multiply(Value rhs) {
		return new Number(number * rhs.toLong());
	}

	@Override
	public Number divide(Value rhs) {
		long rnum = rhs.toLong();

		if (rnum == 0) {
			throw new RunException("cannot divide by zero");
		}

		return new Number(number / rnum);
	}

	@Override
	public Number modulo(Value rhs) {
		long rnum = rhs.toLong();

		if (rnum == 0) {
			throw new RunException("cannot modulo by zero");
		}

		return new Number(number % rnum);
	}

	@Override
	public Value exponentiate(Value rhs) {
		long power = rhs.toLong();

		if (power < 0) {
			switch ((int) number) {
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
			result *= number;
		}

		return new Number(result);
	}

	@Override
	public int compareTo(Value rhs) {
		return Long.compare(number, rhs.toLong());
	}

	@Override
	public boolean equals(Object rhs) {
		return rhs instanceof Number && ((Number) rhs).number == number;
	}
}
