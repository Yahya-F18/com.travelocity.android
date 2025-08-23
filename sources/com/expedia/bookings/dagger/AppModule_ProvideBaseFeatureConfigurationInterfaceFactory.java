package com.expedia.bookings.dagger;

import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideBaseFeatureConfigurationInterfaceFactory implements InterfaceC86007c<BaseFeatureConfigurationInterface> {
    private final InterfaceC83974a<BaseFeatureConfiguration> baseFeatureConfigurationProvider;

    public AppModule_ProvideBaseFeatureConfigurationInterfaceFactory(InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a) {
        this.baseFeatureConfigurationProvider = interfaceC83974a;
    }

    public static AppModule_ProvideBaseFeatureConfigurationInterfaceFactory create(InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a) {
        return new AppModule_ProvideBaseFeatureConfigurationInterfaceFactory(interfaceC83974a);
    }

    public static BaseFeatureConfigurationInterface provideBaseFeatureConfigurationInterface(BaseFeatureConfiguration baseFeatureConfiguration) {
        return (BaseFeatureConfigurationInterface) C86010f.m270122e(AppModule.INSTANCE.provideBaseFeatureConfigurationInterface(baseFeatureConfiguration));
    }

    @Override // xt3.InterfaceC83974a
    public BaseFeatureConfigurationInterface get() {
        return provideBaseFeatureConfigurationInterface(this.baseFeatureConfigurationProvider.get());
    }
}
