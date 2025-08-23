package com.expedia.flights.searchresults.template;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightSearchResultsTemplateProvider_Factory implements InterfaceC86007c<FlightSearchResultsTemplateProvider> {

    public static final class InstanceHolder {
        private static final FlightSearchResultsTemplateProvider_Factory INSTANCE = new FlightSearchResultsTemplateProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightSearchResultsTemplateProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightSearchResultsTemplateProvider newInstance() {
        return new FlightSearchResultsTemplateProvider();
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchResultsTemplateProvider get() {
        return newInstance();
    }
}
