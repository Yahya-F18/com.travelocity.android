package com.expedia.bookings.engagement.home;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SweepstakesItemFactoryImpl_Factory implements InterfaceC86007c<SweepstakesItemFactoryImpl> {

    public static final class InstanceHolder {
        private static final SweepstakesItemFactoryImpl_Factory INSTANCE = new SweepstakesItemFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SweepstakesItemFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SweepstakesItemFactoryImpl newInstance() {
        return new SweepstakesItemFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SweepstakesItemFactoryImpl get() {
        return newInstance();
    }
}
