package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AbandonedCheckoutBlockComposer_Factory implements InterfaceC86007c<AbandonedCheckoutBlockComposer> {

    public static final class InstanceHolder {
        private static final AbandonedCheckoutBlockComposer_Factory INSTANCE = new AbandonedCheckoutBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static AbandonedCheckoutBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AbandonedCheckoutBlockComposer newInstance() {
        return new AbandonedCheckoutBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public AbandonedCheckoutBlockComposer get() {
        return newInstance();
    }
}
