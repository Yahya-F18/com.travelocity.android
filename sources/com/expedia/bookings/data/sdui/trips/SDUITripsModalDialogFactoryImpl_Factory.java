package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsModalDialogFactoryImpl_Factory implements InterfaceC86007c<SDUITripsModalDialogFactoryImpl> {
    private final InterfaceC83974a<SDUITripsDialogButtonFactory> buttonFactoryProvider;
    private final InterfaceC83974a<SDUITripsEmbeddedContentListFactory> tripsEmbeddedContentListFactoryProvider;

    public SDUITripsModalDialogFactoryImpl_Factory(InterfaceC83974a<SDUITripsDialogButtonFactory> interfaceC83974a, InterfaceC83974a<SDUITripsEmbeddedContentListFactory> interfaceC83974a2) {
        this.buttonFactoryProvider = interfaceC83974a;
        this.tripsEmbeddedContentListFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsModalDialogFactoryImpl_Factory create(InterfaceC83974a<SDUITripsDialogButtonFactory> interfaceC83974a, InterfaceC83974a<SDUITripsEmbeddedContentListFactory> interfaceC83974a2) {
        return new SDUITripsModalDialogFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsModalDialogFactoryImpl newInstance(SDUITripsDialogButtonFactory sDUITripsDialogButtonFactory, SDUITripsEmbeddedContentListFactory sDUITripsEmbeddedContentListFactory) {
        return new SDUITripsModalDialogFactoryImpl(sDUITripsDialogButtonFactory, sDUITripsEmbeddedContentListFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsModalDialogFactoryImpl get() {
        return newInstance(this.buttonFactoryProvider.get(), this.tripsEmbeddedContentListFactoryProvider.get());
    }
}
