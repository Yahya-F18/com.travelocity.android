package com.expedia.flights.flightsInfoSite.performance;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteKeyComponents_Factory implements InterfaceC86007c<FlightsInfoSiteKeyComponents> {

    public static final class InstanceHolder {
        private static final FlightsInfoSiteKeyComponents_Factory INSTANCE = new FlightsInfoSiteKeyComponents_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightsInfoSiteKeyComponents_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightsInfoSiteKeyComponents newInstance() {
        return new FlightsInfoSiteKeyComponents();
    }

    @Override // xt3.InterfaceC83974a
    public FlightsInfoSiteKeyComponents get() {
        return newInstance();
    }
}
