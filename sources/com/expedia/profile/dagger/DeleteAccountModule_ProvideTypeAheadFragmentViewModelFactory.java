package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel;
import com.expedia.profile.typeahead.NoOpTypeAheadFragmentViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeleteAccountModule_ProvideTypeAheadFragmentViewModelFactory implements InterfaceC86007c<TypeAheadFragmentViewModel> {
    private final DeleteAccountModule module;
    private final InterfaceC83974a<NoOpTypeAheadFragmentViewModel> noOpProvider;

    public DeleteAccountModule_ProvideTypeAheadFragmentViewModelFactory(DeleteAccountModule deleteAccountModule, InterfaceC83974a<NoOpTypeAheadFragmentViewModel> interfaceC83974a) {
        this.module = deleteAccountModule;
        this.noOpProvider = interfaceC83974a;
    }

    public static DeleteAccountModule_ProvideTypeAheadFragmentViewModelFactory create(DeleteAccountModule deleteAccountModule, InterfaceC83974a<NoOpTypeAheadFragmentViewModel> interfaceC83974a) {
        return new DeleteAccountModule_ProvideTypeAheadFragmentViewModelFactory(deleteAccountModule, interfaceC83974a);
    }

    public static TypeAheadFragmentViewModel provideTypeAheadFragmentViewModel(DeleteAccountModule deleteAccountModule, NoOpTypeAheadFragmentViewModel noOpTypeAheadFragmentViewModel) {
        return (TypeAheadFragmentViewModel) C86010f.m270122e(deleteAccountModule.provideTypeAheadFragmentViewModel(noOpTypeAheadFragmentViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public TypeAheadFragmentViewModel get() {
        return provideTypeAheadFragmentViewModel(this.module, this.noOpProvider.get());
    }
}
