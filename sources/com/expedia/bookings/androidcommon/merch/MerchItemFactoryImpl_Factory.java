package com.expedia.bookings.androidcommon.merch;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MerchItemFactoryImpl_Factory implements InterfaceC86007c<MerchItemFactoryImpl> {

    public static final class InstanceHolder {
        private static final MerchItemFactoryImpl_Factory INSTANCE = new MerchItemFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static MerchItemFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MerchItemFactoryImpl newInstance() {
        return new MerchItemFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public MerchItemFactoryImpl get() {
        return newInstance();
    }
}
