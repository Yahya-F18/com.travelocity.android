package com.expedia.bookings.sdui.map;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsMapRouterImpl_Factory implements InterfaceC86007c<TripsMapRouterImpl> {
    private final InterfaceC83974a<ImplicitIntentFactory> intentFactoryProvider;

    public TripsMapRouterImpl_Factory(InterfaceC83974a<ImplicitIntentFactory> interfaceC83974a) {
        this.intentFactoryProvider = interfaceC83974a;
    }

    public static TripsMapRouterImpl_Factory create(InterfaceC83974a<ImplicitIntentFactory> interfaceC83974a) {
        return new TripsMapRouterImpl_Factory(interfaceC83974a);
    }

    public static TripsMapRouterImpl newInstance(ImplicitIntentFactory implicitIntentFactory) {
        return new TripsMapRouterImpl(implicitIntentFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsMapRouterImpl get() {
        return newInstance(this.intentFactoryProvider.get());
    }
}
