package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.BrandSpecificImages;
import com.expedia.bookings.utils.BrandSpecificImagesImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAppSpecificImagesFactory implements InterfaceC86007c<BrandSpecificImages> {
    private final InterfaceC83974a<BrandSpecificImagesImpl> appSpecificImagesProvider;

    public AppModule_ProvideAppSpecificImagesFactory(InterfaceC83974a<BrandSpecificImagesImpl> interfaceC83974a) {
        this.appSpecificImagesProvider = interfaceC83974a;
    }

    public static AppModule_ProvideAppSpecificImagesFactory create(InterfaceC83974a<BrandSpecificImagesImpl> interfaceC83974a) {
        return new AppModule_ProvideAppSpecificImagesFactory(interfaceC83974a);
    }

    public static BrandSpecificImages provideAppSpecificImages(BrandSpecificImagesImpl brandSpecificImagesImpl) {
        return (BrandSpecificImages) C86010f.m270122e(AppModule.INSTANCE.provideAppSpecificImages(brandSpecificImagesImpl));
    }

    @Override // xt3.InterfaceC83974a
    public BrandSpecificImages get() {
        return provideAppSpecificImages(this.appSpecificImagesProvider.get());
    }
}
