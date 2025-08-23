package com.expedia.bookings.launch.performacentti;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HomeKeyComponents_Factory implements InterfaceC86007c<HomeKeyComponents> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;

    public HomeKeyComponents_Factory(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        this.productFlavourFeatureConfigProvider = interfaceC83974a;
    }

    public static HomeKeyComponents_Factory create(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        return new HomeKeyComponents_Factory(interfaceC83974a);
    }

    public static HomeKeyComponents newInstance(ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new HomeKeyComponents(productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public HomeKeyComponents get() {
        return newInstance(this.productFlavourFeatureConfigProvider.get());
    }
}
