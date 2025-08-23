package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.utils.ItinPricingRewardsRouterImpl;
import com.expedia.bookings.itin.utils.navigation.ItinPricingRewardsRouter;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinRoutingModule_ProvideItinPricingRewardsRouter$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10904x6d409014 implements InterfaceC86007c<ItinPricingRewardsRouter> {
    private final InterfaceC83974a<ItinPricingRewardsRouterImpl> implProvider;
    private final ItinRoutingModule module;

    public C10904x6d409014(ItinRoutingModule itinRoutingModule, InterfaceC83974a<ItinPricingRewardsRouterImpl> interfaceC83974a) {
        this.module = itinRoutingModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10904x6d409014 create(ItinRoutingModule itinRoutingModule, InterfaceC83974a<ItinPricingRewardsRouterImpl> interfaceC83974a) {
        return new C10904x6d409014(itinRoutingModule, interfaceC83974a);
    }

    public static ItinPricingRewardsRouter provideItinPricingRewardsRouter$project_travelocityRelease(ItinRoutingModule itinRoutingModule, ItinPricingRewardsRouterImpl itinPricingRewardsRouterImpl) {
        return (ItinPricingRewardsRouter) C86010f.m270122e(itinRoutingModule.provideItinPricingRewardsRouter$project_travelocityRelease(itinPricingRewardsRouterImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinPricingRewardsRouter get() {
        return provideItinPricingRewardsRouter$project_travelocityRelease(this.module, this.implProvider.get());
    }
}
