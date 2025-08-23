package com.expedia.shopping.flights.search.performance;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightLaunchKeyComponents_Factory implements InterfaceC86007c<FlightLaunchKeyComponents> {

    public static final class InstanceHolder {
        private static final FlightLaunchKeyComponents_Factory INSTANCE = new FlightLaunchKeyComponents_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightLaunchKeyComponents_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightLaunchKeyComponents newInstance() {
        return new FlightLaunchKeyComponents();
    }

    @Override // xt3.InterfaceC83974a
    public FlightLaunchKeyComponents get() {
        return newInstance();
    }
}
