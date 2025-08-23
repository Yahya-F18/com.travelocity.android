package com.expedia.profile.dagger;

import com.expedia.profile.utils.ScreenLoaderFlowProvider;
import com.expedia.profile.utils.ScreenLoaderFlowProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideScreenLoadHelperFactory implements InterfaceC86007c<ScreenLoaderFlowProvider> {
    private final InterfaceC83974a<ScreenLoaderFlowProviderImpl> implProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideScreenLoadHelperFactory(ProfileModule profileModule, InterfaceC83974a<ScreenLoaderFlowProviderImpl> interfaceC83974a) {
        this.module = profileModule;
        this.implProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideScreenLoadHelperFactory create(ProfileModule profileModule, InterfaceC83974a<ScreenLoaderFlowProviderImpl> interfaceC83974a) {
        return new ProfileModule_ProvideScreenLoadHelperFactory(profileModule, interfaceC83974a);
    }

    public static ScreenLoaderFlowProvider provideScreenLoadHelper(ProfileModule profileModule, ScreenLoaderFlowProviderImpl screenLoaderFlowProviderImpl) {
        return (ScreenLoaderFlowProvider) C86010f.m270122e(profileModule.provideScreenLoadHelper(screenLoaderFlowProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ScreenLoaderFlowProvider get() {
        return provideScreenLoadHelper(this.module, this.implProvider.get());
    }
}
