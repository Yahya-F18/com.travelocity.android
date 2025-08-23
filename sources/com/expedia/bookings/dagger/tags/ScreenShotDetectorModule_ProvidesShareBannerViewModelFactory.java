package com.expedia.bookings.dagger.tags;

import com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel;
import com.expedia.bookings.growth.p077vm.ShareBannerViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenShotDetectorModule_ProvidesShareBannerViewModelFactory implements InterfaceC86007c<ShareBannerViewModel> {
    private final InterfaceC83974a<ShareBannerViewModelImpl> implProvider;
    private final ScreenShotDetectorModule module;

    public ScreenShotDetectorModule_ProvidesShareBannerViewModelFactory(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<ShareBannerViewModelImpl> interfaceC83974a) {
        this.module = screenShotDetectorModule;
        this.implProvider = interfaceC83974a;
    }

    public static ScreenShotDetectorModule_ProvidesShareBannerViewModelFactory create(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<ShareBannerViewModelImpl> interfaceC83974a) {
        return new ScreenShotDetectorModule_ProvidesShareBannerViewModelFactory(screenShotDetectorModule, interfaceC83974a);
    }

    public static ShareBannerViewModel providesShareBannerViewModel(ScreenShotDetectorModule screenShotDetectorModule, ShareBannerViewModelImpl shareBannerViewModelImpl) {
        return (ShareBannerViewModel) C86010f.m270122e(screenShotDetectorModule.providesShareBannerViewModel(shareBannerViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ShareBannerViewModel get() {
        return providesShareBannerViewModel(this.module, this.implProvider.get());
    }
}
