package com.expedia.bookings.loyalty;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OneKeyLoyaltyBannerItemFactoryImpl_Factory implements InterfaceC86007c<OneKeyLoyaltyBannerItemFactoryImpl> {

    public static final class InstanceHolder {
        private static final OneKeyLoyaltyBannerItemFactoryImpl_Factory INSTANCE = new OneKeyLoyaltyBannerItemFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static OneKeyLoyaltyBannerItemFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OneKeyLoyaltyBannerItemFactoryImpl newInstance() {
        return new OneKeyLoyaltyBannerItemFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public OneKeyLoyaltyBannerItemFactoryImpl get() {
        return newInstance();
    }
}
