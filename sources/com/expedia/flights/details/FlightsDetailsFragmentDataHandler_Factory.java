package com.expedia.flights.details;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsDetailsFragmentDataHandler_Factory implements InterfaceC86007c<FlightsDetailsFragmentDataHandler> {

    public static final class InstanceHolder {
        private static final FlightsDetailsFragmentDataHandler_Factory INSTANCE = new FlightsDetailsFragmentDataHandler_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightsDetailsFragmentDataHandler_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightsDetailsFragmentDataHandler newInstance() {
        return new FlightsDetailsFragmentDataHandler();
    }

    @Override // xt3.InterfaceC83974a
    public FlightsDetailsFragmentDataHandler get() {
        return newInstance();
    }
}
