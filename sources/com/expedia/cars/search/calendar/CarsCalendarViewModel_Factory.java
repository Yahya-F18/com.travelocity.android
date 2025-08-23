package com.expedia.cars.search.calendar;

import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsCalendarViewModel_Factory implements InterfaceC86007c<CarsCalendarViewModel> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<CalendarTracking> calendarTrackingProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<UDSDatePickerFactory> udsDatePickerFactoryProvider;

    public CarsCalendarViewModel_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a3, InterfaceC83974a<CalendarTracking> interfaceC83974a4, InterfaceC83974a<IFetchResources> interfaceC83974a5) {
        this.stringSourceProvider = interfaceC83974a;
        this.abTestEvaluatorProvider = interfaceC83974a2;
        this.udsDatePickerFactoryProvider = interfaceC83974a3;
        this.calendarTrackingProvider = interfaceC83974a4;
        this.fetchResourcesProvider = interfaceC83974a5;
    }

    public static CarsCalendarViewModel_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a3, InterfaceC83974a<CalendarTracking> interfaceC83974a4, InterfaceC83974a<IFetchResources> interfaceC83974a5) {
        return new CarsCalendarViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CarsCalendarViewModel newInstance(StringSource stringSource, ABTestEvaluator aBTestEvaluator, UDSDatePickerFactory uDSDatePickerFactory, CalendarTracking calendarTracking, IFetchResources iFetchResources) {
        return new CarsCalendarViewModel(stringSource, aBTestEvaluator, uDSDatePickerFactory, calendarTracking, iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public CarsCalendarViewModel get() {
        return newInstance(this.stringSourceProvider.get(), this.abTestEvaluatorProvider.get(), this.udsDatePickerFactoryProvider.get(), this.calendarTrackingProvider.get(), this.fetchResourcesProvider.get());
    }
}
