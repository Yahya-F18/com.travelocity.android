package com.expedia.p148vm.launch;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightSearchParamsFactory_Factory implements InterfaceC86007c<FlightSearchParamsFactory> {

    public static final class InstanceHolder {
        private static final FlightSearchParamsFactory_Factory INSTANCE = new FlightSearchParamsFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightSearchParamsFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightSearchParamsFactory newInstance() {
        return new FlightSearchParamsFactory();
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchParamsFactory get() {
        return newInstance();
    }
}
