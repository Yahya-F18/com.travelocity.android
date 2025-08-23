package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.transformer.FragmentsToActionsResolver;
import com.expedia.bookings.data.sdui.transformer.FragmentsToActionsResolverImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideFragmentsToActionsResolverFactory implements InterfaceC86007c<FragmentsToActionsResolver> {
    private final InterfaceC83974a<FragmentsToActionsResolverImpl> implProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideFragmentsToActionsResolverFactory(ProfileModule profileModule, InterfaceC83974a<FragmentsToActionsResolverImpl> interfaceC83974a) {
        this.module = profileModule;
        this.implProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideFragmentsToActionsResolverFactory create(ProfileModule profileModule, InterfaceC83974a<FragmentsToActionsResolverImpl> interfaceC83974a) {
        return new ProfileModule_ProvideFragmentsToActionsResolverFactory(profileModule, interfaceC83974a);
    }

    public static FragmentsToActionsResolver provideFragmentsToActionsResolver(ProfileModule profileModule, FragmentsToActionsResolverImpl fragmentsToActionsResolverImpl) {
        return (FragmentsToActionsResolver) C86010f.m270122e(profileModule.provideFragmentsToActionsResolver(fragmentsToActionsResolverImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FragmentsToActionsResolver get() {
        return provideFragmentsToActionsResolver(this.module, this.implProvider.get());
    }
}
