package com.expedia.bookings.androidcommon.calendar.utils.validation;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.Days;
import org.joda.time.LocalDate;

/* compiled from: CalendarRulesDateValidator.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\n \n*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/utils/validation/CalendarRulesDateValidator;", "", "calendarRules", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "<init>", "(Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;)V", "firstAvailableDate", "Lorg/joda/time/LocalDate;", "lastAvailableDate", "lastAvailableDatePlusOne", "kotlin.jvm.PlatformType", "Lorg/joda/time/LocalDate;", "validateStartEndDate", "", "startDate", "endDate", "validateStartDateWithInRange", "validateEndDateWithInRange", "validateDatesWithInDuration", "validateStartBeforeEndDate", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CalendarRulesDateValidator {
    public static final int $stable = 8;

    @NotNull
    private final CalendarRules calendarRules;

    @NotNull
    private final LocalDate firstAvailableDate;

    @NotNull
    private final LocalDate lastAvailableDate;
    private final LocalDate lastAvailableDatePlusOne;

    public CalendarRulesDateValidator(@NotNull CalendarRules calendarRules) {
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        this.calendarRules = calendarRules;
        this.firstAvailableDate = calendarRules.getFirstAvailableDate();
        this.lastAvailableDate = calendarRules.getLastAvailableDate();
        this.lastAvailableDatePlusOne = calendarRules.getLastAvailableDate().plusDays(1);
    }

    private final boolean validateDatesWithInDuration(LocalDate startDate, LocalDate endDate) {
        return Days.daysBetween(startDate, endDate).getDays() <= this.calendarRules.getMaxDuration();
    }

    private final boolean validateEndDateWithInRange(LocalDate endDate) {
        boolean z14;
        boolean sameStartEndDateAllowed = endDate.isEqual(this.firstAvailableDate) ? this.calendarRules.getSameStartEndDateAllowed() : true;
        if (!endDate.isAfter(this.lastAvailableDate)) {
            z14 = true;
        } else if (endDate.isEqual(this.lastAvailableDatePlusOne)) {
            sameStartEndDateAllowed = this.calendarRules.getEndDateOverMaxRangeByOneAllowed();
            z14 = true;
        } else {
            z14 = false;
        }
        return sameStartEndDateAllowed && !endDate.isBefore(this.firstAvailableDate) && z14;
    }

    private final boolean validateStartBeforeEndDate(LocalDate startDate, LocalDate endDate) {
        if (startDate.isBefore(endDate)) {
            return true;
        }
        if (startDate.isEqual(endDate)) {
            return this.calendarRules.getSameStartEndDateAllowed();
        }
        return false;
    }

    private final boolean validateStartDateWithInRange(LocalDate startDate) {
        return ((startDate.isEqual(this.lastAvailableDate) && !this.calendarRules.getSameStartEndDateAllowed() && !this.calendarRules.getStartDateOnlyAllowed() && !this.calendarRules.getEndDateOverMaxRangeByOneAllowed()) || startDate.isBefore(this.firstAvailableDate) || startDate.isAfter(this.lastAvailableDate)) ? false : true;
    }

    public final boolean validateStartEndDate(LocalDate startDate, LocalDate endDate) {
        if (startDate == null) {
            return false;
        }
        if (endDate != null) {
            return validateStartDateWithInRange(startDate) && validateEndDateWithInRange(endDate) && validateDatesWithInDuration(startDate, endDate) && validateStartBeforeEndDate(startDate, endDate);
        }
        if (this.calendarRules.getStartDateOnlyAllowed()) {
            return validateStartDateWithInRange(startDate);
        }
        return false;
    }
}
