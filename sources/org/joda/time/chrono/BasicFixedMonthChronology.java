package org.joda.time.chrono;

import org.joda.time.Chronology;

/* loaded from: classes11.dex */
abstract class BasicFixedMonthChronology extends BasicChronology {
    static final long MILLIS_PER_MONTH = 2592000000L;
    static final long MILLIS_PER_YEAR = 31557600000L;
    static final int MONTH_LENGTH = 30;
    private static final long serialVersionUID = 261387371998L;

    public BasicFixedMonthChronology(Chronology chronology, Object obj, int i14) {
        super(chronology, obj, i14);
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long getAverageMillisPerMonth() {
        return MILLIS_PER_MONTH;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long getAverageMillisPerYear() {
        return MILLIS_PER_YEAR;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long getAverageMillisPerYearDividedByTwo() {
        return 15778800000L;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getDayOfMonth(long j14) {
        return ((getDayOfYear(j14) - 1) % 30) + 1;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getDaysInMonthMax() {
        return 30;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getDaysInYearMonth(int i14, int i15) {
        if (i15 != 13) {
            return 30;
        }
        return isLeapYear(i14) ? 6 : 5;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getMaxMonth() {
        return 13;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getMonthOfYear(long j14) {
        return ((getDayOfYear(j14) - 1) / 30) + 1;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long getTotalMillisByYearMonth(int i14, int i15) {
        return (i15 - 1) * MILLIS_PER_MONTH;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long getYearDifference(long j14, long j15) {
        int year = getYear(j14);
        int year2 = getYear(j15);
        long yearMillis = j14 - getYearMillis(year);
        int i14 = year - year2;
        if (yearMillis < j15 - getYearMillis(year2)) {
            i14--;
        }
        return i14;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public boolean isLeapYear(int i14) {
        return (i14 & 3) == 3;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long setYear(long j14, int i14) {
        int dayOfYear = getDayOfYear(j14, getYear(j14));
        int millisOfDay = getMillisOfDay(j14);
        if (dayOfYear > 365 && !isLeapYear(i14)) {
            dayOfYear--;
        }
        return getYearMonthDayMillis(i14, 1, dayOfYear) + millisOfDay;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getDaysInMonthMax(int i14) {
        return i14 != 13 ? 30 : 6;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getMonthOfYear(long j14, int i14) {
        return ((int) ((j14 - getYearMillis(i14)) / MILLIS_PER_MONTH)) + 1;
    }
}
