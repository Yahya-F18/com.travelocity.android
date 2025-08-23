package com.expedia.bookings.dagger;

import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.services.trips.SavedUpcomingTripRemoteDataSource;
import kotlin.Unit;
import o30.SavedUpcomingTripCarouselQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideSavedUpcomingRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<Unit, SavedUpcomingTripCarouselQuery.TripsCollection>> {
    private final InterfaceC83974a<SavedUpcomingTripRemoteDataSource> remoteDaraSourceProvider;

    public RepoModule_ProvideSavedUpcomingRepoFactory(InterfaceC83974a<SavedUpcomingTripRemoteDataSource> interfaceC83974a) {
        this.remoteDaraSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvideSavedUpcomingRepoFactory create(InterfaceC83974a<SavedUpcomingTripRemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvideSavedUpcomingRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<Unit, SavedUpcomingTripCarouselQuery.TripsCollection> provideSavedUpcomingRepo(SavedUpcomingTripRemoteDataSource savedUpcomingTripRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.provideSavedUpcomingRepo(savedUpcomingTripRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<Unit, SavedUpcomingTripCarouselQuery.TripsCollection> get() {
        return provideSavedUpcomingRepo(this.remoteDaraSourceProvider.get());
    }
}
