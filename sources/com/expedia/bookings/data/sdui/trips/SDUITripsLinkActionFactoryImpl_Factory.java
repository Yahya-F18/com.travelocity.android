package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIUriFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsLinkActionFactoryImpl_Factory implements InterfaceC86007c<SDUITripsLinkActionFactoryImpl> {
    private final InterfaceC83974a<SDUIUriFactory> uriFactoryProvider;

    public SDUITripsLinkActionFactoryImpl_Factory(InterfaceC83974a<SDUIUriFactory> interfaceC83974a) {
        this.uriFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsLinkActionFactoryImpl_Factory create(InterfaceC83974a<SDUIUriFactory> interfaceC83974a) {
        return new SDUITripsLinkActionFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsLinkActionFactoryImpl newInstance(SDUIUriFactory sDUIUriFactory) {
        return new SDUITripsLinkActionFactoryImpl(sDUIUriFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsLinkActionFactoryImpl get() {
        return newInstance(this.uriFactoryProvider.get());
    }
}
