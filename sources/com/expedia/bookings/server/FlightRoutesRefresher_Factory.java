package com.expedia.bookings.server;

import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.services.flights.FlightServicesSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class FlightRoutesRefresher_Factory implements InterfaceC86007c<FlightRoutesRefresher> {
    private final InterfaceC83974a<C10185Db> dbProvider;
    private final InterfaceC83974a<FlightServicesSource> flightServicesProvider;

    public FlightRoutesRefresher_Factory(InterfaceC83974a<FlightServicesSource> interfaceC83974a, InterfaceC83974a<C10185Db> interfaceC83974a2) {
        this.flightServicesProvider = interfaceC83974a;
        this.dbProvider = interfaceC83974a2;
    }

    public static FlightRoutesRefresher_Factory create(InterfaceC83974a<FlightServicesSource> interfaceC83974a, InterfaceC83974a<C10185Db> interfaceC83974a2) {
        return new FlightRoutesRefresher_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightRoutesRefresher newInstance(FlightServicesSource flightServicesSource, C10185Db c10185Db) {
        return new FlightRoutesRefresher(flightServicesSource, c10185Db);
    }

    @Override // xt3.InterfaceC83974a
    public FlightRoutesRefresher get() {
        return newInstance(this.flightServicesProvider.get(), this.dbProvider.get());
    }
}
