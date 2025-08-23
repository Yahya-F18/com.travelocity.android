package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.utils.BrandNameProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideBrandNameSourceFactory implements InterfaceC86007c<BrandNameSource> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;

    public AppModule_ProvideBrandNameSourceFactory(InterfaceC83974a<BrandNameProvider> interfaceC83974a) {
        this.brandNameProvider = interfaceC83974a;
    }

    public static AppModule_ProvideBrandNameSourceFactory create(InterfaceC83974a<BrandNameProvider> interfaceC83974a) {
        return new AppModule_ProvideBrandNameSourceFactory(interfaceC83974a);
    }

    public static BrandNameSource provideBrandNameSource(BrandNameProvider brandNameProvider) {
        return (BrandNameSource) C86010f.m270122e(AppModule.INSTANCE.provideBrandNameSource(brandNameProvider));
    }

    @Override // xt3.InterfaceC83974a
    public BrandNameSource get() {
        return provideBrandNameSource(this.brandNameProvider.get());
    }
}
