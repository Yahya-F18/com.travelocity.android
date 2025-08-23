package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PersonalInfoModule_ProvideToolbarTitleFactory implements InterfaceC86007c<String> {
    private final PersonalInfoModule module;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public PersonalInfoModule_ProvideToolbarTitleFactory(PersonalInfoModule personalInfoModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        this.module = personalInfoModule;
        this.stringSourceProvider = interfaceC83974a;
    }

    public static PersonalInfoModule_ProvideToolbarTitleFactory create(PersonalInfoModule personalInfoModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        return new PersonalInfoModule_ProvideToolbarTitleFactory(personalInfoModule, interfaceC83974a);
    }

    public static String provideToolbarTitle(PersonalInfoModule personalInfoModule, StringSource stringSource) {
        return (String) C86010f.m270122e(personalInfoModule.provideToolbarTitle(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideToolbarTitle(this.module, this.stringSourceProvider.get());
    }
}
