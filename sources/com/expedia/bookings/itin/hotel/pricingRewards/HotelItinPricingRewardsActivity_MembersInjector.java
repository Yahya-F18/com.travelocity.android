package com.expedia.bookings.itin.hotel.pricingRewards;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class HotelItinPricingRewardsActivity_MembersInjector implements InterfaceC53110b<HotelItinPricingRewardsActivity> {
    private final InterfaceC83974a<HotelItinPricingRewardsActivityViewModel> p0Provider;

    public HotelItinPricingRewardsActivity_MembersInjector(InterfaceC83974a<HotelItinPricingRewardsActivityViewModel> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<HotelItinPricingRewardsActivity> create(InterfaceC83974a<HotelItinPricingRewardsActivityViewModel> interfaceC83974a) {
        return new HotelItinPricingRewardsActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectSetViewModel(HotelItinPricingRewardsActivity hotelItinPricingRewardsActivity, HotelItinPricingRewardsActivityViewModel hotelItinPricingRewardsActivityViewModel) {
        hotelItinPricingRewardsActivity.setViewModel(hotelItinPricingRewardsActivityViewModel);
    }

    public void injectMembers(HotelItinPricingRewardsActivity hotelItinPricingRewardsActivity) {
        injectSetViewModel(hotelItinPricingRewardsActivity, this.p0Provider.get());
    }
}
