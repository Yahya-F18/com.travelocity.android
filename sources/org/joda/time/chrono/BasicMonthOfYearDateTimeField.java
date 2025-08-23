package org.joda.time.chrono;

import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeUtils;
import org.joda.time.DurationField;
import org.joda.time.ReadablePartial;
import org.joda.time.field.FieldUtils;
import org.joda.time.field.ImpreciseDateTimeField;

/* loaded from: classes11.dex */
class BasicMonthOfYearDateTimeField extends ImpreciseDateTimeField {
    private static final int MIN = 1;
    private static final long serialVersionUID = -8258715387168736L;
    private final BasicChronology iChronology;
    private final int iLeapMonth;
    private final int iMax;

    public BasicMonthOfYearDateTimeField(BasicChronology basicChronology, int i14) {
        super(DateTimeFieldType.monthOfYear(), basicChronology.getAverageMillisPerMonth());
        this.iChronology = basicChronology;
        this.iMax = basicChronology.getMaxMonth();
        this.iLeapMonth = i14;
    }

    private Object readResolve() {
        return this.iChronology.monthOfYear();
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long add(long j14, int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        if (i14 == 0) {
            return j14;
        }
        long millisOfDay = this.iChronology.getMillisOfDay(j14);
        int year = this.iChronology.getYear(j14);
        int monthOfYear = this.iChronology.getMonthOfYear(j14, year);
        int i24 = monthOfYear - 1;
        int i25 = i24 + i14;
        if (monthOfYear <= 0 || i25 >= 0) {
            i15 = year;
        } else {
            if (Math.signum(this.iMax + i14) == Math.signum(i14)) {
                i18 = year - 1;
                i19 = i14 + this.iMax;
            } else {
                i18 = year + 1;
                i19 = i14 - this.iMax;
            }
            int i26 = i18;
            i25 = i19 + i24;
            i15 = i26;
        }
        if (i25 >= 0) {
            int i27 = this.iMax;
            i16 = i15 + (i25 / i27);
            i17 = (i25 % i27) + 1;
        } else {
            i16 = i15 + (i25 / this.iMax);
            int i28 = i16 - 1;
            int iAbs = Math.abs(i25);
            int i29 = this.iMax;
            int i34 = iAbs % i29;
            if (i34 == 0) {
                i34 = i29;
            }
            i17 = (i29 - i34) + 1;
            if (i17 != 1) {
                i16 = i28;
            }
        }
        int dayOfMonth = this.iChronology.getDayOfMonth(j14, year, monthOfYear);
        int daysInYearMonth = this.iChronology.getDaysInYearMonth(i16, i17);
        if (dayOfMonth > daysInYearMonth) {
            dayOfMonth = daysInYearMonth;
        }
        return this.iChronology.getYearMonthDayMillis(i16, i17, dayOfMonth) + millisOfDay;
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long addWrapField(long j14, int i14) {
        return set(j14, FieldUtils.getWrappedValue(get(j14), i14, 1, this.iMax));
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public int get(long j14) {
        return this.iChronology.getMonthOfYear(j14);
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long getDifferenceAsLong(long j14, long j15) {
        if (j14 < j15) {
            return -getDifference(j15, j14);
        }
        int year = this.iChronology.getYear(j14);
        int monthOfYear = this.iChronology.getMonthOfYear(j14, year);
        int year2 = this.iChronology.getYear(j15);
        int monthOfYear2 = this.iChronology.getMonthOfYear(j15, year2);
        long j16 = (((year - year2) * this.iMax) + monthOfYear) - monthOfYear2;
        int dayOfMonth = this.iChronology.getDayOfMonth(j14, year, monthOfYear);
        if (dayOfMonth == this.iChronology.getDaysInYearMonth(year, monthOfYear) && this.iChronology.getDayOfMonth(j15, year2, monthOfYear2) > dayOfMonth) {
            j15 = this.iChronology.dayOfMonth().set(j15, dayOfMonth);
        }
        return j14 - this.iChronology.getYearMonthMillis(year, monthOfYear) < j15 - this.iChronology.getYearMonthMillis(year2, monthOfYear2) ? j16 - 1 : j16;
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public int getLeapAmount(long j14) {
        return isLeap(j14) ? 1 : 0;
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public DurationField getLeapDurationField() {
        return this.iChronology.days();
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public int getMaximumValue() {
        return this.iMax;
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public int getMinimumValue() {
        return 1;
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public DurationField getRangeDurationField() {
        return this.iChronology.years();
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public boolean isLeap(long j14) {
        int year = this.iChronology.getYear(j14);
        return this.iChronology.isLeapYear(year) && this.iChronology.getMonthOfYear(j14, year) == this.iLeapMonth;
    }

    @Override // org.joda.time.DateTimeField
    public boolean isLenient() {
        return false;
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long remainder(long j14) {
        return j14 - roundFloor(j14);
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long roundFloor(long j14) {
        int year = this.iChronology.getYear(j14);
        return this.iChronology.getYearMonthMillis(year, this.iChronology.getMonthOfYear(j14, year));
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long set(long j14, int i14) {
        FieldUtils.verifyValueBounds(this, i14, 1, this.iMax);
        int year = this.iChronology.getYear(j14);
        int dayOfMonth = this.iChronology.getDayOfMonth(j14, year);
        int daysInYearMonth = this.iChronology.getDaysInYearMonth(year, i14);
        if (dayOfMonth > daysInYearMonth) {
            dayOfMonth = daysInYearMonth;
        }
        return this.iChronology.getYearMonthDayMillis(year, i14, dayOfMonth) + this.iChronology.getMillisOfDay(j14);
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long add(long j14, long j15) {
        long j16;
        long j17;
        long j18;
        int i14 = (int) j15;
        if (i14 == j15) {
            return add(j14, i14);
        }
        long millisOfDay = this.iChronology.getMillisOfDay(j14);
        int year = this.iChronology.getYear(j14);
        int monthOfYear = this.iChronology.getMonthOfYear(j14, year);
        long j19 = (monthOfYear - 1) + j15;
        if (j19 >= 0) {
            int i15 = this.iMax;
            j16 = year + (j19 / i15);
            j18 = (j19 % i15) + 1;
            j17 = millisOfDay;
        } else {
            j16 = year + (j19 / this.iMax);
            long j24 = j16 - 1;
            long jAbs = Math.abs(j19);
            int i16 = this.iMax;
            j17 = millisOfDay;
            int i17 = (int) (jAbs % i16);
            if (i17 == 0) {
                i17 = i16;
            }
            j18 = (i16 - i17) + 1;
            if (j18 != 1) {
                j16 = j24;
            }
        }
        if (j16 >= this.iChronology.getMinYear() && j16 <= this.iChronology.getMaxYear()) {
            int i18 = (int) j16;
            int i19 = (int) j18;
            int dayOfMonth = this.iChronology.getDayOfMonth(j14, year, monthOfYear);
            int daysInYearMonth = this.iChronology.getDaysInYearMonth(i18, i19);
            if (dayOfMonth > daysInYearMonth) {
                dayOfMonth = daysInYearMonth;
            }
            return this.iChronology.getYearMonthDayMillis(i18, i19, dayOfMonth) + j17;
        }
        throw new IllegalArgumentException("Magnitude of add amount is too large: " + j15);
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public int[] add(ReadablePartial readablePartial, int i14, int[] iArr, int i15) {
        if (i15 == 0) {
            return iArr;
        }
        if (readablePartial.size() > 0 && readablePartial.getFieldType(0).equals(DateTimeFieldType.monthOfYear()) && i14 == 0) {
            return set(readablePartial, 0, iArr, ((((iArr[0] - 1) + (i15 % 12)) + 12) % 12) + 1);
        }
        if (DateTimeUtils.isContiguous(readablePartial)) {
            int size = readablePartial.size();
            long j14 = 0;
            for (int i16 = 0; i16 < size; i16++) {
                j14 = readablePartial.getFieldType(i16).getField(this.iChronology).set(j14, iArr[i16]);
            }
            return this.iChronology.get(readablePartial, add(j14, i15));
        }
        return super.add(readablePartial, i14, iArr, i15);
    }
}
