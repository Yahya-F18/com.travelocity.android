package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsImageTopCardFactoryImpl_Factory implements InterfaceC86007c<SDUITripsImageTopCardFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionOrActionContainerFactory> actionFactoryProvider;
    private final InterfaceC83974a<SDUIImpressionAnalyticsFactory> impressionAnalyticsFactoryProvider;

    public SDUITripsImageTopCardFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a2) {
        this.actionFactoryProvider = interfaceC83974a;
        this.impressionAnalyticsFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsImageTopCardFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a2) {
        return new SDUITripsImageTopCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsImageTopCardFactoryImpl newInstance(SDUITripsActionOrActionContainerFactory sDUITripsActionOrActionContainerFactory, SDUIImpressionAnalyticsFactory sDUIImpressionAnalyticsFactory) {
        return new SDUITripsImageTopCardFactoryImpl(sDUITripsActionOrActionContainerFactory, sDUIImpressionAnalyticsFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsImageTopCardFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get(), this.impressionAnalyticsFactoryProvider.get());
    }
}
