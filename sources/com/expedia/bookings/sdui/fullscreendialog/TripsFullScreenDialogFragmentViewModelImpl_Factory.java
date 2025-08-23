package com.expedia.bookings.sdui.fullscreendialog;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.sdui.factory.TripsFullScreenDialogFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsFullScreenDialogFragmentViewModelImpl_Factory implements InterfaceC86007c<TripsFullScreenDialogFragmentViewModelImpl> {
    private final InterfaceC83974a<DrawableResIdHolderFactory> iconFactoryProvider;
    private final InterfaceC83974a<TripsFullScreenDialogFactory> tripsFullScreenDialogViewFactoryProvider;

    public TripsFullScreenDialogFragmentViewModelImpl_Factory(InterfaceC83974a<TripsFullScreenDialogFactory> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2) {
        this.tripsFullScreenDialogViewFactoryProvider = interfaceC83974a;
        this.iconFactoryProvider = interfaceC83974a2;
    }

    public static TripsFullScreenDialogFragmentViewModelImpl_Factory create(InterfaceC83974a<TripsFullScreenDialogFactory> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2) {
        return new TripsFullScreenDialogFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsFullScreenDialogFragmentViewModelImpl newInstance(TripsFullScreenDialogFactory tripsFullScreenDialogFactory, DrawableResIdHolderFactory drawableResIdHolderFactory) {
        return new TripsFullScreenDialogFragmentViewModelImpl(tripsFullScreenDialogFactory, drawableResIdHolderFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsFullScreenDialogFragmentViewModelImpl get() {
        return newInstance(this.tripsFullScreenDialogViewFactoryProvider.get(), this.iconFactoryProvider.get());
    }
}
