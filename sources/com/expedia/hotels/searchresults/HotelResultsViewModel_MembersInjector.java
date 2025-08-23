package com.expedia.hotels.searchresults;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.hotels.utils.HotelEventsUtil;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class HotelResultsViewModel_MembersInjector implements InterfaceC53110b<HotelResultsViewModel> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<HotelEventsUtil> hotelEventUtilProvider;

    public HotelResultsViewModel_MembersInjector(InterfaceC83974a<AnalyticsLogger> interfaceC83974a, InterfaceC83974a<HotelEventsUtil> interfaceC83974a2) {
        this.analyticsLoggerProvider = interfaceC83974a;
        this.hotelEventUtilProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<HotelResultsViewModel> create(InterfaceC83974a<AnalyticsLogger> interfaceC83974a, InterfaceC83974a<HotelEventsUtil> interfaceC83974a2) {
        return new HotelResultsViewModel_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectAnalyticsLogger(HotelResultsViewModel hotelResultsViewModel, AnalyticsLogger analyticsLogger) {
        hotelResultsViewModel.analyticsLogger = analyticsLogger;
    }

    public static void injectHotelEventUtil(HotelResultsViewModel hotelResultsViewModel, HotelEventsUtil hotelEventsUtil) {
        hotelResultsViewModel.hotelEventUtil = hotelEventsUtil;
    }

    public void injectMembers(HotelResultsViewModel hotelResultsViewModel) {
        injectAnalyticsLogger(hotelResultsViewModel, this.analyticsLoggerProvider.get());
        injectHotelEventUtil(hotelResultsViewModel, this.hotelEventUtilProvider.get());
    }
}
