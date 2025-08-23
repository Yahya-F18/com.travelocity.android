package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel;
import com.expedia.profile.typeahead.NoOpTypeAheadFragmentViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TSAModule_ProvideTypeAheadFragmentViewModelFactory implements InterfaceC86007c<TypeAheadFragmentViewModel> {
    private final TSAModule module;
    private final InterfaceC83974a<NoOpTypeAheadFragmentViewModel> noOpProvider;

    public TSAModule_ProvideTypeAheadFragmentViewModelFactory(TSAModule tSAModule, InterfaceC83974a<NoOpTypeAheadFragmentViewModel> interfaceC83974a) {
        this.module = tSAModule;
        this.noOpProvider = interfaceC83974a;
    }

    public static TSAModule_ProvideTypeAheadFragmentViewModelFactory create(TSAModule tSAModule, InterfaceC83974a<NoOpTypeAheadFragmentViewModel> interfaceC83974a) {
        return new TSAModule_ProvideTypeAheadFragmentViewModelFactory(tSAModule, interfaceC83974a);
    }

    public static TypeAheadFragmentViewModel provideTypeAheadFragmentViewModel(TSAModule tSAModule, NoOpTypeAheadFragmentViewModel noOpTypeAheadFragmentViewModel) {
        return (TypeAheadFragmentViewModel) C86010f.m270122e(tSAModule.provideTypeAheadFragmentViewModel(noOpTypeAheadFragmentViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public TypeAheadFragmentViewModel get() {
        return provideTypeAheadFragmentViewModel(this.module, this.noOpProvider.get());
    }
}
