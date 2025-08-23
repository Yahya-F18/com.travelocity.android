package com.expedia.bookings.androidcommon.globalnav;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class GlobalNavHeaderV1Composer_Factory implements InterfaceC86007c<GlobalNavHeaderV1Composer> {
    private final InterfaceC83974a<LoyaltyOneKeyCashConfigFactory> loyaltyOneKeyCashConfigFactoryProvider;

    public GlobalNavHeaderV1Composer_Factory(InterfaceC83974a<LoyaltyOneKeyCashConfigFactory> interfaceC83974a) {
        this.loyaltyOneKeyCashConfigFactoryProvider = interfaceC83974a;
    }

    public static GlobalNavHeaderV1Composer_Factory create(InterfaceC83974a<LoyaltyOneKeyCashConfigFactory> interfaceC83974a) {
        return new GlobalNavHeaderV1Composer_Factory(interfaceC83974a);
    }

    public static GlobalNavHeaderV1Composer newInstance(LoyaltyOneKeyCashConfigFactory loyaltyOneKeyCashConfigFactory) {
        return new GlobalNavHeaderV1Composer(loyaltyOneKeyCashConfigFactory);
    }

    @Override // xt3.InterfaceC83974a
    public GlobalNavHeaderV1Composer get() {
        return newInstance(this.loyaltyOneKeyCashConfigFactoryProvider.get());
    }
}
