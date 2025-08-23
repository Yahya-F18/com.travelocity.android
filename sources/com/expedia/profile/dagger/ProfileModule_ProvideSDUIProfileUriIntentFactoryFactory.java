package com.expedia.profile.dagger;

import com.expedia.profile.navigation.SDUIProfileUriIntentFactory;
import com.expedia.profile.navigation.SDUIProfileUriIntentFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideSDUIProfileUriIntentFactoryFactory implements InterfaceC86007c<SDUIProfileUriIntentFactory> {
    private final InterfaceC83974a<SDUIProfileUriIntentFactoryImpl> implProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideSDUIProfileUriIntentFactoryFactory(ProfileModule profileModule, InterfaceC83974a<SDUIProfileUriIntentFactoryImpl> interfaceC83974a) {
        this.module = profileModule;
        this.implProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideSDUIProfileUriIntentFactoryFactory create(ProfileModule profileModule, InterfaceC83974a<SDUIProfileUriIntentFactoryImpl> interfaceC83974a) {
        return new ProfileModule_ProvideSDUIProfileUriIntentFactoryFactory(profileModule, interfaceC83974a);
    }

    public static SDUIProfileUriIntentFactory provideSDUIProfileUriIntentFactory(ProfileModule profileModule, SDUIProfileUriIntentFactoryImpl sDUIProfileUriIntentFactoryImpl) {
        return (SDUIProfileUriIntentFactory) C86010f.m270122e(profileModule.provideSDUIProfileUriIntentFactory(sDUIProfileUriIntentFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SDUIProfileUriIntentFactory get() {
        return provideSDUIProfileUriIntentFactory(this.module, this.implProvider.get());
    }
}
