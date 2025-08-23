package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.services.reviewcollection.TripReviewCollectionParams;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.ReviewCollectionTracking;
import d00.TripsReviewCollectionQuery;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsReviewCarouselFactoryImpl_Factory implements InterfaceC86007c<TripsReviewCarouselFactoryImpl> {
    private final InterfaceC83974a<AbstractC84087k0> ioDispatcherProvider;
    private final InterfaceC83974a<ReviewCollectionTracking> reviewCollectionTrackingProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripsActionHandler> tripsActionHandlerProvider;
    private final InterfaceC83974a<RefreshableEGResultRepo<TripReviewCollectionParams, TripsReviewCollectionQuery.TripsReviewCollection>> tripsReviewCollectionRepoProvider;
    private final InterfaceC83974a<UserState> userStateManagerProvider;

    public TripsReviewCarouselFactoryImpl_Factory(InterfaceC83974a<TripsActionHandler> interfaceC83974a, InterfaceC83974a<RefreshableEGResultRepo<TripReviewCollectionParams, TripsReviewCollectionQuery.TripsReviewCollection>> interfaceC83974a2, InterfaceC83974a<ReviewCollectionTracking> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<UserState> interfaceC83974a6) {
        this.tripsActionHandlerProvider = interfaceC83974a;
        this.tripsReviewCollectionRepoProvider = interfaceC83974a2;
        this.reviewCollectionTrackingProvider = interfaceC83974a3;
        this.ioDispatcherProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
        this.userStateManagerProvider = interfaceC83974a6;
    }

    public static TripsReviewCarouselFactoryImpl_Factory create(InterfaceC83974a<TripsActionHandler> interfaceC83974a, InterfaceC83974a<RefreshableEGResultRepo<TripReviewCollectionParams, TripsReviewCollectionQuery.TripsReviewCollection>> interfaceC83974a2, InterfaceC83974a<ReviewCollectionTracking> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<UserState> interfaceC83974a6) {
        return new TripsReviewCarouselFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static TripsReviewCarouselFactoryImpl newInstance(TripsActionHandler tripsActionHandler, RefreshableEGResultRepo<TripReviewCollectionParams, TripsReviewCollectionQuery.TripsReviewCollection> refreshableEGResultRepo, ReviewCollectionTracking reviewCollectionTracking, AbstractC84087k0 abstractC84087k0, TnLEvaluator tnLEvaluator, UserState userState) {
        return new TripsReviewCarouselFactoryImpl(tripsActionHandler, refreshableEGResultRepo, reviewCollectionTracking, abstractC84087k0, tnLEvaluator, userState);
    }

    @Override // xt3.InterfaceC83974a
    public TripsReviewCarouselFactoryImpl get() {
        return newInstance(this.tripsActionHandlerProvider.get(), this.tripsReviewCollectionRepoProvider.get(), this.reviewCollectionTrackingProvider.get(), this.ioDispatcherProvider.get(), this.tnLEvaluatorProvider.get(), this.userStateManagerProvider.get());
    }
}
