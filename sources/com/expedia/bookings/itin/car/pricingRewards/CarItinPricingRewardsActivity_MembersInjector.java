package com.expedia.bookings.itin.car.pricingRewards;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class CarItinPricingRewardsActivity_MembersInjector implements InterfaceC53110b<CarItinPricingRewardsActivity> {
    private final InterfaceC83974a<CarItinPricingRewardsActivityViewModel> p0Provider;

    public CarItinPricingRewardsActivity_MembersInjector(InterfaceC83974a<CarItinPricingRewardsActivityViewModel> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<CarItinPricingRewardsActivity> create(InterfaceC83974a<CarItinPricingRewardsActivityViewModel> interfaceC83974a) {
        return new CarItinPricingRewardsActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectSetViewModel(CarItinPricingRewardsActivity carItinPricingRewardsActivity, CarItinPricingRewardsActivityViewModel carItinPricingRewardsActivityViewModel) {
        carItinPricingRewardsActivity.setViewModel(carItinPricingRewardsActivityViewModel);
    }

    public void injectMembers(CarItinPricingRewardsActivity carItinPricingRewardsActivity) {
        injectSetViewModel(carItinPricingRewardsActivity, this.p0Provider.get());
    }
}
