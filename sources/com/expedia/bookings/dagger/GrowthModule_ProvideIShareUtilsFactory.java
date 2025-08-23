package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GrowthModule_ProvideIShareUtilsFactory implements InterfaceC86007c<IShareUtils> {
    private final GrowthModule module;

    public GrowthModule_ProvideIShareUtilsFactory(GrowthModule growthModule) {
        this.module = growthModule;
    }

    public static GrowthModule_ProvideIShareUtilsFactory create(GrowthModule growthModule) {
        return new GrowthModule_ProvideIShareUtilsFactory(growthModule);
    }

    public static IShareUtils provideIShareUtils(GrowthModule growthModule) {
        return (IShareUtils) C86010f.m270122e(growthModule.provideIShareUtils());
    }

    @Override // xt3.InterfaceC83974a
    public IShareUtils get() {
        return provideIShareUtils(this.module);
    }
}
