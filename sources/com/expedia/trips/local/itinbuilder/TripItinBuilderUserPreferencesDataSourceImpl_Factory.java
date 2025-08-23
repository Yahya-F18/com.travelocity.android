package com.expedia.trips.local.itinbuilder;

import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripItinBuilderUserPreferencesDataSourceImpl_Factory implements InterfaceC86007c<TripItinBuilderUserPreferencesDataSourceImpl> {
    private final InterfaceC83974a<TripItineraryBuilderUserPreferencesDao> daoProvider;
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;

    public TripItinBuilderUserPreferencesDataSourceImpl_Factory(InterfaceC83974a<TripItineraryBuilderUserPreferencesDao> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        this.daoProvider = interfaceC83974a;
        this.scopeProvider = interfaceC83974a2;
    }

    public static TripItinBuilderUserPreferencesDataSourceImpl_Factory create(InterfaceC83974a<TripItineraryBuilderUserPreferencesDao> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        return new TripItinBuilderUserPreferencesDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripItinBuilderUserPreferencesDataSourceImpl newInstance(TripItineraryBuilderUserPreferencesDao tripItineraryBuilderUserPreferencesDao, InterfaceC84103o0 interfaceC84103o0) {
        return new TripItinBuilderUserPreferencesDataSourceImpl(tripItineraryBuilderUserPreferencesDao, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public TripItinBuilderUserPreferencesDataSourceImpl get() {
        return newInstance(this.daoProvider.get(), this.scopeProvider.get());
    }
}
