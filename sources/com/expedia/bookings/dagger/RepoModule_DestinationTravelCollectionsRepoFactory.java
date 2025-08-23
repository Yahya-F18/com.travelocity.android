package com.expedia.bookings.dagger;

import com.expedia.bookings.services.destination.DestinationCollectionsRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import md0.qo3;
import p412ln.TravelShopCollectionsQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_DestinationTravelCollectionsRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<qo3, TravelShopCollectionsQuery.Data>> {
    private final InterfaceC83974a<DestinationCollectionsRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_DestinationTravelCollectionsRepoFactory(InterfaceC83974a<DestinationCollectionsRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_DestinationTravelCollectionsRepoFactory create(InterfaceC83974a<DestinationCollectionsRemoteDataSource> interfaceC83974a) {
        return new RepoModule_DestinationTravelCollectionsRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<qo3, TravelShopCollectionsQuery.Data> destinationTravelCollectionsRepo(DestinationCollectionsRemoteDataSource destinationCollectionsRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.destinationTravelCollectionsRepo(destinationCollectionsRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<qo3, TravelShopCollectionsQuery.Data> get() {
        return destinationTravelCollectionsRepo(this.remoteDataSourceProvider.get());
    }
}
