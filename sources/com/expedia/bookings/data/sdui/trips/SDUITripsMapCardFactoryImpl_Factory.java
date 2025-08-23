package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsMapCardFactoryImpl_Factory implements InterfaceC86007c<SDUITripsMapCardFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionOrActionContainerFactory> actionFactoryProvider;
    private final InterfaceC83974a<SDUIImpressionAnalyticsFactory> impressionAnalyticsFactoryProvider;

    public SDUITripsMapCardFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a2) {
        this.actionFactoryProvider = interfaceC83974a;
        this.impressionAnalyticsFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsMapCardFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a2) {
        return new SDUITripsMapCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsMapCardFactoryImpl newInstance(SDUITripsActionOrActionContainerFactory sDUITripsActionOrActionContainerFactory, SDUIImpressionAnalyticsFactory sDUIImpressionAnalyticsFactory) {
        return new SDUITripsMapCardFactoryImpl(sDUITripsActionOrActionContainerFactory, sDUIImpressionAnalyticsFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsMapCardFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get(), this.impressionAnalyticsFactoryProvider.get());
    }
}
