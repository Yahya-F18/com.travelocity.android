package com.expedia.bookings.dagger;

import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.services.reviewcollection.TripReviewCollectionParams;
import com.expedia.bookings.services.reviewcollection.TripReviewCollectionRemoteDataSource;
import d00.TripsReviewCollectionQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideTripReviewCollectionRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<TripReviewCollectionParams, TripsReviewCollectionQuery.TripsReviewCollection>> {
    private final InterfaceC83974a<TripReviewCollectionRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvideTripReviewCollectionRepoFactory(InterfaceC83974a<TripReviewCollectionRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvideTripReviewCollectionRepoFactory create(InterfaceC83974a<TripReviewCollectionRemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvideTripReviewCollectionRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<TripReviewCollectionParams, TripsReviewCollectionQuery.TripsReviewCollection> provideTripReviewCollectionRepo(TripReviewCollectionRemoteDataSource tripReviewCollectionRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.provideTripReviewCollectionRepo(tripReviewCollectionRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<TripReviewCollectionParams, TripsReviewCollectionQuery.TripsReviewCollection> get() {
        return provideTripReviewCollectionRepo(this.remoteDataSourceProvider.get());
    }
}
