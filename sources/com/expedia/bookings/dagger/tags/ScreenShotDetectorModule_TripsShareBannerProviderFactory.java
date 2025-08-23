package com.expedia.bookings.dagger.tags;

import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.growth.providers.TripsShareBannerProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenShotDetectorModule_TripsShareBannerProviderFactory implements InterfaceC86007c<ShareBannerProvider> {
    private final InterfaceC83974a<TripsShareBannerProvider> implProvider;
    private final ScreenShotDetectorModule module;

    public ScreenShotDetectorModule_TripsShareBannerProviderFactory(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<TripsShareBannerProvider> interfaceC83974a) {
        this.module = screenShotDetectorModule;
        this.implProvider = interfaceC83974a;
    }

    public static ScreenShotDetectorModule_TripsShareBannerProviderFactory create(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<TripsShareBannerProvider> interfaceC83974a) {
        return new ScreenShotDetectorModule_TripsShareBannerProviderFactory(screenShotDetectorModule, interfaceC83974a);
    }

    public static ShareBannerProvider tripsShareBannerProvider(ScreenShotDetectorModule screenShotDetectorModule, TripsShareBannerProvider tripsShareBannerProvider) {
        return (ShareBannerProvider) C86010f.m270122e(screenShotDetectorModule.tripsShareBannerProvider(tripsShareBannerProvider));
    }

    @Override // xt3.InterfaceC83974a
    public ShareBannerProvider get() {
        return tripsShareBannerProvider(this.module, this.implProvider.get());
    }
}
