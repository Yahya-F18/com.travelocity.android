package com.expedia.bookings.androidcommon.error;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class ErrorFragment_MembersInjector implements InterfaceC53110b<ErrorFragment> {
    private final InterfaceC83974a<ErrorFragmentViewModel> viewModelProvider;

    public ErrorFragment_MembersInjector(InterfaceC83974a<ErrorFragmentViewModel> interfaceC83974a) {
        this.viewModelProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<ErrorFragment> create(InterfaceC83974a<ErrorFragmentViewModel> interfaceC83974a) {
        return new ErrorFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModel(ErrorFragment errorFragment, ErrorFragmentViewModel errorFragmentViewModel) {
        errorFragment.viewModel = errorFragmentViewModel;
    }

    public void injectMembers(ErrorFragment errorFragment) {
        injectViewModel(errorFragment, this.viewModelProvider.get());
    }
}
