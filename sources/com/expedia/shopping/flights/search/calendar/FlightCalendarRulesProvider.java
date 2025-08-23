package com.expedia.shopping.flights.search.calendar;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.calendar.CalendarRulesProvider;
import com.expedia.bookings.androidcommon.calendar.FetchCalendarRulesParameters;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightCalendarRulesProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/calendar/FlightCalendarRulesProvider;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRulesProvider;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "roundTrip", "", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Z)V", "getRules", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "fetchCalendarRulesParameters", "Lcom/expedia/bookings/androidcommon/calendar/FetchCalendarRulesParameters;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightCalendarRulesProvider implements CalendarRulesProvider {
    public static final int $stable = 8;

    @NotNull
    private final IFetchResources fetchResources;
    private final boolean roundTrip;

    public FlightCalendarRulesProvider(@NotNull IFetchResources fetchResources, boolean z14) {
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        this.fetchResources = fetchResources;
        this.roundTrip = z14;
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarRulesProvider
    @NotNull
    public CalendarRules getRules(FetchCalendarRulesParameters fetchCalendarRulesParameters) {
        CalendarRules calendarRules = new CalendarRules(this.roundTrip ? this.fetchResources.mo279873int(C9869R.integer.calendar_max_duration_range_flight) : 0, this.fetchResources.mo279873int(C9869R.integer.calendar_max_duration_range_flight), true, true, false, null, 32, null);
        if (fetchCalendarRulesParameters != null && fetchCalendarRulesParameters.getStartDate() != null && fetchCalendarRulesParameters.getEndDate() != null) {
            calendarRules.setDateRangeForSelection(fetchCalendarRulesParameters.getStartDate(), fetchCalendarRulesParameters.getEndDate());
        }
        return calendarRules;
    }
}
