package com.expedia.bookings.dagger;

import com.expedia.bookings.services.categoricalrecommendations.CategoricalRecommendationsQueryParams;
import com.expedia.bookings.services.categoricalrecommendations.CategoricalRecommendationsRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import fo.CategoricalRecommendationsModuleQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesCategoricalRecommendationsRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<CategoricalRecommendationsQueryParams, CategoricalRecommendationsModuleQuery.Data>> {
    private final InterfaceC83974a<CategoricalRecommendationsRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesCategoricalRecommendationsRepoFactory(InterfaceC83974a<CategoricalRecommendationsRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesCategoricalRecommendationsRepoFactory create(InterfaceC83974a<CategoricalRecommendationsRemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesCategoricalRecommendationsRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<CategoricalRecommendationsQueryParams, CategoricalRecommendationsModuleQuery.Data> providesCategoricalRecommendationsRepo(CategoricalRecommendationsRemoteDataSource categoricalRecommendationsRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesCategoricalRecommendationsRepo(categoricalRecommendationsRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<CategoricalRecommendationsQueryParams, CategoricalRecommendationsModuleQuery.Data> get() {
        return providesCategoricalRecommendationsRepo(this.remoteDataSourceProvider.get());
    }
}
