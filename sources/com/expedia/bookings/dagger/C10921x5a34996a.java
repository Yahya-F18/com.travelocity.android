package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsToolbarViewModel;
import com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideFlightItinPricingRewardsToolbarViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10921x5a34996a implements InterfaceC86007c<ItinToolbarViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<FlightItinPricingRewardsToolbarViewModel> viewModelProvider;

    public C10921x5a34996a(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinPricingRewardsToolbarViewModel> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10921x5a34996a create(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinPricingRewardsToolbarViewModel> interfaceC83974a) {
        return new C10921x5a34996a(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideFlightItinPricingRewardsToolbarViewModel$project_travelocityRelease */
    public static ItinToolbarViewModel m40772x6bc04089(ItinScreenModule itinScreenModule, FlightItinPricingRewardsToolbarViewModel flightItinPricingRewardsToolbarViewModel) {
        return (ItinToolbarViewModel) C86010f.m270122e(itinScreenModule.m40756x6bc04089(flightItinPricingRewardsToolbarViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public ItinToolbarViewModel get() {
        return m40772x6bc04089(this.module, this.viewModelProvider.get());
    }
}
