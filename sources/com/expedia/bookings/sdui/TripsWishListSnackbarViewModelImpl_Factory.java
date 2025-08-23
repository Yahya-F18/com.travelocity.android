package com.expedia.bookings.sdui;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsWishListSnackbarViewModelImpl_Factory implements InterfaceC86007c<TripsWishListSnackbarViewModelImpl> {
    private final InterfaceC83974a<SharedWishListSnackbarEmiter> displaySnackbarMessageProvider;

    public TripsWishListSnackbarViewModelImpl_Factory(InterfaceC83974a<SharedWishListSnackbarEmiter> interfaceC83974a) {
        this.displaySnackbarMessageProvider = interfaceC83974a;
    }

    public static TripsWishListSnackbarViewModelImpl_Factory create(InterfaceC83974a<SharedWishListSnackbarEmiter> interfaceC83974a) {
        return new TripsWishListSnackbarViewModelImpl_Factory(interfaceC83974a);
    }

    public static TripsWishListSnackbarViewModelImpl newInstance(SharedWishListSnackbarEmiter sharedWishListSnackbarEmiter) {
        return new TripsWishListSnackbarViewModelImpl(sharedWishListSnackbarEmiter);
    }

    @Override // xt3.InterfaceC83974a
    public TripsWishListSnackbarViewModelImpl get() {
        return newInstance(this.displaySnackbarMessageProvider.get());
    }
}
