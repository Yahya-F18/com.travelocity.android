package com.expedia.packages.hotels.reviews;

import com.expedia.bookings.reviews.tracking.ReviewsTracking;
import com.expedia.hotels.reviews.util.ReviewsTrackingLobProviderUtil;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesReviewsTrackingModule_ProvideReviewsTrackingFactory implements InterfaceC86007c<ReviewsTracking> {
    private final PackagesReviewsTrackingModule module;
    private final InterfaceC83974a<ReviewsTrackingLobProviderUtil> reviewsTrackingLobProviderUtilProvider;

    public PackagesReviewsTrackingModule_ProvideReviewsTrackingFactory(PackagesReviewsTrackingModule packagesReviewsTrackingModule, InterfaceC83974a<ReviewsTrackingLobProviderUtil> interfaceC83974a) {
        this.module = packagesReviewsTrackingModule;
        this.reviewsTrackingLobProviderUtilProvider = interfaceC83974a;
    }

    public static PackagesReviewsTrackingModule_ProvideReviewsTrackingFactory create(PackagesReviewsTrackingModule packagesReviewsTrackingModule, InterfaceC83974a<ReviewsTrackingLobProviderUtil> interfaceC83974a) {
        return new PackagesReviewsTrackingModule_ProvideReviewsTrackingFactory(packagesReviewsTrackingModule, interfaceC83974a);
    }

    public static ReviewsTracking provideReviewsTracking(PackagesReviewsTrackingModule packagesReviewsTrackingModule, ReviewsTrackingLobProviderUtil reviewsTrackingLobProviderUtil) {
        return (ReviewsTracking) C86010f.m270122e(packagesReviewsTrackingModule.provideReviewsTracking(reviewsTrackingLobProviderUtil));
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsTracking get() {
        return provideReviewsTracking(this.module, this.reviewsTrackingLobProviderUtilProvider.get());
    }
}
