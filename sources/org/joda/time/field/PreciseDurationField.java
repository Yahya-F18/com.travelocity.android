package org.joda.time.field;

import org.joda.time.DurationFieldType;

/* loaded from: classes11.dex */
public class PreciseDurationField extends BaseDurationField {
    private static final long serialVersionUID = -8346152187724495365L;
    private final long iUnitMillis;

    public PreciseDurationField(DurationFieldType durationFieldType, long j14) {
        super(durationFieldType);
        this.iUnitMillis = j14;
    }

    @Override // org.joda.time.DurationField
    public long add(long j14, int i14) {
        return FieldUtils.safeAdd(j14, i14 * this.iUnitMillis);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreciseDurationField) {
            PreciseDurationField preciseDurationField = (PreciseDurationField) obj;
            if (getType() == preciseDurationField.getType() && this.iUnitMillis == preciseDurationField.iUnitMillis) {
                return true;
            }
        }
        return false;
    }

    @Override // org.joda.time.DurationField
    public long getDifferenceAsLong(long j14, long j15) {
        return FieldUtils.safeSubtract(j14, j15) / this.iUnitMillis;
    }

    @Override // org.joda.time.DurationField
    public long getMillis(int i14, long j14) {
        return i14 * this.iUnitMillis;
    }

    @Override // org.joda.time.DurationField
    public final long getUnitMillis() {
        return this.iUnitMillis;
    }

    @Override // org.joda.time.DurationField
    public long getValueAsLong(long j14, long j15) {
        return j14 / this.iUnitMillis;
    }

    public int hashCode() {
        long j14 = this.iUnitMillis;
        return ((int) (j14 ^ (j14 >>> 32))) + getType().hashCode();
    }

    @Override // org.joda.time.DurationField
    public final boolean isPrecise() {
        return true;
    }

    @Override // org.joda.time.DurationField
    public long getMillis(long j14, long j15) {
        return FieldUtils.safeMultiply(j14, this.iUnitMillis);
    }

    @Override // org.joda.time.DurationField
    public long add(long j14, long j15) {
        return FieldUtils.safeAdd(j14, FieldUtils.safeMultiply(j15, this.iUnitMillis));
    }
}
