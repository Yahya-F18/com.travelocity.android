package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsEmbeddedContentCardFactoryImpl_Factory implements InterfaceC86007c<SDUITripsEmbeddedContentCardFactoryImpl> {
    private final InterfaceC83974a<SDUIImpressionAnalyticsFactory> impressionAnalyticsFactoryProvider;
    private final InterfaceC83974a<SDUITripsEmbeddedContentListFactory> tripsEmbeddedContentListFactoryProvider;

    public SDUITripsEmbeddedContentCardFactoryImpl_Factory(InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a, InterfaceC83974a<SDUITripsEmbeddedContentListFactory> interfaceC83974a2) {
        this.impressionAnalyticsFactoryProvider = interfaceC83974a;
        this.tripsEmbeddedContentListFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsEmbeddedContentCardFactoryImpl_Factory create(InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a, InterfaceC83974a<SDUITripsEmbeddedContentListFactory> interfaceC83974a2) {
        return new SDUITripsEmbeddedContentCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsEmbeddedContentCardFactoryImpl newInstance(SDUIImpressionAnalyticsFactory sDUIImpressionAnalyticsFactory, SDUITripsEmbeddedContentListFactory sDUITripsEmbeddedContentListFactory) {
        return new SDUITripsEmbeddedContentCardFactoryImpl(sDUIImpressionAnalyticsFactory, sDUITripsEmbeddedContentListFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsEmbeddedContentCardFactoryImpl get() {
        return newInstance(this.impressionAnalyticsFactoryProvider.get(), this.tripsEmbeddedContentListFactoryProvider.get());
    }
}
