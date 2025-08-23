package com.expedia.bookings.sdui.loader;

import androidx.view.C4095g1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class TripsLoaderDialogFragment_MembersInjector implements InterfaceC53110b<TripsLoaderDialogFragment> {
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public TripsLoaderDialogFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        this.viewModelFactoryProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<TripsLoaderDialogFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        return new TripsLoaderDialogFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModelFactory(TripsLoaderDialogFragment tripsLoaderDialogFragment, C4095g1.c cVar) {
        tripsLoaderDialogFragment.viewModelFactory = cVar;
    }

    public void injectMembers(TripsLoaderDialogFragment tripsLoaderDialogFragment) {
        injectViewModelFactory(tripsLoaderDialogFragment, this.viewModelFactoryProvider.get());
    }
}
