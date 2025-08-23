package com.expedia.flights.search.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightSearchFragmentJourneyHelper_Factory implements InterfaceC86007c<FlightSearchFragmentJourneyHelper> {

    public static final class InstanceHolder {
        private static final FlightSearchFragmentJourneyHelper_Factory INSTANCE = new FlightSearchFragmentJourneyHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightSearchFragmentJourneyHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightSearchFragmentJourneyHelper newInstance() {
        return new FlightSearchFragmentJourneyHelper();
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchFragmentJourneyHelper get() {
        return newInstance();
    }
}
