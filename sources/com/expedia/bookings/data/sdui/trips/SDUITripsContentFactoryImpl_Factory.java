package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsContentFactoryImpl_Factory implements InterfaceC86007c<SDUITripsContentFactoryImpl> {
    private final InterfaceC83974a<SDUITripsContentListFactory> tripsContentListFactoryProvider;
    private final InterfaceC83974a<SDUITripsEmblemsInlineContentFactory> tripsEmblemsInlineContentFactoryProvider;

    public SDUITripsContentFactoryImpl_Factory(InterfaceC83974a<SDUITripsContentListFactory> interfaceC83974a, InterfaceC83974a<SDUITripsEmblemsInlineContentFactory> interfaceC83974a2) {
        this.tripsContentListFactoryProvider = interfaceC83974a;
        this.tripsEmblemsInlineContentFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsContentFactoryImpl_Factory create(InterfaceC83974a<SDUITripsContentListFactory> interfaceC83974a, InterfaceC83974a<SDUITripsEmblemsInlineContentFactory> interfaceC83974a2) {
        return new SDUITripsContentFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsContentFactoryImpl newInstance(SDUITripsContentListFactory sDUITripsContentListFactory, SDUITripsEmblemsInlineContentFactory sDUITripsEmblemsInlineContentFactory) {
        return new SDUITripsContentFactoryImpl(sDUITripsContentListFactory, sDUITripsEmblemsInlineContentFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsContentFactoryImpl get() {
        return newInstance(this.tripsContentListFactoryProvider.get(), this.tripsEmblemsInlineContentFactoryProvider.get());
    }
}
