package com.expedia.profile.dagger;

import j23.C36070l;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideEGCAdapterFactory implements InterfaceC86007c<C36070l> {
    private final ProfileModule module;

    public ProfileModule_ProvideEGCAdapterFactory(ProfileModule profileModule) {
        this.module = profileModule;
    }

    public static ProfileModule_ProvideEGCAdapterFactory create(ProfileModule profileModule) {
        return new ProfileModule_ProvideEGCAdapterFactory(profileModule);
    }

    public static C36070l provideEGCAdapter(ProfileModule profileModule) {
        return (C36070l) C86010f.m270122e(profileModule.provideEGCAdapter());
    }

    @Override // xt3.InterfaceC83974a
    public C36070l get() {
        return provideEGCAdapter(this.module);
    }
}
