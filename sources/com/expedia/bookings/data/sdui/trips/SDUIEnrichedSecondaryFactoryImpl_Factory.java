package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIEnrichedSecondaryFactoryImpl_Factory implements InterfaceC86007c<SDUIEnrichedSecondaryFactoryImpl> {
    private final InterfaceC83974a<SDUITripsSlimCardSubTextFactory> slimCardSubTextFactoryProvider;

    public SDUIEnrichedSecondaryFactoryImpl_Factory(InterfaceC83974a<SDUITripsSlimCardSubTextFactory> interfaceC83974a) {
        this.slimCardSubTextFactoryProvider = interfaceC83974a;
    }

    public static SDUIEnrichedSecondaryFactoryImpl_Factory create(InterfaceC83974a<SDUITripsSlimCardSubTextFactory> interfaceC83974a) {
        return new SDUIEnrichedSecondaryFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUIEnrichedSecondaryFactoryImpl newInstance(SDUITripsSlimCardSubTextFactory sDUITripsSlimCardSubTextFactory) {
        return new SDUIEnrichedSecondaryFactoryImpl(sDUITripsSlimCardSubTextFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUIEnrichedSecondaryFactoryImpl get() {
        return newInstance(this.slimCardSubTextFactoryProvider.get());
    }
}
