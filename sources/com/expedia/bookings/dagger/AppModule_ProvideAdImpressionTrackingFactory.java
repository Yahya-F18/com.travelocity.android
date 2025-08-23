package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.AdImpressionTracking;
import com.expedia.bookings.tracking.AdImpressionTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAdImpressionTrackingFactory implements InterfaceC86007c<AdImpressionTracking> {
    private final InterfaceC83974a<AdImpressionTrackingImpl> adImpressionTrackingProvider;

    public AppModule_ProvideAdImpressionTrackingFactory(InterfaceC83974a<AdImpressionTrackingImpl> interfaceC83974a) {
        this.adImpressionTrackingProvider = interfaceC83974a;
    }

    public static AppModule_ProvideAdImpressionTrackingFactory create(InterfaceC83974a<AdImpressionTrackingImpl> interfaceC83974a) {
        return new AppModule_ProvideAdImpressionTrackingFactory(interfaceC83974a);
    }

    public static AdImpressionTracking provideAdImpressionTracking(AdImpressionTrackingImpl adImpressionTrackingImpl) {
        return (AdImpressionTracking) C86010f.m270122e(AppModule.INSTANCE.provideAdImpressionTracking(adImpressionTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AdImpressionTracking get() {
        return provideAdImpressionTracking(this.adImpressionTrackingProvider.get());
    }
}
