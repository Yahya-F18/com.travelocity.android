package com.expedia.profile.dagger;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PersonalInfoModule_ProvidePageNameFactory implements InterfaceC86007c<String> {
    private final PersonalInfoModule module;

    public PersonalInfoModule_ProvidePageNameFactory(PersonalInfoModule personalInfoModule) {
        this.module = personalInfoModule;
    }

    public static PersonalInfoModule_ProvidePageNameFactory create(PersonalInfoModule personalInfoModule) {
        return new PersonalInfoModule_ProvidePageNameFactory(personalInfoModule);
    }

    public static String providePageName(PersonalInfoModule personalInfoModule) {
        return (String) C86010f.m270122e(personalInfoModule.providePageName());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providePageName(this.module);
    }
}
