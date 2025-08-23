package com.expedia.profile.dagger;

import com.expedia.profile.action.resolver.ProfileSDUIActionResolver;
import com.expedia.profile.action.resolver.SDUIActionResolver;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideSDUIActionResolverFactory implements InterfaceC86007c<SDUIActionResolver> {
    private final ProfileModule module;
    private final InterfaceC83974a<ProfileSDUIActionResolver> resolverProvider;

    public ProfileModule_ProvideSDUIActionResolverFactory(ProfileModule profileModule, InterfaceC83974a<ProfileSDUIActionResolver> interfaceC83974a) {
        this.module = profileModule;
        this.resolverProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideSDUIActionResolverFactory create(ProfileModule profileModule, InterfaceC83974a<ProfileSDUIActionResolver> interfaceC83974a) {
        return new ProfileModule_ProvideSDUIActionResolverFactory(profileModule, interfaceC83974a);
    }

    public static SDUIActionResolver provideSDUIActionResolver(ProfileModule profileModule, ProfileSDUIActionResolver profileSDUIActionResolver) {
        return (SDUIActionResolver) C86010f.m270122e(profileModule.provideSDUIActionResolver(profileSDUIActionResolver));
    }

    @Override // xt3.InterfaceC83974a
    public SDUIActionResolver get() {
        return provideSDUIActionResolver(this.module, this.resolverProvider.get());
    }
}
