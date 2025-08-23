package com.expedia.hotels.utils;

import com.expedia.bookings.analytics.AnalyticsLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelEventsUtil_Factory implements InterfaceC86007c<HotelEventsUtil> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;

    public HotelEventsUtil_Factory(InterfaceC83974a<AnalyticsLogger> interfaceC83974a) {
        this.analyticsLoggerProvider = interfaceC83974a;
    }

    public static HotelEventsUtil_Factory create(InterfaceC83974a<AnalyticsLogger> interfaceC83974a) {
        return new HotelEventsUtil_Factory(interfaceC83974a);
    }

    public static HotelEventsUtil newInstance(AnalyticsLogger analyticsLogger) {
        return new HotelEventsUtil(analyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public HotelEventsUtil get() {
        return newInstance(this.analyticsLoggerProvider.get());
    }
}
