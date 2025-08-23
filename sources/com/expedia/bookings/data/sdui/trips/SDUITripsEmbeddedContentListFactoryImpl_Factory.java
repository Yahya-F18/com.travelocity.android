package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsEmbeddedContentListFactoryImpl_Factory implements InterfaceC86007c<SDUITripsEmbeddedContentListFactoryImpl> {
    private final InterfaceC83974a<SDUITripsEmbeddedContentItemFactory> embeddedContentItemFactoryProvider;

    public SDUITripsEmbeddedContentListFactoryImpl_Factory(InterfaceC83974a<SDUITripsEmbeddedContentItemFactory> interfaceC83974a) {
        this.embeddedContentItemFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsEmbeddedContentListFactoryImpl_Factory create(InterfaceC83974a<SDUITripsEmbeddedContentItemFactory> interfaceC83974a) {
        return new SDUITripsEmbeddedContentListFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsEmbeddedContentListFactoryImpl newInstance(SDUITripsEmbeddedContentItemFactory sDUITripsEmbeddedContentItemFactory) {
        return new SDUITripsEmbeddedContentListFactoryImpl(sDUITripsEmbeddedContentItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsEmbeddedContentListFactoryImpl get() {
        return newInstance(this.embeddedContentItemFactoryProvider.get());
    }
}
