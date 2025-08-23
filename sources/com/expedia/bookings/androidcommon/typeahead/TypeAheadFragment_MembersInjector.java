package com.expedia.bookings.androidcommon.typeahead;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class TypeAheadFragment_MembersInjector implements InterfaceC53110b<TypeAheadFragment> {
    private final InterfaceC83974a<TypeAheadFragmentViewModel> viewModelProvider;

    public TypeAheadFragment_MembersInjector(InterfaceC83974a<TypeAheadFragmentViewModel> interfaceC83974a) {
        this.viewModelProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<TypeAheadFragment> create(InterfaceC83974a<TypeAheadFragmentViewModel> interfaceC83974a) {
        return new TypeAheadFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModel(TypeAheadFragment typeAheadFragment, TypeAheadFragmentViewModel typeAheadFragmentViewModel) {
        typeAheadFragment.viewModel = typeAheadFragmentViewModel;
    }

    public void injectMembers(TypeAheadFragment typeAheadFragment) {
        injectViewModel(typeAheadFragment, this.viewModelProvider.get());
    }
}
