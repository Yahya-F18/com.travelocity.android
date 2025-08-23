package com.expedia.bookings.sdui.loader;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsLoaderDialogFragmentViewModelImpl_Factory implements InterfaceC86007c<TripsLoaderDialogFragmentViewModelImpl> {
    private final InterfaceC83974a<TripsLoaderDialogDismissObserver> dismissCallBackProvider;

    public TripsLoaderDialogFragmentViewModelImpl_Factory(InterfaceC83974a<TripsLoaderDialogDismissObserver> interfaceC83974a) {
        this.dismissCallBackProvider = interfaceC83974a;
    }

    public static TripsLoaderDialogFragmentViewModelImpl_Factory create(InterfaceC83974a<TripsLoaderDialogDismissObserver> interfaceC83974a) {
        return new TripsLoaderDialogFragmentViewModelImpl_Factory(interfaceC83974a);
    }

    public static TripsLoaderDialogFragmentViewModelImpl newInstance(TripsLoaderDialogDismissObserver tripsLoaderDialogDismissObserver) {
        return new TripsLoaderDialogFragmentViewModelImpl(tripsLoaderDialogDismissObserver);
    }

    @Override // xt3.InterfaceC83974a
    public TripsLoaderDialogFragmentViewModelImpl get() {
        return newInstance(this.dismissCallBackProvider.get());
    }
}
