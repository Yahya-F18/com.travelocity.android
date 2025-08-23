package com.expedia.profile.dagger;

import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvidePageHeaderValueFactory implements InterfaceC86007c<String> {
    private final ProfileModule module;
    private final InterfaceC83974a<String> pageNameProvider;

    public ProfileModule_ProvidePageHeaderValueFactory(ProfileModule profileModule, InterfaceC83974a<String> interfaceC83974a) {
        this.module = profileModule;
        this.pageNameProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvidePageHeaderValueFactory create(ProfileModule profileModule, InterfaceC83974a<String> interfaceC83974a) {
        return new ProfileModule_ProvidePageHeaderValueFactory(profileModule, interfaceC83974a);
    }

    public static String providePageHeaderValue(ProfileModule profileModule, String str) {
        return (String) C86010f.m270122e(profileModule.providePageHeaderValue(str));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providePageHeaderValue(this.module, this.pageNameProvider.get());
    }
}
