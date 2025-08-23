package com.expedia.bookings.sdui.triplist;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripBoardAppReviewFeatureChecker_Factory implements InterfaceC86007c<TripBoardAppReviewFeatureChecker> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public TripBoardAppReviewFeatureChecker_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static TripBoardAppReviewFeatureChecker_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new TripBoardAppReviewFeatureChecker_Factory(interfaceC83974a);
    }

    public static TripBoardAppReviewFeatureChecker newInstance(TnLEvaluator tnLEvaluator) {
        return new TripBoardAppReviewFeatureChecker(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public TripBoardAppReviewFeatureChecker get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
