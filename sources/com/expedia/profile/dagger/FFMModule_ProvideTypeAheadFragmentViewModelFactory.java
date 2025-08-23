package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel;
import com.expedia.profile.typeahead.NoOpTypeAheadFragmentViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FFMModule_ProvideTypeAheadFragmentViewModelFactory implements InterfaceC86007c<TypeAheadFragmentViewModel> {
    private final FFMModule module;
    private final InterfaceC83974a<NoOpTypeAheadFragmentViewModel> noOpProvider;

    public FFMModule_ProvideTypeAheadFragmentViewModelFactory(FFMModule fFMModule, InterfaceC83974a<NoOpTypeAheadFragmentViewModel> interfaceC83974a) {
        this.module = fFMModule;
        this.noOpProvider = interfaceC83974a;
    }

    public static FFMModule_ProvideTypeAheadFragmentViewModelFactory create(FFMModule fFMModule, InterfaceC83974a<NoOpTypeAheadFragmentViewModel> interfaceC83974a) {
        return new FFMModule_ProvideTypeAheadFragmentViewModelFactory(fFMModule, interfaceC83974a);
    }

    public static TypeAheadFragmentViewModel provideTypeAheadFragmentViewModel(FFMModule fFMModule, NoOpTypeAheadFragmentViewModel noOpTypeAheadFragmentViewModel) {
        return (TypeAheadFragmentViewModel) C86010f.m270122e(fFMModule.provideTypeAheadFragmentViewModel(noOpTypeAheadFragmentViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public TypeAheadFragmentViewModel get() {
        return provideTypeAheadFragmentViewModel(this.module, this.noOpProvider.get());
    }
}
