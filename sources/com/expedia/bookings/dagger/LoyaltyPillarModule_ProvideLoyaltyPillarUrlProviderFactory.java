package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.LoyaltyPillarUrlProvider;
import com.expedia.bookings.loyalty.LoyaltyPillarUrlProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LoyaltyPillarModule_ProvideLoyaltyPillarUrlProviderFactory implements InterfaceC86007c<LoyaltyPillarUrlProvider> {
    private final InterfaceC83974a<LoyaltyPillarUrlProviderImpl> implProvider;
    private final LoyaltyPillarModule module;

    public LoyaltyPillarModule_ProvideLoyaltyPillarUrlProviderFactory(LoyaltyPillarModule loyaltyPillarModule, InterfaceC83974a<LoyaltyPillarUrlProviderImpl> interfaceC83974a) {
        this.module = loyaltyPillarModule;
        this.implProvider = interfaceC83974a;
    }

    public static LoyaltyPillarModule_ProvideLoyaltyPillarUrlProviderFactory create(LoyaltyPillarModule loyaltyPillarModule, InterfaceC83974a<LoyaltyPillarUrlProviderImpl> interfaceC83974a) {
        return new LoyaltyPillarModule_ProvideLoyaltyPillarUrlProviderFactory(loyaltyPillarModule, interfaceC83974a);
    }

    public static LoyaltyPillarUrlProvider provideLoyaltyPillarUrlProvider(LoyaltyPillarModule loyaltyPillarModule, LoyaltyPillarUrlProviderImpl loyaltyPillarUrlProviderImpl) {
        return (LoyaltyPillarUrlProvider) C86010f.m270122e(loyaltyPillarModule.provideLoyaltyPillarUrlProvider(loyaltyPillarUrlProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public LoyaltyPillarUrlProvider get() {
        return provideLoyaltyPillarUrlProvider(this.module, this.implProvider.get());
    }
}
