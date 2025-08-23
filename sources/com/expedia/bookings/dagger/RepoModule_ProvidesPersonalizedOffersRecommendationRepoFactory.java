package com.expedia.bookings.dagger;

import com.expedia.bookings.services.personalizedoffers.PersonalizedOffersRecommendationRecommendationsQueryParams;
import com.expedia.bookings.services.personalizedoffers.PersonalizedOffersRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import p326iw.OffersRecommendationsModuleQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesPersonalizedOffersRecommendationRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<PersonalizedOffersRecommendationRecommendationsQueryParams, OffersRecommendationsModuleQuery.Data>> {
    private final InterfaceC83974a<PersonalizedOffersRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesPersonalizedOffersRecommendationRepoFactory(InterfaceC83974a<PersonalizedOffersRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesPersonalizedOffersRecommendationRepoFactory create(InterfaceC83974a<PersonalizedOffersRemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesPersonalizedOffersRecommendationRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<PersonalizedOffersRecommendationRecommendationsQueryParams, OffersRecommendationsModuleQuery.Data> providesPersonalizedOffersRecommendationRepo(PersonalizedOffersRemoteDataSource personalizedOffersRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesPersonalizedOffersRecommendationRepo(personalizedOffersRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<PersonalizedOffersRecommendationRecommendationsQueryParams, OffersRecommendationsModuleQuery.Data> get() {
        return providesPersonalizedOffersRecommendationRepo(this.remoteDataSourceProvider.get());
    }
}
