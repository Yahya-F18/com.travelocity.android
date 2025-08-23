package com.expedia.profile.dagger;

import com.expedia.profile.utils.EGDSSelectOptionsUtil;
import com.expedia.profile.utils.EGDSSelectOptionsUtilImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideEGDSSelectOptionsUtilFactory implements InterfaceC86007c<EGDSSelectOptionsUtil> {
    private final InterfaceC83974a<EGDSSelectOptionsUtilImpl> implProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideEGDSSelectOptionsUtilFactory(ProfileModule profileModule, InterfaceC83974a<EGDSSelectOptionsUtilImpl> interfaceC83974a) {
        this.module = profileModule;
        this.implProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideEGDSSelectOptionsUtilFactory create(ProfileModule profileModule, InterfaceC83974a<EGDSSelectOptionsUtilImpl> interfaceC83974a) {
        return new ProfileModule_ProvideEGDSSelectOptionsUtilFactory(profileModule, interfaceC83974a);
    }

    public static EGDSSelectOptionsUtil provideEGDSSelectOptionsUtil(ProfileModule profileModule, EGDSSelectOptionsUtilImpl eGDSSelectOptionsUtilImpl) {
        return (EGDSSelectOptionsUtil) C86010f.m270122e(profileModule.provideEGDSSelectOptionsUtil(eGDSSelectOptionsUtilImpl));
    }

    @Override // xt3.InterfaceC83974a
    public EGDSSelectOptionsUtil get() {
        return provideEGDSSelectOptionsUtil(this.module, this.implProvider.get());
    }
}
