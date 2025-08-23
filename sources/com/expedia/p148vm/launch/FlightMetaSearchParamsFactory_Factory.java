package com.expedia.p148vm.launch;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightMetaSearchParamsFactory_Factory implements InterfaceC86007c<FlightMetaSearchParamsFactory> {

    public static final class InstanceHolder {
        private static final FlightMetaSearchParamsFactory_Factory INSTANCE = new FlightMetaSearchParamsFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightMetaSearchParamsFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightMetaSearchParamsFactory newInstance() {
        return new FlightMetaSearchParamsFactory();
    }

    @Override // xt3.InterfaceC83974a
    public FlightMetaSearchParamsFactory get() {
        return newInstance();
    }
}
