package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.tracking.InAppReviewTracking;
import com.expedia.bookings.tracking.InAppReviewTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesInAppReviewTrackingFactory implements InterfaceC86007c<InAppReviewTracking> {
    private final InterfaceC83974a<InAppReviewTrackingImpl> inAppReviewTrackingProvider;

    public AppModule_ProvidesInAppReviewTrackingFactory(InterfaceC83974a<InAppReviewTrackingImpl> interfaceC83974a) {
        this.inAppReviewTrackingProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesInAppReviewTrackingFactory create(InterfaceC83974a<InAppReviewTrackingImpl> interfaceC83974a) {
        return new AppModule_ProvidesInAppReviewTrackingFactory(interfaceC83974a);
    }

    public static InAppReviewTracking providesInAppReviewTracking(InAppReviewTrackingImpl inAppReviewTrackingImpl) {
        return (InAppReviewTracking) C86010f.m270122e(AppModule.INSTANCE.providesInAppReviewTracking(inAppReviewTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InAppReviewTracking get() {
        return providesInAppReviewTracking(this.inAppReviewTrackingProvider.get());
    }
}
