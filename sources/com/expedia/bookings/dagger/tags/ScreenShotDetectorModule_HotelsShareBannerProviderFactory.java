package com.expedia.bookings.dagger.tags;

import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.growth.providers.HotelsShareBannerProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenShotDetectorModule_HotelsShareBannerProviderFactory implements InterfaceC86007c<ShareBannerProvider> {
    private final InterfaceC83974a<HotelsShareBannerProvider> implProvider;
    private final ScreenShotDetectorModule module;

    public ScreenShotDetectorModule_HotelsShareBannerProviderFactory(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<HotelsShareBannerProvider> interfaceC83974a) {
        this.module = screenShotDetectorModule;
        this.implProvider = interfaceC83974a;
    }

    public static ScreenShotDetectorModule_HotelsShareBannerProviderFactory create(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<HotelsShareBannerProvider> interfaceC83974a) {
        return new ScreenShotDetectorModule_HotelsShareBannerProviderFactory(screenShotDetectorModule, interfaceC83974a);
    }

    public static ShareBannerProvider hotelsShareBannerProvider(ScreenShotDetectorModule screenShotDetectorModule, HotelsShareBannerProvider hotelsShareBannerProvider) {
        return (ShareBannerProvider) C86010f.m270122e(screenShotDetectorModule.hotelsShareBannerProvider(hotelsShareBannerProvider));
    }

    @Override // xt3.InterfaceC83974a
    public ShareBannerProvider get() {
        return hotelsShareBannerProvider(this.module, this.implProvider.get());
    }
}
