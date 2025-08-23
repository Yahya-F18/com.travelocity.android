package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIMarkFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsEmblemsInlineContentFactoryImpl_Factory implements InterfaceC86007c<SDUITripsEmblemsInlineContentFactoryImpl> {
    private final InterfaceC83974a<SDUITripsEGDSBadgeFactory> egdsBadgeFactoryProvider;
    private final InterfaceC83974a<SDUIMarkFactory> markFactoryProvider;
    private final InterfaceC83974a<SDUITripsBadgeFactory> tripsBadgeFactoryProvider;

    public SDUITripsEmblemsInlineContentFactoryImpl_Factory(InterfaceC83974a<SDUIMarkFactory> interfaceC83974a, InterfaceC83974a<SDUITripsBadgeFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsEGDSBadgeFactory> interfaceC83974a3) {
        this.markFactoryProvider = interfaceC83974a;
        this.tripsBadgeFactoryProvider = interfaceC83974a2;
        this.egdsBadgeFactoryProvider = interfaceC83974a3;
    }

    public static SDUITripsEmblemsInlineContentFactoryImpl_Factory create(InterfaceC83974a<SDUIMarkFactory> interfaceC83974a, InterfaceC83974a<SDUITripsBadgeFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsEGDSBadgeFactory> interfaceC83974a3) {
        return new SDUITripsEmblemsInlineContentFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SDUITripsEmblemsInlineContentFactoryImpl newInstance(SDUIMarkFactory sDUIMarkFactory, SDUITripsBadgeFactory sDUITripsBadgeFactory, SDUITripsEGDSBadgeFactory sDUITripsEGDSBadgeFactory) {
        return new SDUITripsEmblemsInlineContentFactoryImpl(sDUIMarkFactory, sDUITripsBadgeFactory, sDUITripsEGDSBadgeFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsEmblemsInlineContentFactoryImpl get() {
        return newInstance(this.markFactoryProvider.get(), this.tripsBadgeFactoryProvider.get(), this.egdsBadgeFactoryProvider.get());
    }
}
