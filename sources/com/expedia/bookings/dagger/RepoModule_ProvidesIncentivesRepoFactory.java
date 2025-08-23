package com.expedia.bookings.dagger;

import com.expedia.bookings.services.incentives.CollectionCarouselQueryParams;
import com.expedia.bookings.services.incentives.IncentiveRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import p046bu.CollectionCarouselQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesIncentivesRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<CollectionCarouselQueryParams, CollectionCarouselQuery.Data>> {
    private final InterfaceC83974a<IncentiveRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesIncentivesRepoFactory(InterfaceC83974a<IncentiveRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesIncentivesRepoFactory create(InterfaceC83974a<IncentiveRemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesIncentivesRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<CollectionCarouselQueryParams, CollectionCarouselQuery.Data> providesIncentivesRepo(IncentiveRemoteDataSource incentiveRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesIncentivesRepo(incentiveRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<CollectionCarouselQueryParams, CollectionCarouselQuery.Data> get() {
        return providesIncentivesRepo(this.remoteDataSourceProvider.get());
    }
}
