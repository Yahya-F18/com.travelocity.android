package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel;
import com.expedia.profile.typeahead.NoOpTypeAheadFragmentViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PersonalInfoModule_ProvideTypeAheadFragmentViewModelFactory implements InterfaceC86007c<TypeAheadFragmentViewModel> {
    private final PersonalInfoModule module;
    private final InterfaceC83974a<NoOpTypeAheadFragmentViewModel> noOpProvider;

    public PersonalInfoModule_ProvideTypeAheadFragmentViewModelFactory(PersonalInfoModule personalInfoModule, InterfaceC83974a<NoOpTypeAheadFragmentViewModel> interfaceC83974a) {
        this.module = personalInfoModule;
        this.noOpProvider = interfaceC83974a;
    }

    public static PersonalInfoModule_ProvideTypeAheadFragmentViewModelFactory create(PersonalInfoModule personalInfoModule, InterfaceC83974a<NoOpTypeAheadFragmentViewModel> interfaceC83974a) {
        return new PersonalInfoModule_ProvideTypeAheadFragmentViewModelFactory(personalInfoModule, interfaceC83974a);
    }

    public static TypeAheadFragmentViewModel provideTypeAheadFragmentViewModel(PersonalInfoModule personalInfoModule, NoOpTypeAheadFragmentViewModel noOpTypeAheadFragmentViewModel) {
        return (TypeAheadFragmentViewModel) C86010f.m270122e(personalInfoModule.provideTypeAheadFragmentViewModel(noOpTypeAheadFragmentViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public TypeAheadFragmentViewModel get() {
        return provideTypeAheadFragmentViewModel(this.module, this.noOpProvider.get());
    }
}
