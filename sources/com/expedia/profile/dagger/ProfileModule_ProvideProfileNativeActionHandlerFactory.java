package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.NativeActionHandler;
import com.expedia.profile.personalinfo.ProfileNativeActionHandler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideProfileNativeActionHandlerFactory implements InterfaceC86007c<NativeActionHandler> {
    private final InterfaceC83974a<ProfileNativeActionHandler> handlerProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideProfileNativeActionHandlerFactory(ProfileModule profileModule, InterfaceC83974a<ProfileNativeActionHandler> interfaceC83974a) {
        this.module = profileModule;
        this.handlerProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideProfileNativeActionHandlerFactory create(ProfileModule profileModule, InterfaceC83974a<ProfileNativeActionHandler> interfaceC83974a) {
        return new ProfileModule_ProvideProfileNativeActionHandlerFactory(profileModule, interfaceC83974a);
    }

    public static NativeActionHandler provideProfileNativeActionHandler(ProfileModule profileModule, ProfileNativeActionHandler profileNativeActionHandler) {
        return (NativeActionHandler) C86010f.m270122e(profileModule.provideProfileNativeActionHandler(profileNativeActionHandler));
    }

    @Override // xt3.InterfaceC83974a
    public NativeActionHandler get() {
        return provideProfileNativeActionHandler(this.module, this.handlerProvider.get());
    }
}
