package com.expedia.search.fallback;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.LocalDateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchHubFallbackDateFieldFactoryImpl_Factory implements InterfaceC86007c<SearchHubFallbackDateFieldFactoryImpl> {
    private final InterfaceC83974a<CalendarRules> calendarRulesProvider;
    private final InterfaceC83974a<LocalDateTimeSource> localDateTimeSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public SearchHubFallbackDateFieldFactoryImpl_Factory(InterfaceC83974a<CalendarRules> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<LocalDateTimeSource> interfaceC83974a3) {
        this.calendarRulesProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.localDateTimeSourceProvider = interfaceC83974a3;
    }

    public static SearchHubFallbackDateFieldFactoryImpl_Factory create(InterfaceC83974a<CalendarRules> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<LocalDateTimeSource> interfaceC83974a3) {
        return new SearchHubFallbackDateFieldFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SearchHubFallbackDateFieldFactoryImpl newInstance(CalendarRules calendarRules, StringSource stringSource, LocalDateTimeSource localDateTimeSource) {
        return new SearchHubFallbackDateFieldFactoryImpl(calendarRules, stringSource, localDateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public SearchHubFallbackDateFieldFactoryImpl get() {
        return newInstance(this.calendarRulesProvider.get(), this.stringSourceProvider.get(), this.localDateTimeSourceProvider.get());
    }
}
