package com.expedia.search.p140ui.component.factory;

import com.expedia.bookings.androidcommon.calendar.CalendarDateSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormDateFieldFactoryImpl_Factory implements InterfaceC86007c<SearchFormDateFieldFactoryImpl> {
    private final InterfaceC83974a<CalendarDateSource> calendarDateSourceProvider;
    private final InterfaceC83974a<SearchFormInputFieldFactory> inputFieldFactoryProvider;

    public SearchFormDateFieldFactoryImpl_Factory(InterfaceC83974a<SearchFormInputFieldFactory> interfaceC83974a, InterfaceC83974a<CalendarDateSource> interfaceC83974a2) {
        this.inputFieldFactoryProvider = interfaceC83974a;
        this.calendarDateSourceProvider = interfaceC83974a2;
    }

    public static SearchFormDateFieldFactoryImpl_Factory create(InterfaceC83974a<SearchFormInputFieldFactory> interfaceC83974a, InterfaceC83974a<CalendarDateSource> interfaceC83974a2) {
        return new SearchFormDateFieldFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SearchFormDateFieldFactoryImpl newInstance(SearchFormInputFieldFactory searchFormInputFieldFactory, CalendarDateSource calendarDateSource) {
        return new SearchFormDateFieldFactoryImpl(searchFormInputFieldFactory, calendarDateSource);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormDateFieldFactoryImpl get() {
        return newInstance(this.inputFieldFactoryProvider.get(), this.calendarDateSourceProvider.get());
    }
}
