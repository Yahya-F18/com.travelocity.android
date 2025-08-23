package com.expedia.hotels.infosite.details.viewModel;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel_MembersInjector;
import com.expedia.hotels.utils.HotelEventsUtil;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class HotelDetailViewModel_MembersInjector implements InterfaceC53110b<HotelDetailViewModel> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<HotelEventsUtil> hotelEventUtilProvider;
    private final InterfaceC83974a<EGWebViewLauncher> p0Provider;

    public HotelDetailViewModel_MembersInjector(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<AnalyticsLogger> interfaceC83974a2, InterfaceC83974a<HotelEventsUtil> interfaceC83974a3) {
        this.p0Provider = interfaceC83974a;
        this.analyticsLoggerProvider = interfaceC83974a2;
        this.hotelEventUtilProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<HotelDetailViewModel> create(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<AnalyticsLogger> interfaceC83974a2, InterfaceC83974a<HotelEventsUtil> interfaceC83974a3) {
        return new HotelDetailViewModel_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectAnalyticsLogger(HotelDetailViewModel hotelDetailViewModel, AnalyticsLogger analyticsLogger) {
        hotelDetailViewModel.analyticsLogger = analyticsLogger;
    }

    public static void injectHotelEventUtil(HotelDetailViewModel hotelDetailViewModel, HotelEventsUtil hotelEventsUtil) {
        hotelDetailViewModel.hotelEventUtil = hotelEventsUtil;
    }

    public void injectMembers(HotelDetailViewModel hotelDetailViewModel) {
        BaseHotelDetailViewModel_MembersInjector.injectSetEgWebViewLauncher(hotelDetailViewModel, this.p0Provider.get());
        injectAnalyticsLogger(hotelDetailViewModel, this.analyticsLoggerProvider.get());
        injectHotelEventUtil(hotelDetailViewModel, this.hotelEventUtilProvider.get());
    }
}
