package com.expedia.bookings.dagger;

import com.expedia.bookings.services.collections.FlightsCollectionsQueryParams;
import com.expedia.bookings.services.collections.FlightsCollectionsRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import p046bu.DiscoveryFlightCollectionQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesFlightsCollectionsRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<FlightsCollectionsQueryParams, DiscoveryFlightCollectionQuery.Data>> {
    private final InterfaceC83974a<FlightsCollectionsRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesFlightsCollectionsRepoFactory(InterfaceC83974a<FlightsCollectionsRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesFlightsCollectionsRepoFactory create(InterfaceC83974a<FlightsCollectionsRemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesFlightsCollectionsRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<FlightsCollectionsQueryParams, DiscoveryFlightCollectionQuery.Data> providesFlightsCollectionsRepo(FlightsCollectionsRemoteDataSource flightsCollectionsRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesFlightsCollectionsRepo(flightsCollectionsRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<FlightsCollectionsQueryParams, DiscoveryFlightCollectionQuery.Data> get() {
        return providesFlightsCollectionsRepo(this.remoteDataSourceProvider.get());
    }
}
