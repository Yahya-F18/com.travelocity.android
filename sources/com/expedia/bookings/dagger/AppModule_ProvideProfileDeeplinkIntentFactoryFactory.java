package com.expedia.bookings.dagger;

import com.expedia.profile.navigation.ProfileDeeplinkIntentFactory;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideProfileDeeplinkIntentFactoryFactory implements InterfaceC86007c<ProfileDeeplinkIntentFactory> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideProfileDeeplinkIntentFactoryFactory INSTANCE = new AppModule_ProvideProfileDeeplinkIntentFactoryFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideProfileDeeplinkIntentFactoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProfileDeeplinkIntentFactory provideProfileDeeplinkIntentFactory() {
        return (ProfileDeeplinkIntentFactory) C86010f.m270122e(AppModule.INSTANCE.provideProfileDeeplinkIntentFactory());
    }

    @Override // xt3.InterfaceC83974a
    public ProfileDeeplinkIntentFactory get() {
        return provideProfileDeeplinkIntentFactory();
    }
}
