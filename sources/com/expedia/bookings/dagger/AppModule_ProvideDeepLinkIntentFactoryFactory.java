package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideDeepLinkIntentFactoryFactory implements InterfaceC86007c<DeepLinkIntentFactory> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideDeepLinkIntentFactoryFactory INSTANCE = new AppModule_ProvideDeepLinkIntentFactoryFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideDeepLinkIntentFactoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DeepLinkIntentFactory provideDeepLinkIntentFactory() {
        return (DeepLinkIntentFactory) C86010f.m270122e(AppModule.INSTANCE.provideDeepLinkIntentFactory());
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkIntentFactory get() {
        return provideDeepLinkIntentFactory();
    }
}
