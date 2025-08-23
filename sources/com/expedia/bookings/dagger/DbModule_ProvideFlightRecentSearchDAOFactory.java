package com.expedia.bookings.dagger;

import com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO;
import com.expedia.bookings.data.AppDatabase;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DbModule_ProvideFlightRecentSearchDAOFactory implements InterfaceC86007c<FlightsRecentSearchDAO> {
    private final InterfaceC83974a<AppDatabase> appDBProvider;

    public DbModule_ProvideFlightRecentSearchDAOFactory(InterfaceC83974a<AppDatabase> interfaceC83974a) {
        this.appDBProvider = interfaceC83974a;
    }

    public static DbModule_ProvideFlightRecentSearchDAOFactory create(InterfaceC83974a<AppDatabase> interfaceC83974a) {
        return new DbModule_ProvideFlightRecentSearchDAOFactory(interfaceC83974a);
    }

    public static FlightsRecentSearchDAO provideFlightRecentSearchDAO(AppDatabase appDatabase) {
        return (FlightsRecentSearchDAO) C86010f.m270122e(DbModule.INSTANCE.provideFlightRecentSearchDAO(appDatabase));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsRecentSearchDAO get() {
        return provideFlightRecentSearchDAO(this.appDBProvider.get());
    }
}
