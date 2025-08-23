package com.expedia.flights.shared.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsPageNameProviderImpl_Factory implements InterfaceC86007c<FlightsPageNameProviderImpl> {

    public static final class InstanceHolder {
        private static final FlightsPageNameProviderImpl_Factory INSTANCE = new FlightsPageNameProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightsPageNameProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightsPageNameProviderImpl newInstance() {
        return new FlightsPageNameProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public FlightsPageNameProviderImpl get() {
        return newInstance();
    }
}
