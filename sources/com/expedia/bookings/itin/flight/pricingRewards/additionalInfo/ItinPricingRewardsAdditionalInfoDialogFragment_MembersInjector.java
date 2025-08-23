package com.expedia.bookings.itin.flight.pricingRewards.additionalInfo;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class ItinPricingRewardsAdditionalInfoDialogFragment_MembersInjector implements InterfaceC53110b<ItinPricingRewardsAdditionalInfoDialogFragment> {
    private final InterfaceC83974a<ItinPricingRewardsAdditionalInfoDialogFragmentViewModel> p0Provider;

    public ItinPricingRewardsAdditionalInfoDialogFragment_MembersInjector(InterfaceC83974a<ItinPricingRewardsAdditionalInfoDialogFragmentViewModel> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<ItinPricingRewardsAdditionalInfoDialogFragment> create(InterfaceC83974a<ItinPricingRewardsAdditionalInfoDialogFragmentViewModel> interfaceC83974a) {
        return new ItinPricingRewardsAdditionalInfoDialogFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectSetViewModel(ItinPricingRewardsAdditionalInfoDialogFragment itinPricingRewardsAdditionalInfoDialogFragment, ItinPricingRewardsAdditionalInfoDialogFragmentViewModel itinPricingRewardsAdditionalInfoDialogFragmentViewModel) {
        itinPricingRewardsAdditionalInfoDialogFragment.setViewModel(itinPricingRewardsAdditionalInfoDialogFragmentViewModel);
    }

    public void injectMembers(ItinPricingRewardsAdditionalInfoDialogFragment itinPricingRewardsAdditionalInfoDialogFragment) {
        injectSetViewModel(itinPricingRewardsAdditionalInfoDialogFragment, this.p0Provider.get());
    }
}
