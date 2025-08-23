package org.joda.time.field;

import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;

/* loaded from: classes11.dex */
public class DecoratedDurationField extends BaseDurationField {
    private static final long serialVersionUID = 8019982251647420015L;
    private final DurationField iField;

    public DecoratedDurationField(DurationField durationField, DurationFieldType durationFieldType) {
        super(durationFieldType);
        if (durationField == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        if (!durationField.isSupported()) {
            throw new IllegalArgumentException("The field must be supported");
        }
        this.iField = durationField;
    }

    @Override // org.joda.time.DurationField
    public long add(long j14, int i14) {
        return this.iField.add(j14, i14);
    }

    @Override // org.joda.time.DurationField
    public long getDifferenceAsLong(long j14, long j15) {
        return this.iField.getDifferenceAsLong(j14, j15);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(int i14, long j14) {
        return this.iField.getMillis(i14, j14);
    }

    @Override // org.joda.time.DurationField
    public long getUnitMillis() {
        return this.iField.getUnitMillis();
    }

    @Override // org.joda.time.DurationField
    public long getValueAsLong(long j14, long j15) {
        return this.iField.getValueAsLong(j14, j15);
    }

    public final DurationField getWrappedField() {
        return this.iField;
    }

    @Override // org.joda.time.DurationField
    public boolean isPrecise() {
        return this.iField.isPrecise();
    }

    @Override // org.joda.time.DurationField
    public long add(long j14, long j15) {
        return this.iField.add(j14, j15);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(long j14, long j15) {
        return this.iField.getMillis(j14, j15);
    }
}
