package com.expedia.bookings.dagger;

import com.expedia.bookings.services.destination.DestinationTravelGuideQueryParams;
import com.expedia.bookings.services.destination.DestinationTravelGuideRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import p709wm.DestinationTravelGuideRecommendationQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesDestinationTravelGuideRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<DestinationTravelGuideQueryParams, DestinationTravelGuideRecommendationQuery.Data>> {
    private final InterfaceC83974a<DestinationTravelGuideRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesDestinationTravelGuideRepoFactory(InterfaceC83974a<DestinationTravelGuideRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesDestinationTravelGuideRepoFactory create(InterfaceC83974a<DestinationTravelGuideRemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesDestinationTravelGuideRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<DestinationTravelGuideQueryParams, DestinationTravelGuideRecommendationQuery.Data> providesDestinationTravelGuideRepo(DestinationTravelGuideRemoteDataSource destinationTravelGuideRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesDestinationTravelGuideRepo(destinationTravelGuideRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<DestinationTravelGuideQueryParams, DestinationTravelGuideRecommendationQuery.Data> get() {
        return providesDestinationTravelGuideRepo(this.remoteDataSourceProvider.get());
    }
}
