package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.PageLoader;
import com.expedia.profile.personalinfo.ProfilePageLoader;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvidePageLoaderFactory implements InterfaceC86007c<PageLoader> {
    private final InterfaceC83974a<ProfilePageLoader> loaderProvider;
    private final ProfileModule module;

    public ProfileModule_ProvidePageLoaderFactory(ProfileModule profileModule, InterfaceC83974a<ProfilePageLoader> interfaceC83974a) {
        this.module = profileModule;
        this.loaderProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvidePageLoaderFactory create(ProfileModule profileModule, InterfaceC83974a<ProfilePageLoader> interfaceC83974a) {
        return new ProfileModule_ProvidePageLoaderFactory(profileModule, interfaceC83974a);
    }

    public static PageLoader providePageLoader(ProfileModule profileModule, ProfilePageLoader profilePageLoader) {
        return (PageLoader) C86010f.m270122e(profileModule.providePageLoader(profilePageLoader));
    }

    @Override // xt3.InterfaceC83974a
    public PageLoader get() {
        return providePageLoader(this.module, this.loaderProvider.get());
    }
}
