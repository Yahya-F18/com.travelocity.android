package com.expedia.hotels.extensions;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.utils.GuestsPickerUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: BaseSearchParamsBuilderExtension.kt */
@Metadata(m122959d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u001a \u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u001a$\u0010\r\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a.\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a(\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00112\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0002\u001a\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a$\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a$\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a$\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a$\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u0018"}, m122960d2 = {"setValidDates", "", "Lcom/expedia/bookings/data/BaseSearchParams$Builder;", "calendarRules", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "setValidAdultsChildren", "adults", "", "children", "", "getStartDateToUse", "getEndDateToUse", "startDateToUse", "swapStartEndDateWhenEndDateBeforeStart", "Lkotlin/Pair;", "endDateToUse", "getStartDateWithRules", "getEndDateWithRules", "getEndDateInDuration", "getEndDateInRange", "getEndDateCaseSameAsStartDate", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class BaseSearchParamsBuilderExtensionKt {
    private static final LocalDate getEndDateCaseSameAsStartDate(LocalDate localDate, LocalDate localDate2, CalendarRules calendarRules) {
        if (calendarRules.getSameStartEndDateAllowed() || !Intrinsics.m123810e(localDate, localDate2)) {
            return localDate2;
        }
        if (calendarRules.getStartDateOnlyAllowed()) {
            return null;
        }
        return localDate.plusDays(1);
    }

    private static final LocalDate getEndDateInDuration(LocalDate localDate, LocalDate localDate2, CalendarRules calendarRules) {
        return (localDate2 == null || !localDate2.isAfter(localDate.plusDays(calendarRules.getMaxDuration()))) ? localDate2 : localDate.plusDays(calendarRules.getMaxDuration());
    }

    private static final LocalDate getEndDateInRange(LocalDate localDate, LocalDate localDate2, CalendarRules calendarRules) {
        LocalDate lastAvailableDate = calendarRules.getLastAvailableDate();
        if (localDate2 == null || !localDate2.isBefore(localDate)) {
            return (localDate2 == null || !localDate2.isAfter(lastAvailableDate)) ? localDate2 : calendarRules.getEndDateOverMaxRangeByOneAllowed() ? lastAvailableDate.plusDays(1) : lastAvailableDate;
        }
        if (calendarRules.getSameStartEndDateAllowed()) {
            return localDate;
        }
        if (calendarRules.getStartDateOnlyAllowed()) {
            return null;
        }
        return localDate.plusDays(1);
    }

    private static final LocalDate getEndDateToUse(LocalDate localDate, LocalDate localDate2, LocalDate localDate3, CalendarRules calendarRules) {
        if (localDate == null && calendarRules.getStartDateOnlyAllowed() && !calendarRules.getSameStartEndDateAllowed()) {
            return null;
        }
        if (localDate2 != null) {
            return localDate2;
        }
        if (calendarRules.getSameStartEndDateAllowed()) {
            return localDate3;
        }
        if (calendarRules.getStartDateOnlyAllowed()) {
            return null;
        }
        return localDate3.plusDays(1);
    }

    private static final LocalDate getEndDateWithRules(LocalDate localDate, LocalDate localDate2, CalendarRules calendarRules) {
        return getEndDateCaseSameAsStartDate(localDate, getEndDateInRange(localDate, getEndDateInDuration(localDate, localDate2, calendarRules), calendarRules), calendarRules);
    }

    private static final LocalDate getStartDateToUse(LocalDate localDate, LocalDate localDate2, CalendarRules calendarRules) {
        if (localDate != null) {
            return localDate;
        }
        if (localDate2 == null) {
            return calendarRules.getFirstAvailableDate();
        }
        if (calendarRules.getStartDateOnlyAllowed() || calendarRules.getSameStartEndDateAllowed()) {
            return localDate2;
        }
        LocalDate localDateMinusDays = localDate2.minusDays(1);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        return localDateMinusDays;
    }

    private static final LocalDate getStartDateWithRules(LocalDate localDate, CalendarRules calendarRules) {
        LocalDate firstAvailableDate = calendarRules.getFirstAvailableDate();
        LocalDate lastAvailableDate = calendarRules.getLastAvailableDate();
        if (localDate.isBefore(firstAvailableDate)) {
            return firstAvailableDate;
        }
        if (calendarRules.getEndDateOverMaxRangeByOneAllowed() || calendarRules.getSameStartEndDateAllowed() || calendarRules.getStartDateOnlyAllowed()) {
            if (localDate.isAfter(lastAvailableDate)) {
                return lastAvailableDate;
            }
        } else if (!localDate.isBefore(lastAvailableDate)) {
            LocalDate localDateMinusDays = lastAvailableDate.minusDays(1);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            return localDateMinusDays;
        }
        return localDate;
    }

    public static final void setValidAdultsChildren(@NotNull BaseSearchParams.Builder builder, int i14, @NotNull List<Integer> children) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(children, "children");
        int iMin = Math.min(GuestsPickerUtils.getMaxAdults(0), Math.max(i14, 1));
        ArrayList arrayList = new ArrayList();
        for (Object obj : children) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue >= 0 && iIntValue <= 17) {
                arrayList.add(obj);
            }
        }
        List<Integer> listI1 = CollectionsKt.m123336i1(CollectionsKt.m123328e1(arrayList), GuestsPickerUtils.getMaxChildren(iMin));
        builder.adults(iMin);
        builder.children(listI1);
    }

    public static final void setValidDates(@NotNull BaseSearchParams.Builder builder, @NotNull CalendarRules calendarRules, LocalDate localDate, LocalDate localDate2) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        LocalDate startDateToUse = getStartDateToUse(localDate, localDate2, calendarRules);
        Pair<LocalDate, LocalDate> pairSwapStartEndDateWhenEndDateBeforeStart = swapStartEndDateWhenEndDateBeforeStart(startDateToUse, getEndDateToUse(localDate, localDate2, startDateToUse, calendarRules));
        LocalDate localDateM122970e = pairSwapStartEndDateWhenEndDateBeforeStart.m122970e();
        LocalDate localDateM122971f = pairSwapStartEndDateWhenEndDateBeforeStart.m122971f();
        LocalDate startDateWithRules = getStartDateWithRules(localDateM122970e, calendarRules);
        LocalDate endDateWithRules = getEndDateWithRules(startDateWithRules, localDateM122971f, calendarRules);
        builder.startDate(startDateWithRules);
        builder.endDate(endDateWithRules);
    }

    private static final Pair<LocalDate, LocalDate> swapStartEndDateWhenEndDateBeforeStart(LocalDate localDate, LocalDate localDate2) {
        return (localDate2 == null || !localDate2.isBefore(localDate)) ? new Pair<>(localDate, localDate2) : new Pair<>(localDate2, localDate);
    }
}
