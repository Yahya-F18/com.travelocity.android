package com.expedia.bookings.mia;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MerchandisingScreenTrackingImpl_Factory implements InterfaceC86007c<MerchandisingScreenTrackingImpl> {

    public static final class InstanceHolder {
        private static final MerchandisingScreenTrackingImpl_Factory INSTANCE = new MerchandisingScreenTrackingImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static MerchandisingScreenTrackingImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MerchandisingScreenTrackingImpl newInstance() {
        return new MerchandisingScreenTrackingImpl();
    }

    @Override // xt3.InterfaceC83974a
    public MerchandisingScreenTrackingImpl get() {
        return newInstance();
    }
}
