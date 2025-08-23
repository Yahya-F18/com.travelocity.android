package com.expedia.bookings.sdui.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsFullScreenDialogViewFactoryImpl_Factory implements InterfaceC86007c<TripsFullScreenDialogViewFactoryImpl> {
    private final InterfaceC83974a<TripsEmbeddedContentCardFactory> tripsEmbeddedContentCardFactoryProvider;
    private final InterfaceC83974a<TripsViewHeadingFactory> viewHeadingFactoryProvider;

    public TripsFullScreenDialogViewFactoryImpl_Factory(InterfaceC83974a<TripsViewHeadingFactory> interfaceC83974a, InterfaceC83974a<TripsEmbeddedContentCardFactory> interfaceC83974a2) {
        this.viewHeadingFactoryProvider = interfaceC83974a;
        this.tripsEmbeddedContentCardFactoryProvider = interfaceC83974a2;
    }

    public static TripsFullScreenDialogViewFactoryImpl_Factory create(InterfaceC83974a<TripsViewHeadingFactory> interfaceC83974a, InterfaceC83974a<TripsEmbeddedContentCardFactory> interfaceC83974a2) {
        return new TripsFullScreenDialogViewFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsFullScreenDialogViewFactoryImpl newInstance(TripsViewHeadingFactory tripsViewHeadingFactory, TripsEmbeddedContentCardFactory tripsEmbeddedContentCardFactory) {
        return new TripsFullScreenDialogViewFactoryImpl(tripsViewHeadingFactory, tripsEmbeddedContentCardFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsFullScreenDialogViewFactoryImpl get() {
        return newInstance(this.viewHeadingFactoryProvider.get(), this.tripsEmbeddedContentCardFactoryProvider.get());
    }
}
