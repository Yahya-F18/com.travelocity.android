package com.expedia.bookings.androidcommon.globalnav;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class LoyaltyOneKeyCashConfigFactoryImpl_Factory implements InterfaceC86007c<LoyaltyOneKeyCashConfigFactoryImpl> {

    public static final class InstanceHolder {
        private static final LoyaltyOneKeyCashConfigFactoryImpl_Factory INSTANCE = new LoyaltyOneKeyCashConfigFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static LoyaltyOneKeyCashConfigFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LoyaltyOneKeyCashConfigFactoryImpl newInstance() {
        return new LoyaltyOneKeyCashConfigFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public LoyaltyOneKeyCashConfigFactoryImpl get() {
        return newInstance();
    }
}
