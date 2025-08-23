package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.GQLFragmentSubmitSource;
import com.expedia.profile.repo.PersonalInfoSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PersonalInfoModule_ProvideGQLFragmentSourceFactory implements InterfaceC86007c<GQLFragmentSubmitSource> {
    private final PersonalInfoModule module;
    private final InterfaceC83974a<PersonalInfoSource> sourceProvider;

    public PersonalInfoModule_ProvideGQLFragmentSourceFactory(PersonalInfoModule personalInfoModule, InterfaceC83974a<PersonalInfoSource> interfaceC83974a) {
        this.module = personalInfoModule;
        this.sourceProvider = interfaceC83974a;
    }

    public static PersonalInfoModule_ProvideGQLFragmentSourceFactory create(PersonalInfoModule personalInfoModule, InterfaceC83974a<PersonalInfoSource> interfaceC83974a) {
        return new PersonalInfoModule_ProvideGQLFragmentSourceFactory(personalInfoModule, interfaceC83974a);
    }

    public static GQLFragmentSubmitSource provideGQLFragmentSource(PersonalInfoModule personalInfoModule, PersonalInfoSource personalInfoSource) {
        return (GQLFragmentSubmitSource) C86010f.m270122e(personalInfoModule.provideGQLFragmentSource(personalInfoSource));
    }

    @Override // xt3.InterfaceC83974a
    public GQLFragmentSubmitSource get() {
        return provideGQLFragmentSource(this.module, this.sourceProvider.get());
    }
}
