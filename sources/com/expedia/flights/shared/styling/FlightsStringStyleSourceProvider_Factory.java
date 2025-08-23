package com.expedia.flights.shared.styling;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsStringStyleSourceProvider_Factory implements InterfaceC86007c<FlightsStringStyleSourceProvider> {

    public static final class InstanceHolder {
        private static final FlightsStringStyleSourceProvider_Factory INSTANCE = new FlightsStringStyleSourceProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightsStringStyleSourceProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightsStringStyleSourceProvider newInstance() {
        return new FlightsStringStyleSourceProvider();
    }

    @Override // xt3.InterfaceC83974a
    public FlightsStringStyleSourceProvider get() {
        return newInstance();
    }
}
