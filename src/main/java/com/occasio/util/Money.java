package com.occasio.util;

/**
 * Money in integer paise (1 rupee = 100 paise). Never use float or double for money.
 * Negative values are allowed only for refund and adjustment amounts; the caller decides validity.
 */
public record Money(long paise) {

    public static final Money ZERO = new Money(0);

    public static Money ofPaise(long paise) {
        return new Money(paise);
    }

    /** Converts whole rupees to paise. Example: ofRupees(100) is 10000 paise. */
    public static Money ofRupees(long rupees) {
        return new Money(Math.multiplyExact(rupees, 100L));
    }

    public Money add(Money other) {
        return new Money(Math.addExact(this.paise, other.paise));
    }

    public Money subtract(Money other) {
        return new Money(Math.subtractExact(this.paise, other.paise));
    }

    /** Multiplies by a whole quantity, for example ticket count. */
    public Money multiply(int quantity) {
        return new Money(Math.multiplyExact(this.paise, (long) quantity));
    }

    public boolean isPositive() {
        return paise > 0;
    }

    public boolean isNegative() {
        return paise < 0;
    }

    /** Display only, for example "Rs 100.50". Never parse this string back into money. */
    public String toDisplay() {
        long abs = Math.abs(paise);
        String sign = paise < 0 ? "-" : "";
        return String.format("%sRs %d.%02d", sign, abs / 100, abs % 100);
    }
}
