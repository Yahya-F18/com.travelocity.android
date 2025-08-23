package com.expedia.profile.dagger;

import com.expedia.profile.flightpreferences.TypeaheadViewModelImpl;
import i33.InterfaceC33619x0;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideTypeaheadViewModelImplFactory implements InterfaceC86007c<InterfaceC33619x0> {
    private final InterfaceC83974a<TypeaheadViewModelImpl> implProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideTypeaheadViewModelImplFactory(ProfileModule profileModule, InterfaceC83974a<TypeaheadViewModelImpl> interfaceC83974a) {
        this.module = profileModule;
        this.implProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideTypeaheadViewModelImplFactory create(ProfileModule profileModule, InterfaceC83974a<TypeaheadViewModelImpl> interfaceC83974a) {
        return new ProfileModule_ProvideTypeaheadViewModelImplFactory(profileModule, interfaceC83974a);
    }

    public static InterfaceC33619x0 provideTypeaheadViewModelImpl(ProfileModule profileModule, TypeaheadViewModelImpl typeaheadViewModelImpl) {
        return (InterfaceC33619x0) C86010f.m270122e(profileModule.provideTypeaheadViewModelImpl(typeaheadViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC33619x0 get() {
        return provideTypeaheadViewModelImpl(this.module, this.implProvider.get());
    }
}
