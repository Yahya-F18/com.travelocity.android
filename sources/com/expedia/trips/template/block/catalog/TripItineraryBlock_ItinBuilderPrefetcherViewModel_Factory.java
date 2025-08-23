package com.expedia.trips.template.block.catalog;

import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSource;
import com.expedia.trips.template.block.catalog.TripItineraryBlock;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripItineraryBlock_ItinBuilderPrefetcherViewModel_Factory implements InterfaceC86007c<TripItineraryBlock.ItinBuilderPrefetcherViewModel> {
    private final InterfaceC83974a<TripItinBuilderUserPreferencesDataSource> preferencesProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public TripItineraryBlock_ItinBuilderPrefetcherViewModel_Factory(InterfaceC83974a<TripItinBuilderUserPreferencesDataSource> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        this.preferencesProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
    }

    public static TripItineraryBlock_ItinBuilderPrefetcherViewModel_Factory create(InterfaceC83974a<TripItinBuilderUserPreferencesDataSource> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        return new TripItineraryBlock_ItinBuilderPrefetcherViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripItineraryBlock.ItinBuilderPrefetcherViewModel newInstance(TripItinBuilderUserPreferencesDataSource tripItinBuilderUserPreferencesDataSource, UserState userState) {
        return new TripItineraryBlock.ItinBuilderPrefetcherViewModel(tripItinBuilderUserPreferencesDataSource, userState);
    }

    @Override // xt3.InterfaceC83974a
    public TripItineraryBlock.ItinBuilderPrefetcherViewModel get() {
        return newInstance(this.preferencesProvider.get(), this.userStateProvider.get());
    }
}
