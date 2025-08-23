package com.expedia.bookings.sdui.dialog;

import androidx.view.C4095g1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class TripsDialogFragment_MembersInjector implements InterfaceC53110b<TripsDialogFragment> {
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public TripsDialogFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        this.viewModelFactoryProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<TripsDialogFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        return new TripsDialogFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModelFactory(TripsDialogFragment tripsDialogFragment, C4095g1.c cVar) {
        tripsDialogFragment.viewModelFactory = cVar;
    }

    public void injectMembers(TripsDialogFragment tripsDialogFragment) {
        injectViewModelFactory(tripsDialogFragment, this.viewModelFactoryProvider.get());
    }
}
