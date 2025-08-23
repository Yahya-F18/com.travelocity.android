package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsFlightPathMapCardFactoryImpl_Factory implements InterfaceC86007c<SDUITripsFlightPathMapCardFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionOrActionContainerFactory> actionFactoryProvider;
    private final InterfaceC83974a<SDUIImpressionAnalyticsFactory> impressionAnalyticsFactoryProvider;

    public SDUITripsFlightPathMapCardFactoryImpl_Factory(InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a, InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a2) {
        this.impressionAnalyticsFactoryProvider = interfaceC83974a;
        this.actionFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsFlightPathMapCardFactoryImpl_Factory create(InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a, InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a2) {
        return new SDUITripsFlightPathMapCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsFlightPathMapCardFactoryImpl newInstance(SDUIImpressionAnalyticsFactory sDUIImpressionAnalyticsFactory, SDUITripsActionOrActionContainerFactory sDUITripsActionOrActionContainerFactory) {
        return new SDUITripsFlightPathMapCardFactoryImpl(sDUIImpressionAnalyticsFactory, sDUITripsActionOrActionContainerFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsFlightPathMapCardFactoryImpl get() {
        return newInstance(this.impressionAnalyticsFactoryProvider.get(), this.actionFactoryProvider.get());
    }
}
