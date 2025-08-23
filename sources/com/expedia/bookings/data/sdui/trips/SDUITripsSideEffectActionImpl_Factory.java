package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsSideEffectActionImpl_Factory implements InterfaceC86007c<SDUITripsSideEffectActionImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsSideEffectActionImpl_Factory INSTANCE = new SDUITripsSideEffectActionImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsSideEffectActionImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsSideEffectActionImpl newInstance() {
        return new SDUITripsSideEffectActionImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsSideEffectActionImpl get() {
        return newInstance();
    }
}
