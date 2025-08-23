package com.expedia.bookings.dagger;

import com.expedia.account.user.ProductFlavourUserConfig;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideProductFlavourUserConfigFactory implements InterfaceC86007c<ProductFlavourUserConfig> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideProductFlavourUserConfigFactory INSTANCE = new AppModule_ProvideProductFlavourUserConfigFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideProductFlavourUserConfigFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProductFlavourUserConfig provideProductFlavourUserConfig() {
        return (ProductFlavourUserConfig) C86010f.m270122e(AppModule.INSTANCE.provideProductFlavourUserConfig());
    }

    @Override // xt3.InterfaceC83974a
    public ProductFlavourUserConfig get() {
        return provideProductFlavourUserConfig();
    }
}
