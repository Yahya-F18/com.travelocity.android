package com.expedia.profile.dagger;

import com.expedia.profile.utils.InputHolder;
import com.expedia.profile.utils.InputHolderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideInputHolderFactory implements InterfaceC86007c<InputHolder> {
    private final InterfaceC83974a<InputHolderImpl> implProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideInputHolderFactory(ProfileModule profileModule, InterfaceC83974a<InputHolderImpl> interfaceC83974a) {
        this.module = profileModule;
        this.implProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideInputHolderFactory create(ProfileModule profileModule, InterfaceC83974a<InputHolderImpl> interfaceC83974a) {
        return new ProfileModule_ProvideInputHolderFactory(profileModule, interfaceC83974a);
    }

    public static InputHolder provideInputHolder(ProfileModule profileModule, InputHolderImpl inputHolderImpl) {
        return (InputHolder) C86010f.m270122e(profileModule.provideInputHolder(inputHolderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InputHolder get() {
        return provideInputHolder(this.module, this.implProvider.get());
    }
}
