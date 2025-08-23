package com.expedia.bookings.androidcommon.rxBus;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class RxBus_Factory implements InterfaceC86007c<RxBus> {

    public static final class InstanceHolder {
        private static final RxBus_Factory INSTANCE = new RxBus_Factory();

        private InstanceHolder() {
        }
    }

    public static RxBus_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RxBus newInstance() {
        return new RxBus();
    }

    @Override // xt3.InterfaceC83974a
    public RxBus get() {
        return newInstance();
    }
}
