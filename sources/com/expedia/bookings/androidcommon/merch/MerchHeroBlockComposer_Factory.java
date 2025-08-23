package com.expedia.bookings.androidcommon.merch;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MerchHeroBlockComposer_Factory implements InterfaceC86007c<MerchHeroBlockComposer> {

    public static final class InstanceHolder {
        private static final MerchHeroBlockComposer_Factory INSTANCE = new MerchHeroBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static MerchHeroBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MerchHeroBlockComposer newInstance() {
        return new MerchHeroBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public MerchHeroBlockComposer get() {
        return newInstance();
    }
}
