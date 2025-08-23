package com.expedia.bookings.sdui.signal;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsSignalProcessorImpl_Factory implements InterfaceC86007c<TripsSignalProcessorImpl> {

    public static final class InstanceHolder {
        private static final TripsSignalProcessorImpl_Factory INSTANCE = new TripsSignalProcessorImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsSignalProcessorImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsSignalProcessorImpl newInstance() {
        return new TripsSignalProcessorImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsSignalProcessorImpl get() {
        return newInstance();
    }
}
