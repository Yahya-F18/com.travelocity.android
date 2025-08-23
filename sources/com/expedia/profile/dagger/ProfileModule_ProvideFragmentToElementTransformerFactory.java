package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolverImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideFragmentToElementTransformerFactory implements InterfaceC86007c<FragmentsToElementsResolver> {
    private final InterfaceC83974a<FragmentsToElementsResolverImpl> implProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideFragmentToElementTransformerFactory(ProfileModule profileModule, InterfaceC83974a<FragmentsToElementsResolverImpl> interfaceC83974a) {
        this.module = profileModule;
        this.implProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideFragmentToElementTransformerFactory create(ProfileModule profileModule, InterfaceC83974a<FragmentsToElementsResolverImpl> interfaceC83974a) {
        return new ProfileModule_ProvideFragmentToElementTransformerFactory(profileModule, interfaceC83974a);
    }

    public static FragmentsToElementsResolver provideFragmentToElementTransformer(ProfileModule profileModule, FragmentsToElementsResolverImpl fragmentsToElementsResolverImpl) {
        return (FragmentsToElementsResolver) C86010f.m270122e(profileModule.provideFragmentToElementTransformer(fragmentsToElementsResolverImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FragmentsToElementsResolver get() {
        return provideFragmentToElementTransformer(this.module, this.implProvider.get());
    }
}
