package com.expedia.bookings.androidcommon;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BexSystemClockImpl_Factory implements InterfaceC86007c<BexSystemClockImpl> {

    public static final class InstanceHolder {
        private static final BexSystemClockImpl_Factory INSTANCE = new BexSystemClockImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static BexSystemClockImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BexSystemClockImpl newInstance() {
        return new BexSystemClockImpl();
    }

    @Override // xt3.InterfaceC83974a
    public BexSystemClockImpl get() {
        return newInstance();
    }
}
