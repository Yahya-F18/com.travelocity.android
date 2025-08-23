package com.expedia.bookings.dagger;

import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideFeatureConfigurationFactory implements InterfaceC86007c<BaseFeatureConfiguration> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideFeatureConfigurationFactory INSTANCE = new AppModule_ProvideFeatureConfigurationFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideFeatureConfigurationFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BaseFeatureConfiguration provideFeatureConfiguration() {
        return (BaseFeatureConfiguration) C86010f.m270122e(AppModule.INSTANCE.provideFeatureConfiguration());
    }

    @Override // xt3.InterfaceC83974a
    public BaseFeatureConfiguration get() {
        return provideFeatureConfiguration();
    }
}
