package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideProductFlavourFeatureConfigInterfaceFactory implements InterfaceC86007c<ProductFlavourFeatureConfig> {
    private final InterfaceC83974a<BaseFeatureConfiguration> baseFeatureConfigurationProvider;

    public AppModule_ProvideProductFlavourFeatureConfigInterfaceFactory(InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a) {
        this.baseFeatureConfigurationProvider = interfaceC83974a;
    }

    public static AppModule_ProvideProductFlavourFeatureConfigInterfaceFactory create(InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a) {
        return new AppModule_ProvideProductFlavourFeatureConfigInterfaceFactory(interfaceC83974a);
    }

    public static ProductFlavourFeatureConfig provideProductFlavourFeatureConfigInterface(BaseFeatureConfiguration baseFeatureConfiguration) {
        return (ProductFlavourFeatureConfig) C86010f.m270122e(AppModule.INSTANCE.provideProductFlavourFeatureConfigInterface(baseFeatureConfiguration));
    }

    @Override // xt3.InterfaceC83974a
    public ProductFlavourFeatureConfig get() {
        return provideProductFlavourFeatureConfigInterface(this.baseFeatureConfigurationProvider.get());
    }
}
