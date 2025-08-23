package com.expedia.shopping.flights.mapper;

import com.expedia.legacy.data.FlightResultsMapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightMapper_Factory implements InterfaceC86007c<FlightMapper> {
    private final InterfaceC83974a<FlightResultsMapper> flightResultsMapperProvider;

    public FlightMapper_Factory(InterfaceC83974a<FlightResultsMapper> interfaceC83974a) {
        this.flightResultsMapperProvider = interfaceC83974a;
    }

    public static FlightMapper_Factory create(InterfaceC83974a<FlightResultsMapper> interfaceC83974a) {
        return new FlightMapper_Factory(interfaceC83974a);
    }

    public static FlightMapper newInstance(FlightResultsMapper flightResultsMapper) {
        return new FlightMapper(flightResultsMapper);
    }

    @Override // xt3.InterfaceC83974a
    public FlightMapper get() {
        return newInstance(this.flightResultsMapperProvider.get());
    }
}
