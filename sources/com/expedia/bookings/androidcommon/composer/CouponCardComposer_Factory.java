package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CouponCardComposer_Factory implements InterfaceC86007c<CouponCardComposer> {

    public static final class InstanceHolder {
        private static final CouponCardComposer_Factory INSTANCE = new CouponCardComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static CouponCardComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CouponCardComposer newInstance() {
        return new CouponCardComposer();
    }

    @Override // xt3.InterfaceC83974a
    public CouponCardComposer get() {
        return newInstance();
    }
}
