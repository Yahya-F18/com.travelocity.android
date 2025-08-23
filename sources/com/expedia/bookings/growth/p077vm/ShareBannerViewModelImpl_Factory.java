package com.expedia.bookings.growth.p077vm;

import com.expedia.analytics.tracking.GrowthTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ShareBannerViewModelImpl_Factory implements InterfaceC86007c<ShareBannerViewModelImpl> {
    private final InterfaceC83974a<GrowthTracking> growthTrackingProvider;

    public ShareBannerViewModelImpl_Factory(InterfaceC83974a<GrowthTracking> interfaceC83974a) {
        this.growthTrackingProvider = interfaceC83974a;
    }

    public static ShareBannerViewModelImpl_Factory create(InterfaceC83974a<GrowthTracking> interfaceC83974a) {
        return new ShareBannerViewModelImpl_Factory(interfaceC83974a);
    }

    public static ShareBannerViewModelImpl newInstance(GrowthTracking growthTracking) {
        return new ShareBannerViewModelImpl(growthTracking);
    }

    @Override // xt3.InterfaceC83974a
    public ShareBannerViewModelImpl get() {
        return newInstance(this.growthTrackingProvider.get());
    }
}
