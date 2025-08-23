package com.expedia.bookings.dagger;

import com.expedia.bookings.services.destination.TripCostEstimatorQueryParams;
import com.expedia.bookings.services.destination.TripCostEstimatorRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import p709wm.DestinationTripCostEstimatorQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesTripCostEstimatorRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<TripCostEstimatorQueryParams, DestinationTripCostEstimatorQuery.Data>> {
    private final InterfaceC83974a<TripCostEstimatorRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesTripCostEstimatorRepoFactory(InterfaceC83974a<TripCostEstimatorRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesTripCostEstimatorRepoFactory create(InterfaceC83974a<TripCostEstimatorRemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesTripCostEstimatorRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<TripCostEstimatorQueryParams, DestinationTripCostEstimatorQuery.Data> providesTripCostEstimatorRepo(TripCostEstimatorRemoteDataSource tripCostEstimatorRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesTripCostEstimatorRepo(tripCostEstimatorRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<TripCostEstimatorQueryParams, DestinationTripCostEstimatorQuery.Data> get() {
        return providesTripCostEstimatorRepo(this.remoteDataSourceProvider.get());
    }
}
