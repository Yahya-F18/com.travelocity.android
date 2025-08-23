package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsFullScreenDialogFactoryImpl_Factory implements InterfaceC86007c<SDUITripsFullScreenDialogFactoryImpl> {
    private final InterfaceC83974a<SDUITripsCloseDialogButtonFactory> tripsCloseDialogButtonFactoryProvider;
    private final InterfaceC83974a<SDUITripsEmbeddedContentCardFactory> tripsEmbeddedContentCardFactoryProvider;

    public SDUITripsFullScreenDialogFactoryImpl_Factory(InterfaceC83974a<SDUITripsEmbeddedContentCardFactory> interfaceC83974a, InterfaceC83974a<SDUITripsCloseDialogButtonFactory> interfaceC83974a2) {
        this.tripsEmbeddedContentCardFactoryProvider = interfaceC83974a;
        this.tripsCloseDialogButtonFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsFullScreenDialogFactoryImpl_Factory create(InterfaceC83974a<SDUITripsEmbeddedContentCardFactory> interfaceC83974a, InterfaceC83974a<SDUITripsCloseDialogButtonFactory> interfaceC83974a2) {
        return new SDUITripsFullScreenDialogFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsFullScreenDialogFactoryImpl newInstance(SDUITripsEmbeddedContentCardFactory sDUITripsEmbeddedContentCardFactory, SDUITripsCloseDialogButtonFactory sDUITripsCloseDialogButtonFactory) {
        return new SDUITripsFullScreenDialogFactoryImpl(sDUITripsEmbeddedContentCardFactory, sDUITripsCloseDialogButtonFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsFullScreenDialogFactoryImpl get() {
        return newInstance(this.tripsEmbeddedContentCardFactoryProvider.get(), this.tripsCloseDialogButtonFactoryProvider.get());
    }
}
