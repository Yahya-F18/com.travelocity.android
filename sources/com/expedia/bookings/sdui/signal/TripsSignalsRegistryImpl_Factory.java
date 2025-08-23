package com.expedia.bookings.sdui.signal;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsSignalsRegistryImpl_Factory implements InterfaceC86007c<TripsSignalsRegistryImpl> {

    public static final class InstanceHolder {
        private static final TripsSignalsRegistryImpl_Factory INSTANCE = new TripsSignalsRegistryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsSignalsRegistryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsSignalsRegistryImpl newInstance() {
        return new TripsSignalsRegistryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsSignalsRegistryImpl get() {
        return newInstance();
    }
}
