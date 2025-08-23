package com.expedia.bookings.itin.common.pricing.rewards.activity;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class FlightItinPricingRewardsActivity_MembersInjector implements InterfaceC53110b<FlightItinPricingRewardsActivity> {
    private final InterfaceC83974a<FlightItinPricingRewardsActivityViewModel> p0Provider;

    public FlightItinPricingRewardsActivity_MembersInjector(InterfaceC83974a<FlightItinPricingRewardsActivityViewModel> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<FlightItinPricingRewardsActivity> create(InterfaceC83974a<FlightItinPricingRewardsActivityViewModel> interfaceC83974a) {
        return new FlightItinPricingRewardsActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectSetViewModel(FlightItinPricingRewardsActivity flightItinPricingRewardsActivity, FlightItinPricingRewardsActivityViewModel flightItinPricingRewardsActivityViewModel) {
        flightItinPricingRewardsActivity.setViewModel(flightItinPricingRewardsActivityViewModel);
    }

    public void injectMembers(FlightItinPricingRewardsActivity flightItinPricingRewardsActivity) {
        injectSetViewModel(flightItinPricingRewardsActivity, this.p0Provider.get());
    }
}
