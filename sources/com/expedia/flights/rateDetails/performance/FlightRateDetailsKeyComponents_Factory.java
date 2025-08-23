package com.expedia.flights.rateDetails.performance;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightRateDetailsKeyComponents_Factory implements InterfaceC86007c<FlightRateDetailsKeyComponents> {

    public static final class InstanceHolder {
        private static final FlightRateDetailsKeyComponents_Factory INSTANCE = new FlightRateDetailsKeyComponents_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightRateDetailsKeyComponents_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightRateDetailsKeyComponents newInstance() {
        return new FlightRateDetailsKeyComponents();
    }

    @Override // xt3.InterfaceC83974a
    public FlightRateDetailsKeyComponents get() {
        return newInstance();
    }
}
