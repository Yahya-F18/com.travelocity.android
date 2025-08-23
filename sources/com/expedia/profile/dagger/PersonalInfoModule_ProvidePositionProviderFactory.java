package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.PersonalInfoPositionProvider;
import com.expedia.profile.utils.PositionProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PersonalInfoModule_ProvidePositionProviderFactory implements InterfaceC86007c<PositionProvider> {
    private final InterfaceC83974a<PersonalInfoPositionProvider> implProvider;
    private final PersonalInfoModule module;

    public PersonalInfoModule_ProvidePositionProviderFactory(PersonalInfoModule personalInfoModule, InterfaceC83974a<PersonalInfoPositionProvider> interfaceC83974a) {
        this.module = personalInfoModule;
        this.implProvider = interfaceC83974a;
    }

    public static PersonalInfoModule_ProvidePositionProviderFactory create(PersonalInfoModule personalInfoModule, InterfaceC83974a<PersonalInfoPositionProvider> interfaceC83974a) {
        return new PersonalInfoModule_ProvidePositionProviderFactory(personalInfoModule, interfaceC83974a);
    }

    public static PositionProvider providePositionProvider(PersonalInfoModule personalInfoModule, PersonalInfoPositionProvider personalInfoPositionProvider) {
        return (PositionProvider) C86010f.m270122e(personalInfoModule.providePositionProvider(personalInfoPositionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PositionProvider get() {
        return providePositionProvider(this.module, this.implProvider.get());
    }
}
