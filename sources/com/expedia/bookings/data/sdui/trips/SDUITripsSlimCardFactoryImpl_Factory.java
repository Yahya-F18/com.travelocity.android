package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsSlimCardFactoryImpl_Factory implements InterfaceC86007c<SDUITripsSlimCardFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionOrActionContainerFactory> actionFactoryProvider;
    private final InterfaceC83974a<SDUIImpressionAnalyticsFactory> impressionAnalyticsFactoryProvider;
    private final InterfaceC83974a<SDUITripsSlimCardSubTextFactory> subTextFactoryProvider;

    public SDUITripsSlimCardFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUITripsSlimCardSubTextFactory> interfaceC83974a2, InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a3) {
        this.actionFactoryProvider = interfaceC83974a;
        this.subTextFactoryProvider = interfaceC83974a2;
        this.impressionAnalyticsFactoryProvider = interfaceC83974a3;
    }

    public static SDUITripsSlimCardFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUITripsSlimCardSubTextFactory> interfaceC83974a2, InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a3) {
        return new SDUITripsSlimCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SDUITripsSlimCardFactoryImpl newInstance(SDUITripsActionOrActionContainerFactory sDUITripsActionOrActionContainerFactory, SDUITripsSlimCardSubTextFactory sDUITripsSlimCardSubTextFactory, SDUIImpressionAnalyticsFactory sDUIImpressionAnalyticsFactory) {
        return new SDUITripsSlimCardFactoryImpl(sDUITripsActionOrActionContainerFactory, sDUITripsSlimCardSubTextFactory, sDUIImpressionAnalyticsFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsSlimCardFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get(), this.subTextFactoryProvider.get(), this.impressionAnalyticsFactoryProvider.get());
    }
}
