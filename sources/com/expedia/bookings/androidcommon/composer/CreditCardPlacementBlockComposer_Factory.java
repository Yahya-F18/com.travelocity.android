package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CreditCardPlacementBlockComposer_Factory implements InterfaceC86007c<CreditCardPlacementBlockComposer> {

    public static final class InstanceHolder {
        private static final CreditCardPlacementBlockComposer_Factory INSTANCE = new CreditCardPlacementBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static CreditCardPlacementBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CreditCardPlacementBlockComposer newInstance() {
        return new CreditCardPlacementBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public CreditCardPlacementBlockComposer get() {
        return newInstance();
    }
}
