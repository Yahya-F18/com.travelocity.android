package com.expedia.bookings.itin.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinPriceUtil_Factory implements InterfaceC86007c<ItinPriceUtil> {

    public static final class InstanceHolder {
        private static final ItinPriceUtil_Factory INSTANCE = new ItinPriceUtil_Factory();

        private InstanceHolder() {
        }
    }

    public static ItinPriceUtil_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ItinPriceUtil newInstance() {
        return new ItinPriceUtil();
    }

    @Override // xt3.InterfaceC83974a
    public ItinPriceUtil get() {
        return newInstance();
    }
}
