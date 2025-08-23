package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.tracking.BlockingBannerTracking;
import com.expedia.bookings.tracking.BlockingBannerTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideBlockingBannerTrackingFactory implements InterfaceC86007c<BlockingBannerTracking> {
    private final InterfaceC83974a<BlockingBannerTrackingImpl> blockingBannerTrackingProvider;

    public AppModule_ProvideBlockingBannerTrackingFactory(InterfaceC83974a<BlockingBannerTrackingImpl> interfaceC83974a) {
        this.blockingBannerTrackingProvider = interfaceC83974a;
    }

    public static AppModule_ProvideBlockingBannerTrackingFactory create(InterfaceC83974a<BlockingBannerTrackingImpl> interfaceC83974a) {
        return new AppModule_ProvideBlockingBannerTrackingFactory(interfaceC83974a);
    }

    public static BlockingBannerTracking provideBlockingBannerTracking(BlockingBannerTrackingImpl blockingBannerTrackingImpl) {
        return (BlockingBannerTracking) C86010f.m270122e(AppModule.INSTANCE.provideBlockingBannerTracking(blockingBannerTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public BlockingBannerTracking get() {
        return provideBlockingBannerTracking(this.blockingBannerTrackingProvider.get());
    }
}
