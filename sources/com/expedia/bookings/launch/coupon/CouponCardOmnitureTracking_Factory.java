package com.expedia.bookings.launch.coupon;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CouponCardOmnitureTracking_Factory implements InterfaceC86007c<CouponCardOmnitureTracking> {

    public static final class InstanceHolder {
        private static final CouponCardOmnitureTracking_Factory INSTANCE = new CouponCardOmnitureTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static CouponCardOmnitureTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CouponCardOmnitureTracking newInstance() {
        return new CouponCardOmnitureTracking();
    }

    @Override // xt3.InterfaceC83974a
    public CouponCardOmnitureTracking get() {
        return newInstance();
    }
}
