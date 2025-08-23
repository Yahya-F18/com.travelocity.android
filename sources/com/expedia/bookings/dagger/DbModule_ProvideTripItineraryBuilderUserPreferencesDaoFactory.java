package com.expedia.bookings.dagger;

import com.expedia.bookings.data.AppDatabase;
import com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DbModule_ProvideTripItineraryBuilderUserPreferencesDaoFactory implements InterfaceC86007c<TripItineraryBuilderUserPreferencesDao> {
    private final InterfaceC83974a<AppDatabase> dbProvider;

    public DbModule_ProvideTripItineraryBuilderUserPreferencesDaoFactory(InterfaceC83974a<AppDatabase> interfaceC83974a) {
        this.dbProvider = interfaceC83974a;
    }

    public static DbModule_ProvideTripItineraryBuilderUserPreferencesDaoFactory create(InterfaceC83974a<AppDatabase> interfaceC83974a) {
        return new DbModule_ProvideTripItineraryBuilderUserPreferencesDaoFactory(interfaceC83974a);
    }

    public static TripItineraryBuilderUserPreferencesDao provideTripItineraryBuilderUserPreferencesDao(AppDatabase appDatabase) {
        return (TripItineraryBuilderUserPreferencesDao) C86010f.m270122e(DbModule.INSTANCE.provideTripItineraryBuilderUserPreferencesDao(appDatabase));
    }

    @Override // xt3.InterfaceC83974a
    public TripItineraryBuilderUserPreferencesDao get() {
        return provideTripItineraryBuilderUserPreferencesDao(this.dbProvider.get());
    }
}
