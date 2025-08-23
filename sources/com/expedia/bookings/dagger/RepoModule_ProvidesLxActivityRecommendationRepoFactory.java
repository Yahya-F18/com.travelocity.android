package com.expedia.bookings.dagger;

import com.expedia.bookings.services.lxactivityrecommendations.LxActivityRecommendationsQueryParams;
import com.expedia.bookings.services.lxactivityrecommendations.LxActivityRecommendationsRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import fo.DiscoveryRecommendationsModuleQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesLxActivityRecommendationRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<LxActivityRecommendationsQueryParams, DiscoveryRecommendationsModuleQuery.Data>> {
    private final InterfaceC83974a<LxActivityRecommendationsRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesLxActivityRecommendationRepoFactory(InterfaceC83974a<LxActivityRecommendationsRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesLxActivityRecommendationRepoFactory create(InterfaceC83974a<LxActivityRecommendationsRemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesLxActivityRecommendationRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<LxActivityRecommendationsQueryParams, DiscoveryRecommendationsModuleQuery.Data> providesLxActivityRecommendationRepo(LxActivityRecommendationsRemoteDataSource lxActivityRecommendationsRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesLxActivityRecommendationRepo(lxActivityRecommendationsRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<LxActivityRecommendationsQueryParams, DiscoveryRecommendationsModuleQuery.Data> get() {
        return providesLxActivityRecommendationRepo(this.remoteDataSourceProvider.get());
    }
}
