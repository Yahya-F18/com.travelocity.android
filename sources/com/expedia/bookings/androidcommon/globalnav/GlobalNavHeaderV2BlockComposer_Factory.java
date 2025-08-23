package com.expedia.bookings.androidcommon.globalnav;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class GlobalNavHeaderV2BlockComposer_Factory implements InterfaceC86007c<GlobalNavHeaderV2BlockComposer> {
    private final InterfaceC83974a<LoyaltyOneKeyCashConfigFactory> loyaltyOneKeyCashConfigFactoryProvider;

    public GlobalNavHeaderV2BlockComposer_Factory(InterfaceC83974a<LoyaltyOneKeyCashConfigFactory> interfaceC83974a) {
        this.loyaltyOneKeyCashConfigFactoryProvider = interfaceC83974a;
    }

    public static GlobalNavHeaderV2BlockComposer_Factory create(InterfaceC83974a<LoyaltyOneKeyCashConfigFactory> interfaceC83974a) {
        return new GlobalNavHeaderV2BlockComposer_Factory(interfaceC83974a);
    }

    public static GlobalNavHeaderV2BlockComposer newInstance(LoyaltyOneKeyCashConfigFactory loyaltyOneKeyCashConfigFactory) {
        return new GlobalNavHeaderV2BlockComposer(loyaltyOneKeyCashConfigFactory);
    }

    @Override // xt3.InterfaceC83974a
    public GlobalNavHeaderV2BlockComposer get() {
        return newInstance(this.loyaltyOneKeyCashConfigFactoryProvider.get());
    }
}
