package com.expedia.bookings.sdui;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SharedWishListSnackbarEmiter_Factory implements InterfaceC86007c<SharedWishListSnackbarEmiter> {

    public static final class InstanceHolder {
        private static final SharedWishListSnackbarEmiter_Factory INSTANCE = new SharedWishListSnackbarEmiter_Factory();

        private InstanceHolder() {
        }
    }

    public static SharedWishListSnackbarEmiter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SharedWishListSnackbarEmiter newInstance() {
        return new SharedWishListSnackbarEmiter();
    }

    @Override // xt3.InterfaceC83974a
    public SharedWishListSnackbarEmiter get() {
        return newInstance();
    }
}
