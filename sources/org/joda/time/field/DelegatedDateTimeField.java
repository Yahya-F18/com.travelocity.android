package org.joda.time.field;

import java.io.Serializable;
import java.util.Locale;
import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationField;
import org.joda.time.ReadablePartial;

/* loaded from: classes11.dex */
public class DelegatedDateTimeField extends DateTimeField implements Serializable {
    private static final long serialVersionUID = -4730164440214502503L;
    private final DateTimeField iField;
    private final DurationField iRangeDurationField;
    private final DateTimeFieldType iType;

    public DelegatedDateTimeField(DateTimeField dateTimeField) {
        this(dateTimeField, null);
    }

    @Override // org.joda.time.DateTimeField
    public long add(long j14, int i14) {
        return this.iField.add(j14, i14);
    }

    @Override // org.joda.time.DateTimeField
    public long addWrapField(long j14, int i14) {
        return this.iField.addWrapField(j14, i14);
    }

    @Override // org.joda.time.DateTimeField
    public int[] addWrapPartial(ReadablePartial readablePartial, int i14, int[] iArr, int i15) {
        return this.iField.addWrapPartial(readablePartial, i14, iArr, i15);
    }

    @Override // org.joda.time.DateTimeField
    public int get(long j14) {
        return this.iField.get(j14);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(long j14, Locale locale) {
        return this.iField.getAsShortText(j14, locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(long j14, Locale locale) {
        return this.iField.getAsText(j14, locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getDifference(long j14, long j15) {
        return this.iField.getDifference(j14, j15);
    }

    @Override // org.joda.time.DateTimeField
    public long getDifferenceAsLong(long j14, long j15) {
        return this.iField.getDifferenceAsLong(j14, j15);
    }

    @Override // org.joda.time.DateTimeField
    public DurationField getDurationField() {
        return this.iField.getDurationField();
    }

    @Override // org.joda.time.DateTimeField
    public int getLeapAmount(long j14) {
        return this.iField.getLeapAmount(j14);
    }

    @Override // org.joda.time.DateTimeField
    public DurationField getLeapDurationField() {
        return this.iField.getLeapDurationField();
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumShortTextLength(Locale locale) {
        return this.iField.getMaximumShortTextLength(locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumTextLength(Locale locale) {
        return this.iField.getMaximumTextLength(locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue() {
        return this.iField.getMaximumValue();
    }

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue() {
        return this.iField.getMinimumValue();
    }

    @Override // org.joda.time.DateTimeField
    public String getName() {
        return this.iType.getName();
    }

    @Override // org.joda.time.DateTimeField
    public DurationField getRangeDurationField() {
        DurationField durationField = this.iRangeDurationField;
        return durationField != null ? durationField : this.iField.getRangeDurationField();
    }

    @Override // org.joda.time.DateTimeField
    public DateTimeFieldType getType() {
        return this.iType;
    }

    public final DateTimeField getWrappedField() {
        return this.iField;
    }

    @Override // org.joda.time.DateTimeField
    public boolean isLeap(long j14) {
        return this.iField.isLeap(j14);
    }

    @Override // org.joda.time.DateTimeField
    public boolean isLenient() {
        return this.iField.isLenient();
    }

    @Override // org.joda.time.DateTimeField
    public boolean isSupported() {
        return this.iField.isSupported();
    }

    @Override // org.joda.time.DateTimeField
    public long remainder(long j14) {
        return this.iField.remainder(j14);
    }

    @Override // org.joda.time.DateTimeField
    public long roundCeiling(long j14) {
        return this.iField.roundCeiling(j14);
    }

    @Override // org.joda.time.DateTimeField
    public long roundFloor(long j14) {
        return this.iField.roundFloor(j14);
    }

    @Override // org.joda.time.DateTimeField
    public long roundHalfCeiling(long j14) {
        return this.iField.roundHalfCeiling(j14);
    }

    @Override // org.joda.time.DateTimeField
    public long roundHalfEven(long j14) {
        return this.iField.roundHalfEven(j14);
    }

    @Override // org.joda.time.DateTimeField
    public long roundHalfFloor(long j14) {
        return this.iField.roundHalfFloor(j14);
    }

    @Override // org.joda.time.DateTimeField
    public long set(long j14, int i14) {
        return this.iField.set(j14, i14);
    }

    @Override // org.joda.time.DateTimeField
    public String toString() {
        return "DateTimeField[" + getName() + ']';
    }

    public DelegatedDateTimeField(DateTimeField dateTimeField, DateTimeFieldType dateTimeFieldType) {
        this(dateTimeField, null, dateTimeFieldType);
    }

    @Override // org.joda.time.DateTimeField
    public long add(long j14, long j15) {
        return this.iField.add(j14, j15);
    }

    @Override // org.joda.time.DateTimeField
    public int[] addWrapField(ReadablePartial readablePartial, int i14, int[] iArr, int i15) {
        return this.iField.addWrapField(readablePartial, i14, iArr, i15);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(long j14) {
        return this.iField.getAsShortText(j14);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(long j14) {
        return this.iField.getAsText(j14);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue(long j14) {
        return this.iField.getMaximumValue(j14);
    }

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue(long j14) {
        return this.iField.getMinimumValue(j14);
    }

    @Override // org.joda.time.DateTimeField
    public long set(long j14, String str, Locale locale) {
        return this.iField.set(j14, str, locale);
    }

    public DelegatedDateTimeField(DateTimeField dateTimeField, DurationField durationField, DateTimeFieldType dateTimeFieldType) {
        if (dateTimeField != null) {
            this.iField = dateTimeField;
            this.iRangeDurationField = durationField;
            this.iType = dateTimeFieldType == null ? dateTimeField.getType() : dateTimeFieldType;
            return;
        }
        throw new IllegalArgumentException("The field must not be null");
    }

    @Override // org.joda.time.DateTimeField
    public int[] add(ReadablePartial readablePartial, int i14, int[] iArr, int i15) {
        return this.iField.add(readablePartial, i14, iArr, i15);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(ReadablePartial readablePartial, int i14, Locale locale) {
        return this.iField.getAsShortText(readablePartial, i14, locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(ReadablePartial readablePartial, int i14, Locale locale) {
        return this.iField.getAsText(readablePartial, i14, locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue(ReadablePartial readablePartial) {
        return this.iField.getMaximumValue(readablePartial);
    }

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue(ReadablePartial readablePartial) {
        return this.iField.getMinimumValue(readablePartial);
    }

    @Override // org.joda.time.DateTimeField
    public long set(long j14, String str) {
        return this.iField.set(j14, str);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(ReadablePartial readablePartial, Locale locale) {
        return this.iField.getAsShortText(readablePartial, locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(ReadablePartial readablePartial, Locale locale) {
        return this.iField.getAsText(readablePartial, locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue(ReadablePartial readablePartial, int[] iArr) {
        return this.iField.getMaximumValue(readablePartial, iArr);
    }

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue(ReadablePartial readablePartial, int[] iArr) {
        return this.iField.getMinimumValue(readablePartial, iArr);
    }

    @Override // org.joda.time.DateTimeField
    public int[] set(ReadablePartial readablePartial, int i14, int[] iArr, int i15) {
        return this.iField.set(readablePartial, i14, iArr, i15);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(int i14, Locale locale) {
        return this.iField.getAsShortText(i14, locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(int i14, Locale locale) {
        return this.iField.getAsText(i14, locale);
    }

    @Override // org.joda.time.DateTimeField
    public int[] set(ReadablePartial readablePartial, int i14, int[] iArr, String str, Locale locale) {
        return this.iField.set(readablePartial, i14, iArr, str, locale);
    }
}
