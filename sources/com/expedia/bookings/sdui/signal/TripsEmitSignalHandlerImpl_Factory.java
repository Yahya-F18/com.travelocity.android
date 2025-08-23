package com.expedia.bookings.sdui.signal;

import com.expedia.bookings.sdui.TripsFormInputHolder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsEmitSignalHandlerImpl_Factory implements InterfaceC86007c<TripsEmitSignalHandlerImpl> {
    private final InterfaceC83974a<TripsFormInputHolder> formInputHolderProvider;
    private final InterfaceC83974a<TripsSignalProvider> signalProvider;

    public TripsEmitSignalHandlerImpl_Factory(InterfaceC83974a<TripsFormInputHolder> interfaceC83974a, InterfaceC83974a<TripsSignalProvider> interfaceC83974a2) {
        this.formInputHolderProvider = interfaceC83974a;
        this.signalProvider = interfaceC83974a2;
    }

    public static TripsEmitSignalHandlerImpl_Factory create(InterfaceC83974a<TripsFormInputHolder> interfaceC83974a, InterfaceC83974a<TripsSignalProvider> interfaceC83974a2) {
        return new TripsEmitSignalHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsEmitSignalHandlerImpl newInstance(TripsFormInputHolder tripsFormInputHolder, TripsSignalProvider tripsSignalProvider) {
        return new TripsEmitSignalHandlerImpl(tripsFormInputHolder, tripsSignalProvider);
    }

    @Override // xt3.InterfaceC83974a
    public TripsEmitSignalHandlerImpl get() {
        return newInstance(this.formInputHolderProvider.get(), this.signalProvider.get());
    }
}
