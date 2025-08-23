package com.expedia.bookings.androidcommon.abacus;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AbacusResponseUtil_Factory implements InterfaceC86007c<AbacusResponseUtil> {

    public static final class InstanceHolder {
        private static final AbacusResponseUtil_Factory INSTANCE = new AbacusResponseUtil_Factory();

        private InstanceHolder() {
        }
    }

    public static AbacusResponseUtil_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AbacusResponseUtil newInstance() {
        return new AbacusResponseUtil();
    }

    @Override // xt3.InterfaceC83974a
    public AbacusResponseUtil get() {
        return newInstance();
    }
}
