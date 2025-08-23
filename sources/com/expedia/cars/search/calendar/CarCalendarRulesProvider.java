package com.expedia.cars.search.calendar;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.calendar.CalendarRulesProvider;
import com.expedia.bookings.androidcommon.calendar.FetchCalendarRulesParameters;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.cars.C13193R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarCalendarRulesProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/cars/search/calendar/CarCalendarRulesProvider;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRulesProvider;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "getRules", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "fetchCalendarRulesParameters", "Lcom/expedia/bookings/androidcommon/calendar/FetchCalendarRulesParameters;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarCalendarRulesProvider implements CalendarRulesProvider {
    public static final int $stable = 8;

    @NotNull
    private final IFetchResources fetchResources;

    public CarCalendarRulesProvider(@NotNull IFetchResources fetchResources) {
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        this.fetchResources = fetchResources;
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarRulesProvider
    @NotNull
    public CalendarRules getRules(FetchCalendarRulesParameters fetchCalendarRulesParameters) {
        return new CalendarRules(0, this.fetchResources.mo279873int(C13193R.integer.calendar_max_duration_range_car), false, true, false, null, 32, null);
    }
}
