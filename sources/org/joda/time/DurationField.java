package org.joda.time;

/* loaded from: classes11.dex */
public abstract class DurationField implements Comparable<DurationField> {
    public abstract long add(long j14, int i14);

    public abstract long add(long j14, long j15);

    public abstract int getDifference(long j14, long j15);

    public abstract long getDifferenceAsLong(long j14, long j15);

    public abstract long getMillis(int i14);

    public abstract long getMillis(int i14, long j14);

    public abstract long getMillis(long j14);

    public abstract long getMillis(long j14, long j15);

    public abstract String getName();

    public abstract DurationFieldType getType();

    public abstract long getUnitMillis();

    public abstract int getValue(long j14);

    public abstract int getValue(long j14, long j15);

    public abstract long getValueAsLong(long j14);

    public abstract long getValueAsLong(long j14, long j15);

    public abstract boolean isPrecise();

    public abstract boolean isSupported();

    public long subtract(long j14, int i14) {
        return i14 == Integer.MIN_VALUE ? subtract(j14, i14) : add(j14, -i14);
    }

    public abstract String toString();

    public long subtract(long j14, long j15) {
        if (j15 != Long.MIN_VALUE) {
            return add(j14, -j15);
        }
        throw new ArithmeticException("Long.MIN_VALUE cannot be negated");
    }
}
