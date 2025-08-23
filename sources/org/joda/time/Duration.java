package org.joda.time;

import com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager;
import java.io.Serializable;
import java.math.RoundingMode;
import org.joda.convert.FromString;
import org.joda.time.base.BaseDuration;
import org.joda.time.field.FieldUtils;

/* loaded from: classes11.dex */
public final class Duration extends BaseDuration implements ReadableDuration, Serializable {
    public static final Duration ZERO = new Duration(0);
    private static final long serialVersionUID = 2471658376918L;

    public Duration(long j14) {
        super(j14);
    }

    public static Duration millis(long j14) {
        return j14 == 0 ? ZERO : new Duration(j14);
    }

    @FromString
    public static Duration parse(String str) {
        return new Duration(str);
    }

    public static Duration standardDays(long j14) {
        return j14 == 0 ? ZERO : new Duration(FieldUtils.safeMultiply(j14, DateTimeConstants.MILLIS_PER_DAY));
    }

    public static Duration standardHours(long j14) {
        return j14 == 0 ? ZERO : new Duration(FieldUtils.safeMultiply(j14, DateTimeConstants.MILLIS_PER_HOUR));
    }

    public static Duration standardMinutes(long j14) {
        return j14 == 0 ? ZERO : new Duration(FieldUtils.safeMultiply(j14, 60000));
    }

    public static Duration standardSeconds(long j14) {
        return j14 == 0 ? ZERO : new Duration(FieldUtils.safeMultiply(j14, 1000));
    }

    public Duration abs() {
        return getMillis() < 0 ? negated() : this;
    }

    public Duration dividedBy(long j14) {
        return j14 == 1 ? this : new Duration(FieldUtils.safeDivide(getMillis(), j14));
    }

    public long getStandardDays() {
        return getMillis() / NetworkManager.MAX_SERVER_RETRY;
    }

    public long getStandardHours() {
        return getMillis() / 3600000;
    }

    public long getStandardMinutes() {
        return getMillis() / 60000;
    }

    public long getStandardSeconds() {
        return getMillis() / 1000;
    }

    public Duration minus(long j14) {
        return withDurationAdded(j14, -1);
    }

    public Duration multipliedBy(long j14) {
        return j14 == 1 ? this : new Duration(FieldUtils.safeMultiply(getMillis(), j14));
    }

    public Duration negated() {
        if (getMillis() != Long.MIN_VALUE) {
            return new Duration(-getMillis());
        }
        throw new ArithmeticException("Negation of this duration would overflow");
    }

    public Duration plus(long j14) {
        return withDurationAdded(j14, 1);
    }

    public Days toStandardDays() {
        return Days.days(FieldUtils.safeToInt(getStandardDays()));
    }

    public Hours toStandardHours() {
        return Hours.hours(FieldUtils.safeToInt(getStandardHours()));
    }

    public Minutes toStandardMinutes() {
        return Minutes.minutes(FieldUtils.safeToInt(getStandardMinutes()));
    }

    public Seconds toStandardSeconds() {
        return Seconds.seconds(FieldUtils.safeToInt(getStandardSeconds()));
    }

    public Duration withDurationAdded(long j14, int i14) {
        if (j14 == 0 || i14 == 0) {
            return this;
        }
        return new Duration(FieldUtils.safeAdd(getMillis(), FieldUtils.safeMultiply(j14, i14)));
    }

    public Duration withMillis(long j14) {
        return j14 == getMillis() ? this : new Duration(j14);
    }

    public Duration(long j14, long j15) {
        super(j14, j15);
    }

    public Duration dividedBy(long j14, RoundingMode roundingMode) {
        return j14 == 1 ? this : new Duration(FieldUtils.safeDivide(getMillis(), j14, roundingMode));
    }

    public Duration minus(ReadableDuration readableDuration) {
        return readableDuration == null ? this : withDurationAdded(readableDuration.getMillis(), -1);
    }

    public Duration plus(ReadableDuration readableDuration) {
        return readableDuration == null ? this : withDurationAdded(readableDuration.getMillis(), 1);
    }

    public Duration(ReadableInstant readableInstant, ReadableInstant readableInstant2) {
        super(readableInstant, readableInstant2);
    }

    public Duration(Object obj) {
        super(obj);
    }

    public Duration withDurationAdded(ReadableDuration readableDuration, int i14) {
        return (readableDuration == null || i14 == 0) ? this : withDurationAdded(readableDuration.getMillis(), i14);
    }

    @Override // org.joda.time.base.AbstractDuration, org.joda.time.ReadableDuration
    public Duration toDuration() {
        return this;
    }
}
