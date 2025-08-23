package com.expedia.destination.tripcostestimator;

import com.expedia.bookings.services.destination.TripCostEstimatorQueryParams;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import p709wm.DestinationTripCostEstimatorQuery;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripCostEstimatorDataProvider_Factory implements InterfaceC86007c<TripCostEstimatorDataProvider> {
    private final InterfaceC83974a<AbstractC84087k0> ioDispatcherProvider;
    private final InterfaceC83974a<RefreshableEGResultRepo<TripCostEstimatorQueryParams, DestinationTripCostEstimatorQuery.Data>> tripCostEstimatorRepoProvider;

    public TripCostEstimatorDataProvider_Factory(InterfaceC83974a<RefreshableEGResultRepo<TripCostEstimatorQueryParams, DestinationTripCostEstimatorQuery.Data>> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        this.tripCostEstimatorRepoProvider = interfaceC83974a;
        this.ioDispatcherProvider = interfaceC83974a2;
    }

    public static TripCostEstimatorDataProvider_Factory create(InterfaceC83974a<RefreshableEGResultRepo<TripCostEstimatorQueryParams, DestinationTripCostEstimatorQuery.Data>> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        return new TripCostEstimatorDataProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripCostEstimatorDataProvider newInstance(RefreshableEGResultRepo<TripCostEstimatorQueryParams, DestinationTripCostEstimatorQuery.Data> refreshableEGResultRepo, AbstractC84087k0 abstractC84087k0) {
        return new TripCostEstimatorDataProvider(refreshableEGResultRepo, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public TripCostEstimatorDataProvider get() {
        return newInstance(this.tripCostEstimatorRepoProvider.get(), this.ioDispatcherProvider.get());
    }
}
