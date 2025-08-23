package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsImageSlimCardFactoryImpl_Factory implements InterfaceC86007c<SDUITripsImageSlimCardFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionOrActionContainerFactory> actionFactoryProvider;
    private final InterfaceC83974a<SDUITripsCardIconFactory> cardIconFactoryProvider;
    private final InterfaceC83974a<SDUITripsEGDSBadgeFactory> egdsBadgeFactoryProvider;
    private final InterfaceC83974a<SDUIImpressionAnalyticsFactory> impressionAnalyticsFactoryProvider;
    private final InterfaceC83974a<SDUITripsSignalFactory> signalFactoryProvider;

    public SDUITripsImageSlimCardFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsEGDSBadgeFactory> interfaceC83974a3, InterfaceC83974a<SDUITripsCardIconFactory> interfaceC83974a4, InterfaceC83974a<SDUITripsSignalFactory> interfaceC83974a5) {
        this.actionFactoryProvider = interfaceC83974a;
        this.impressionAnalyticsFactoryProvider = interfaceC83974a2;
        this.egdsBadgeFactoryProvider = interfaceC83974a3;
        this.cardIconFactoryProvider = interfaceC83974a4;
        this.signalFactoryProvider = interfaceC83974a5;
    }

    public static SDUITripsImageSlimCardFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a, InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsEGDSBadgeFactory> interfaceC83974a3, InterfaceC83974a<SDUITripsCardIconFactory> interfaceC83974a4, InterfaceC83974a<SDUITripsSignalFactory> interfaceC83974a5) {
        return new SDUITripsImageSlimCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static SDUITripsImageSlimCardFactoryImpl newInstance(SDUITripsActionOrActionContainerFactory sDUITripsActionOrActionContainerFactory, SDUIImpressionAnalyticsFactory sDUIImpressionAnalyticsFactory, SDUITripsEGDSBadgeFactory sDUITripsEGDSBadgeFactory, SDUITripsCardIconFactory sDUITripsCardIconFactory, SDUITripsSignalFactory sDUITripsSignalFactory) {
        return new SDUITripsImageSlimCardFactoryImpl(sDUITripsActionOrActionContainerFactory, sDUIImpressionAnalyticsFactory, sDUITripsEGDSBadgeFactory, sDUITripsCardIconFactory, sDUITripsSignalFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsImageSlimCardFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get(), this.impressionAnalyticsFactoryProvider.get(), this.egdsBadgeFactoryProvider.get(), this.cardIconFactoryProvider.get(), this.signalFactoryProvider.get());
    }
}
