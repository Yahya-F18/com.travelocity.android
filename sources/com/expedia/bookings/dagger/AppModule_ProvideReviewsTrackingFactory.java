package com.expedia.bookings.dagger;

import com.expedia.bookings.tracking.ReviewCollectionTracking;
import com.expedia.bookings.tracking.ReviewCollectionTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideReviewsTrackingFactory implements InterfaceC86007c<ReviewCollectionTracking> {
    private final InterfaceC83974a<ReviewCollectionTrackingImpl> reviewCollectionTrackingProvider;

    public AppModule_ProvideReviewsTrackingFactory(InterfaceC83974a<ReviewCollectionTrackingImpl> interfaceC83974a) {
        this.reviewCollectionTrackingProvider = interfaceC83974a;
    }

    public static AppModule_ProvideReviewsTrackingFactory create(InterfaceC83974a<ReviewCollectionTrackingImpl> interfaceC83974a) {
        return new AppModule_ProvideReviewsTrackingFactory(interfaceC83974a);
    }

    public static ReviewCollectionTracking provideReviewsTracking(ReviewCollectionTrackingImpl reviewCollectionTrackingImpl) {
        return (ReviewCollectionTracking) C86010f.m270122e(AppModule.INSTANCE.provideReviewsTracking(reviewCollectionTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ReviewCollectionTracking get() {
        return provideReviewsTracking(this.reviewCollectionTrackingProvider.get());
    }
}
