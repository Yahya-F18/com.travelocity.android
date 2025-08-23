package com.expedia.bookings.androidcommon.trips;

import androidx.view.C4095g1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class AbstractTripsShareDialogFragment_MembersInjector implements InterfaceC53110b<AbstractTripsShareDialogFragment> {
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public AbstractTripsShareDialogFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        this.viewModelFactoryProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<AbstractTripsShareDialogFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        return new AbstractTripsShareDialogFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModelFactory(AbstractTripsShareDialogFragment abstractTripsShareDialogFragment, C4095g1.c cVar) {
        abstractTripsShareDialogFragment.viewModelFactory = cVar;
    }

    public void injectMembers(AbstractTripsShareDialogFragment abstractTripsShareDialogFragment) {
        injectViewModelFactory(abstractTripsShareDialogFragment, this.viewModelFactoryProvider.get());
    }
}
