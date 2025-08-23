package com.expedia.bookings.sdui;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsFormInputHolderImpl_Factory implements InterfaceC86007c<TripsFormInputHolderImpl> {

    public static final class InstanceHolder {
        private static final TripsFormInputHolderImpl_Factory INSTANCE = new TripsFormInputHolderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsFormInputHolderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsFormInputHolderImpl newInstance() {
        return new TripsFormInputHolderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsFormInputHolderImpl get() {
        return newInstance();
    }
}
