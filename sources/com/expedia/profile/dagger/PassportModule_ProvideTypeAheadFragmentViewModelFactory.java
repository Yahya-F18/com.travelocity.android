package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel;
import com.expedia.profile.typeahead.NoOpTypeAheadFragmentViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PassportModule_ProvideTypeAheadFragmentViewModelFactory implements InterfaceC86007c<TypeAheadFragmentViewModel> {
    private final PassportModule module;
    private final InterfaceC83974a<NoOpTypeAheadFragmentViewModel> noOpProvider;

    public PassportModule_ProvideTypeAheadFragmentViewModelFactory(PassportModule passportModule, InterfaceC83974a<NoOpTypeAheadFragmentViewModel> interfaceC83974a) {
        this.module = passportModule;
        this.noOpProvider = interfaceC83974a;
    }

    public static PassportModule_ProvideTypeAheadFragmentViewModelFactory create(PassportModule passportModule, InterfaceC83974a<NoOpTypeAheadFragmentViewModel> interfaceC83974a) {
        return new PassportModule_ProvideTypeAheadFragmentViewModelFactory(passportModule, interfaceC83974a);
    }

    public static TypeAheadFragmentViewModel provideTypeAheadFragmentViewModel(PassportModule passportModule, NoOpTypeAheadFragmentViewModel noOpTypeAheadFragmentViewModel) {
        return (TypeAheadFragmentViewModel) C86010f.m270122e(passportModule.provideTypeAheadFragmentViewModel(noOpTypeAheadFragmentViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public TypeAheadFragmentViewModel get() {
        return provideTypeAheadFragmentViewModel(this.module, this.noOpProvider.get());
    }
}
