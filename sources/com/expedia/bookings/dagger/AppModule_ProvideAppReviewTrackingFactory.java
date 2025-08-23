package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.tracking.AppReviewTracking;
import com.expedia.bookings.tracking.AppReviewTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAppReviewTrackingFactory implements InterfaceC86007c<AppReviewTracking> {
    private final InterfaceC83974a<AppReviewTrackingImpl> appReviewTrackingProvider;

    public AppModule_ProvideAppReviewTrackingFactory(InterfaceC83974a<AppReviewTrackingImpl> interfaceC83974a) {
        this.appReviewTrackingProvider = interfaceC83974a;
    }

    public static AppModule_ProvideAppReviewTrackingFactory create(InterfaceC83974a<AppReviewTrackingImpl> interfaceC83974a) {
        return new AppModule_ProvideAppReviewTrackingFactory(interfaceC83974a);
    }

    public static AppReviewTracking provideAppReviewTracking(AppReviewTrackingImpl appReviewTrackingImpl) {
        return (AppReviewTracking) C86010f.m270122e(AppModule.INSTANCE.provideAppReviewTracking(appReviewTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AppReviewTracking get() {
        return provideAppReviewTracking(this.appReviewTrackingProvider.get());
    }
}
