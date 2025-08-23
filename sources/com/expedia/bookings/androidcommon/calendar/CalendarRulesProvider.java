package com.expedia.bookings.androidcommon.calendar;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CalendarRulesProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/CalendarRulesProvider;", "", "getRules", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "fetchCalendarRulesParameters", "Lcom/expedia/bookings/androidcommon/calendar/FetchCalendarRulesParameters;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface CalendarRulesProvider {

    /* compiled from: CalendarRulesProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ CalendarRules getRules$default(CalendarRulesProvider calendarRulesProvider, FetchCalendarRulesParameters fetchCalendarRulesParameters, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRules");
            }
            if ((i14 & 1) != 0) {
                fetchCalendarRulesParameters = null;
            }
            return calendarRulesProvider.getRules(fetchCalendarRulesParameters);
        }
    }

    @NotNull
    CalendarRules getRules(FetchCalendarRulesParameters fetchCalendarRulesParameters);
}
