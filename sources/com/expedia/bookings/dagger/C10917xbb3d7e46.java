package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivityViewModel;
import com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivityViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideFlightItinPricingRewardsActivityViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10917xbb3d7e46 implements InterfaceC86007c<FlightItinPricingRewardsActivityViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<FlightItinPricingRewardsActivityViewModelImpl> viewModelProvider;

    public C10917xbb3d7e46(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinPricingRewardsActivityViewModelImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10917xbb3d7e46 create(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinPricingRewardsActivityViewModelImpl> interfaceC83974a) {
        return new C10917xbb3d7e46(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideFlightItinPricingRewardsActivityViewModel$project_travelocityRelease */
    public static FlightItinPricingRewardsActivityViewModel m40768x8da7fa3b(ItinScreenModule itinScreenModule, FlightItinPricingRewardsActivityViewModelImpl flightItinPricingRewardsActivityViewModelImpl) {
        return (FlightItinPricingRewardsActivityViewModel) C86010f.m270122e(itinScreenModule.m40752x8da7fa3b(flightItinPricingRewardsActivityViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinPricingRewardsActivityViewModel get() {
        return m40768x8da7fa3b(this.module, this.viewModelProvider.get());
    }
}
