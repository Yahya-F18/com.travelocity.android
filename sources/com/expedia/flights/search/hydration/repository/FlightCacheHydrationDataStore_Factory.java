package com.expedia.flights.search.hydration.repository;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightCacheHydrationDataStore_Factory implements InterfaceC86007c<FlightCacheHydrationDataStore> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public FlightCacheHydrationDataStore_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static FlightCacheHydrationDataStore_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new FlightCacheHydrationDataStore_Factory(interfaceC83974a);
    }

    public static FlightCacheHydrationDataStore newInstance(PersistenceProvider persistenceProvider) {
        return new FlightCacheHydrationDataStore(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FlightCacheHydrationDataStore get() {
        return newInstance(this.persistenceProvider.get());
    }
}
