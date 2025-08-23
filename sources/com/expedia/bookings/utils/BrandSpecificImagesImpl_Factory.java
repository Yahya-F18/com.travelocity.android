package com.expedia.bookings.utils;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BrandSpecificImagesImpl_Factory implements InterfaceC86007c<BrandSpecificImagesImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;

    public BrandSpecificImagesImpl_Factory(InterfaceC83974a<BuildConfigProvider> interfaceC83974a) {
        this.buildConfigProvider = interfaceC83974a;
    }

    public static BrandSpecificImagesImpl_Factory create(InterfaceC83974a<BuildConfigProvider> interfaceC83974a) {
        return new BrandSpecificImagesImpl_Factory(interfaceC83974a);
    }

    public static BrandSpecificImagesImpl newInstance(BuildConfigProvider buildConfigProvider) {
        return new BrandSpecificImagesImpl(buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public BrandSpecificImagesImpl get() {
        return newInstance(this.buildConfigProvider.get());
    }
}
