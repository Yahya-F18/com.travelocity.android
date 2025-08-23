package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIUriFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsEmbeddedContentItemFactoryImpl_Factory implements InterfaceC86007c<SDUITripsEmbeddedContentItemFactoryImpl> {
    private final InterfaceC83974a<SDUIUriFactory> uriFactoryProvider;

    public SDUITripsEmbeddedContentItemFactoryImpl_Factory(InterfaceC83974a<SDUIUriFactory> interfaceC83974a) {
        this.uriFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsEmbeddedContentItemFactoryImpl_Factory create(InterfaceC83974a<SDUIUriFactory> interfaceC83974a) {
        return new SDUITripsEmbeddedContentItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsEmbeddedContentItemFactoryImpl newInstance(SDUIUriFactory sDUIUriFactory) {
        return new SDUITripsEmbeddedContentItemFactoryImpl(sDUIUriFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsEmbeddedContentItemFactoryImpl get() {
        return newInstance(this.uriFactoryProvider.get());
    }
}
