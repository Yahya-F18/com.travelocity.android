package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsContentCardFactoryImpl_Factory implements InterfaceC86007c<SDUITripsContentCardFactoryImpl> {
    private final InterfaceC83974a<SDUIImpressionAnalyticsFactory> impressionAnalyticsFactoryProvider;
    private final InterfaceC83974a<SDUITripsContentFactory> tripsContentFactoryProvider;

    public SDUITripsContentCardFactoryImpl_Factory(InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a, InterfaceC83974a<SDUITripsContentFactory> interfaceC83974a2) {
        this.impressionAnalyticsFactoryProvider = interfaceC83974a;
        this.tripsContentFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsContentCardFactoryImpl_Factory create(InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a, InterfaceC83974a<SDUITripsContentFactory> interfaceC83974a2) {
        return new SDUITripsContentCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsContentCardFactoryImpl newInstance(SDUIImpressionAnalyticsFactory sDUIImpressionAnalyticsFactory, SDUITripsContentFactory sDUITripsContentFactory) {
        return new SDUITripsContentCardFactoryImpl(sDUIImpressionAnalyticsFactory, sDUITripsContentFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsContentCardFactoryImpl get() {
        return newInstance(this.impressionAnalyticsFactoryProvider.get(), this.tripsContentFactoryProvider.get());
    }
}
