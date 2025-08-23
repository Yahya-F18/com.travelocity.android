package org.joda.time.field;

import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;

/* loaded from: classes11.dex */
public abstract class ImpreciseDateTimeField extends BaseDateTimeField {
    private static final long serialVersionUID = 7190739608550251860L;
    private final DurationField iDurationField;
    final long iUnitMillis;

    public final class LinkedDurationField extends BaseDurationField {
        private static final long serialVersionUID = -203813474600094134L;

        public LinkedDurationField(DurationFieldType durationFieldType) {
            super(durationFieldType);
        }

        @Override // org.joda.time.DurationField
        public long add(long j14, int i14) {
            return ImpreciseDateTimeField.this.add(j14, i14);
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.DurationField
        public int getDifference(long j14, long j15) {
            return ImpreciseDateTimeField.this.getDifference(j14, j15);
        }

        @Override // org.joda.time.DurationField
        public long getDifferenceAsLong(long j14, long j15) {
            return ImpreciseDateTimeField.this.getDifferenceAsLong(j14, j15);
        }

        @Override // org.joda.time.DurationField
        public long getMillis(int i14, long j14) {
            return ImpreciseDateTimeField.this.add(j14, i14) - j14;
        }

        @Override // org.joda.time.DurationField
        public long getUnitMillis() {
            return ImpreciseDateTimeField.this.iUnitMillis;
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.DurationField
        public int getValue(long j14, long j15) {
            return ImpreciseDateTimeField.this.getDifference(j14 + j15, j15);
        }

        @Override // org.joda.time.DurationField
        public long getValueAsLong(long j14, long j15) {
            return ImpreciseDateTimeField.this.getDifferenceAsLong(j14 + j15, j15);
        }

        @Override // org.joda.time.DurationField
        public boolean isPrecise() {
            return false;
        }

        @Override // org.joda.time.DurationField
        public long add(long j14, long j15) {
            return ImpreciseDateTimeField.this.add(j14, j15);
        }

        @Override // org.joda.time.DurationField
        public long getMillis(long j14, long j15) {
            return ImpreciseDateTimeField.this.add(j15, j14) - j15;
        }
    }

    public ImpreciseDateTimeField(DateTimeFieldType dateTimeFieldType, long j14) {
        super(dateTimeFieldType);
        this.iUnitMillis = j14;
        this.iDurationField = new LinkedDurationField(dateTimeFieldType.getDurationType());
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract long add(long j14, int i14);

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract long add(long j14, long j15);

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract int get(long j14);

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public int getDifference(long j14, long j15) {
        return FieldUtils.safeToInt(getDifferenceAsLong(j14, j15));
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long getDifferenceAsLong(long j14, long j15) {
        if (j14 < j15) {
            return -getDifferenceAsLong(j15, j14);
        }
        long j16 = (j14 - j15) / this.iUnitMillis;
        if (add(j15, j16) >= j14) {
            if (add(j15, j16) > j14) {
                do {
                    j16--;
                } while (add(j15, j16) > j14);
            }
            return j16;
        }
        while (true) {
            long j17 = j16 + 1;
            if (add(j15, j17) > j14) {
                return j16;
            }
            j16 = j17;
        }
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public final DurationField getDurationField() {
        return this.iDurationField;
    }

    public final long getDurationUnitMillis() {
        return this.iUnitMillis;
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract DurationField getRangeDurationField();

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract long roundFloor(long j14);

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract long set(long j14, int i14);
}
