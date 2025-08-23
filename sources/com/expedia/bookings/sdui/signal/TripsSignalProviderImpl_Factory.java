package com.expedia.bookings.sdui.signal;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsSignalProviderImpl_Factory implements InterfaceC86007c<TripsSignalProviderImpl> {
    private final InterfaceC83974a<TripsSignalsRegistry> signalsRegistryProvider;

    public TripsSignalProviderImpl_Factory(InterfaceC83974a<TripsSignalsRegistry> interfaceC83974a) {
        this.signalsRegistryProvider = interfaceC83974a;
    }

    public static TripsSignalProviderImpl_Factory create(InterfaceC83974a<TripsSignalsRegistry> interfaceC83974a) {
        return new TripsSignalProviderImpl_Factory(interfaceC83974a);
    }

    public static TripsSignalProviderImpl newInstance(TripsSignalsRegistry tripsSignalsRegistry) {
        return new TripsSignalProviderImpl(tripsSignalsRegistry);
    }

    @Override // xt3.InterfaceC83974a
    public TripsSignalProviderImpl get() {
        return newInstance(this.signalsRegistryProvider.get());
    }
}
