package com.expedia.bookings.androidcommon.calendar;

import com.expedia.bookings.utils.time.BaseJodaUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: CalendarRules.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0016\u001a\u00020\nJ\u0006\u0010\u0017\u001a\u00020\nJ\u001a\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\nJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\nHÂ\u0003JG\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010#\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000e\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "", "maxDuration", "", "maxRangeFromToday", "sameStartEndDateAllowed", "", "startDateOnlyAllowed", "endDateOverMaxRangeByOneAllowed", "firstAvailableDateOverride", "Lorg/joda/time/LocalDate;", "<init>", "(IIZZZLorg/joda/time/LocalDate;)V", "getMaxDuration", "()I", "getMaxRangeFromToday", "setMaxRangeFromToday", "(I)V", "getSameStartEndDateAllowed", "()Z", "getStartDateOnlyAllowed", "getEndDateOverMaxRangeByOneAllowed", "getFirstAvailableDate", "getLastAvailableDate", "setDateRangeForSelection", "", "startDate", "endDate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CalendarRules {
    public static final int $stable = 8;
    private final boolean endDateOverMaxRangeByOneAllowed;
    private LocalDate firstAvailableDateOverride;
    private final int maxDuration;
    private int maxRangeFromToday;
    private final boolean sameStartEndDateAllowed;
    private final boolean startDateOnlyAllowed;

    public CalendarRules(int i14, int i15, boolean z14, boolean z15, boolean z16, LocalDate localDate) {
        this.maxDuration = i14;
        this.maxRangeFromToday = i15;
        this.sameStartEndDateAllowed = z14;
        this.startDateOnlyAllowed = z15;
        this.endDateOverMaxRangeByOneAllowed = z16;
        this.firstAvailableDateOverride = localDate;
    }

    /* renamed from: component6, reason: from getter */
    private final LocalDate getFirstAvailableDateOverride() {
        return this.firstAvailableDateOverride;
    }

    public static /* synthetic */ CalendarRules copy$default(CalendarRules calendarRules, int i14, int i15, boolean z14, boolean z15, boolean z16, LocalDate localDate, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = calendarRules.maxDuration;
        }
        if ((i16 & 2) != 0) {
            i15 = calendarRules.maxRangeFromToday;
        }
        if ((i16 & 4) != 0) {
            z14 = calendarRules.sameStartEndDateAllowed;
        }
        if ((i16 & 8) != 0) {
            z15 = calendarRules.startDateOnlyAllowed;
        }
        if ((i16 & 16) != 0) {
            z16 = calendarRules.endDateOverMaxRangeByOneAllowed;
        }
        if ((i16 & 32) != 0) {
            localDate = calendarRules.firstAvailableDateOverride;
        }
        boolean z17 = z16;
        LocalDate localDate2 = localDate;
        return calendarRules.copy(i14, i15, z14, z15, z17, localDate2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getMaxDuration() {
        return this.maxDuration;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMaxRangeFromToday() {
        return this.maxRangeFromToday;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getSameStartEndDateAllowed() {
        return this.sameStartEndDateAllowed;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getStartDateOnlyAllowed() {
        return this.startDateOnlyAllowed;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getEndDateOverMaxRangeByOneAllowed() {
        return this.endDateOverMaxRangeByOneAllowed;
    }

    @NotNull
    public final CalendarRules copy(int maxDuration, int maxRangeFromToday, boolean sameStartEndDateAllowed, boolean startDateOnlyAllowed, boolean endDateOverMaxRangeByOneAllowed, LocalDate firstAvailableDateOverride) {
        return new CalendarRules(maxDuration, maxRangeFromToday, sameStartEndDateAllowed, startDateOnlyAllowed, endDateOverMaxRangeByOneAllowed, firstAvailableDateOverride);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarRules)) {
            return false;
        }
        CalendarRules calendarRules = (CalendarRules) other;
        return this.maxDuration == calendarRules.maxDuration && this.maxRangeFromToday == calendarRules.maxRangeFromToday && this.sameStartEndDateAllowed == calendarRules.sameStartEndDateAllowed && this.startDateOnlyAllowed == calendarRules.startDateOnlyAllowed && this.endDateOverMaxRangeByOneAllowed == calendarRules.endDateOverMaxRangeByOneAllowed && Intrinsics.m123810e(this.firstAvailableDateOverride, calendarRules.firstAvailableDateOverride);
    }

    public final boolean getEndDateOverMaxRangeByOneAllowed() {
        return this.endDateOverMaxRangeByOneAllowed;
    }

    @NotNull
    public final LocalDate getFirstAvailableDate() {
        LocalDate localDate = this.firstAvailableDateOverride;
        if (localDate != null) {
            return localDate;
        }
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        return localDateNow;
    }

    @NotNull
    public final LocalDate getLastAvailableDate() {
        LocalDate localDatePlusDays = LocalDate.now().plusDays(this.maxRangeFromToday);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return localDatePlusDays;
    }

    public final int getMaxDuration() {
        return this.maxDuration;
    }

    public final int getMaxRangeFromToday() {
        return this.maxRangeFromToday;
    }

    public final boolean getSameStartEndDateAllowed() {
        return this.sameStartEndDateAllowed;
    }

    public final boolean getStartDateOnlyAllowed() {
        return this.startDateOnlyAllowed;
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.maxDuration) * 31) + Integer.hashCode(this.maxRangeFromToday)) * 31) + Boolean.hashCode(this.sameStartEndDateAllowed)) * 31) + Boolean.hashCode(this.startDateOnlyAllowed)) * 31) + Boolean.hashCode(this.endDateOverMaxRangeByOneAllowed)) * 31;
        LocalDate localDate = this.firstAvailableDateOverride;
        return iHashCode + (localDate == null ? 0 : localDate.hashCode());
    }

    public final void setDateRangeForSelection(LocalDate startDate, LocalDate endDate) {
        this.firstAvailableDateOverride = startDate;
        this.maxRangeFromToday = BaseJodaUtils.daysBetween(LocalDate.now(), endDate);
    }

    public final void setMaxRangeFromToday(int i14) {
        this.maxRangeFromToday = i14;
    }

    @NotNull
    public String toString() {
        return "CalendarRules(maxDuration=" + this.maxDuration + ", maxRangeFromToday=" + this.maxRangeFromToday + ", sameStartEndDateAllowed=" + this.sameStartEndDateAllowed + ", startDateOnlyAllowed=" + this.startDateOnlyAllowed + ", endDateOverMaxRangeByOneAllowed=" + this.endDateOverMaxRangeByOneAllowed + ", firstAvailableDateOverride=" + this.firstAvailableDateOverride + ")";
    }

    public /* synthetic */ CalendarRules(int i14, int i15, boolean z14, boolean z15, boolean z16, LocalDate localDate, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15, z14, z15, z16, (i16 & 32) != 0 ? null : localDate);
    }
}
