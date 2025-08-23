package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingRewardsActivityViewModel;
import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingRewardsActivityViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideCarItinPricingRewardsActivityViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10910x7d23a3f6 implements InterfaceC86007c<CarItinPricingRewardsActivityViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<CarItinPricingRewardsActivityViewModelImpl> viewModelProvider;

    public C10910x7d23a3f6(ItinScreenModule itinScreenModule, InterfaceC83974a<CarItinPricingRewardsActivityViewModelImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10910x7d23a3f6 create(ItinScreenModule itinScreenModule, InterfaceC83974a<CarItinPricingRewardsActivityViewModelImpl> interfaceC83974a) {
        return new C10910x7d23a3f6(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideCarItinPricingRewardsActivityViewModel$project_travelocityRelease */
    public static CarItinPricingRewardsActivityViewModel m40765xd56169bd(ItinScreenModule itinScreenModule, CarItinPricingRewardsActivityViewModelImpl carItinPricingRewardsActivityViewModelImpl) {
        return (CarItinPricingRewardsActivityViewModel) C86010f.m270122e(itinScreenModule.m40749xd56169bd(carItinPricingRewardsActivityViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CarItinPricingRewardsActivityViewModel get() {
        return m40765xd56169bd(this.module, this.viewModelProvider.get());
    }
}
