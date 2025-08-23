package com.expedia.performance;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsKeyComponents_Factory implements InterfaceC86007c<TripsKeyComponents> {

    public static final class InstanceHolder {
        private static final TripsKeyComponents_Factory INSTANCE = new TripsKeyComponents_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsKeyComponents_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsKeyComponents newInstance() {
        return new TripsKeyComponents();
    }

    @Override // xt3.InterfaceC83974a
    public TripsKeyComponents get() {
        return newInstance();
    }
}
