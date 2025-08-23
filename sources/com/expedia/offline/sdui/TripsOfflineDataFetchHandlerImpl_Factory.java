package com.expedia.offline.sdui;

import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsOfflineDataFetchHandlerImpl_Factory implements InterfaceC86007c<TripsOfflineDataFetchHandlerImpl> {
    private final InterfaceC83974a<SDUITripsViewRepo> sduiTripsViewRepoProvider;
    private final InterfaceC83974a<TripItinBuilderUserPreferencesDataSource> tripItinDaoProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public TripsOfflineDataFetchHandlerImpl_Factory(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a, InterfaceC83974a<TripItinBuilderUserPreferencesDataSource> interfaceC83974a2, InterfaceC83974a<UserState> interfaceC83974a3) {
        this.sduiTripsViewRepoProvider = interfaceC83974a;
        this.tripItinDaoProvider = interfaceC83974a2;
        this.userStateProvider = interfaceC83974a3;
    }

    public static TripsOfflineDataFetchHandlerImpl_Factory create(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a, InterfaceC83974a<TripItinBuilderUserPreferencesDataSource> interfaceC83974a2, InterfaceC83974a<UserState> interfaceC83974a3) {
        return new TripsOfflineDataFetchHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsOfflineDataFetchHandlerImpl newInstance(SDUITripsViewRepo sDUITripsViewRepo, TripItinBuilderUserPreferencesDataSource tripItinBuilderUserPreferencesDataSource, UserState userState) {
        return new TripsOfflineDataFetchHandlerImpl(sDUITripsViewRepo, tripItinBuilderUserPreferencesDataSource, userState);
    }

    @Override // xt3.InterfaceC83974a
    public TripsOfflineDataFetchHandlerImpl get() {
        return newInstance(this.sduiTripsViewRepoProvider.get(), this.tripItinDaoProvider.get(), this.userStateProvider.get());
    }
}
