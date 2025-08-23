package com.expedia.bookings.androidcommon.searchentry;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ProductSelectorHelper_Factory implements InterfaceC86007c<ProductSelectorHelper> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;

    public ProductSelectorHelper_Factory(InterfaceC83974a<BuildConfigProvider> interfaceC83974a) {
        this.buildConfigProvider = interfaceC83974a;
    }

    public static ProductSelectorHelper_Factory create(InterfaceC83974a<BuildConfigProvider> interfaceC83974a) {
        return new ProductSelectorHelper_Factory(interfaceC83974a);
    }

    public static ProductSelectorHelper newInstance(BuildConfigProvider buildConfigProvider) {
        return new ProductSelectorHelper(buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ProductSelectorHelper get() {
        return newInstance(this.buildConfigProvider.get());
    }
}
