package com.expedia.bookings.dagger;

import com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSource;
import com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.AppModule_ProvidesTripItinBuilderUserPreferencesDataSourceFactory */
/* loaded from: classes4.dex */
public final class C10783x831ca7fa implements InterfaceC86007c<TripItinBuilderUserPreferencesDataSource> {
    private final InterfaceC83974a<TripItinBuilderUserPreferencesDataSourceImpl> tripItinBuilderUserPreferencesDataSourceProvider;

    public C10783x831ca7fa(InterfaceC83974a<TripItinBuilderUserPreferencesDataSourceImpl> interfaceC83974a) {
        this.tripItinBuilderUserPreferencesDataSourceProvider = interfaceC83974a;
    }

    public static C10783x831ca7fa create(InterfaceC83974a<TripItinBuilderUserPreferencesDataSourceImpl> interfaceC83974a) {
        return new C10783x831ca7fa(interfaceC83974a);
    }

    public static TripItinBuilderUserPreferencesDataSource providesTripItinBuilderUserPreferencesDataSource(TripItinBuilderUserPreferencesDataSourceImpl tripItinBuilderUserPreferencesDataSourceImpl) {
        return (TripItinBuilderUserPreferencesDataSource) C86010f.m270122e(AppModule.INSTANCE.providesTripItinBuilderUserPreferencesDataSource(tripItinBuilderUserPreferencesDataSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripItinBuilderUserPreferencesDataSource get() {
        return providesTripItinBuilderUserPreferencesDataSource(this.tripItinBuilderUserPreferencesDataSourceProvider.get());
    }
}
