package com.expedia.bookings.dagger.tags;

import com.expedia.bookings.androidcommon.socialshare.providers.GrowthMobileProvider;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenShotDetectorModule_ProvidesGrowthMobileProviderFactory implements InterfaceC86007c<GrowthMobileProvider> {
    private final InterfaceC83974a<GrowthMobileProviderImpl> implProvider;
    private final ScreenShotDetectorModule module;

    public ScreenShotDetectorModule_ProvidesGrowthMobileProviderFactory(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<GrowthMobileProviderImpl> interfaceC83974a) {
        this.module = screenShotDetectorModule;
        this.implProvider = interfaceC83974a;
    }

    public static ScreenShotDetectorModule_ProvidesGrowthMobileProviderFactory create(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<GrowthMobileProviderImpl> interfaceC83974a) {
        return new ScreenShotDetectorModule_ProvidesGrowthMobileProviderFactory(screenShotDetectorModule, interfaceC83974a);
    }

    public static GrowthMobileProvider providesGrowthMobileProvider(ScreenShotDetectorModule screenShotDetectorModule, GrowthMobileProviderImpl growthMobileProviderImpl) {
        return (GrowthMobileProvider) C86010f.m270122e(screenShotDetectorModule.providesGrowthMobileProvider(growthMobileProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public GrowthMobileProvider get() {
        return providesGrowthMobileProvider(this.module, this.implProvider.get());
    }
}
