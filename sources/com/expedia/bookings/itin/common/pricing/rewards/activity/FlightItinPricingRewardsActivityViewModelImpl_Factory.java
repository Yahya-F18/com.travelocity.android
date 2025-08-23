package com.expedia.bookings.itin.common.pricing.rewards.activity;

import com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceViewModel;
import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleDescriptionViewModel;
import com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel;
import com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoWidgetViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidgetViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidgetViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.totalPrice.FlightItinPricingRewardsTotalPriceWidgetViewModel;
import com.expedia.bookings.itin.scopes.TripDetailsScope;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FlightItinPricingRewardsActivityViewModelImpl_Factory implements InterfaceC86007c<FlightItinPricingRewardsActivityViewModelImpl> {
    private final InterfaceC83974a<ItinPricingRewardsAdditionalInfoWidgetViewModel> additionalInfoWidgetViewModelProvider;
    private final InterfaceC83974a<FlightItinPriceSummaryWidgetViewModel> flightItinPriceSummaryWidgetViewModelProvider;
    private final InterfaceC83974a<ItinToolbarViewModel> flightItinPricingRewardsToolbarViewModelProvider;
    private final InterfaceC83974a<TripDetailsScope> flightPricingScopeProvider;
    private final InterfaceC83974a<ItinActiveInsuranceViewModel> itinActiveInsuranceViewModelProvider;
    private final InterfaceC83974a<ItinPricingBundleDescriptionViewModel> pricingBundleDescriptionViewModelProvider;
    private final InterfaceC83974a<ItinPricingRewardsSubtotalWidgetViewModel> subtotalWidgetViewModelProvider;
    private final InterfaceC83974a<FlightItinPricingRewardsTotalPriceWidgetViewModel> totalPriceWidgetViewModelProvider;
    private final InterfaceC83974a<ItinViewReceiptViewModel> viewReceiptViewModelProvider;

    public FlightItinPricingRewardsActivityViewModelImpl_Factory(InterfaceC83974a<TripDetailsScope> interfaceC83974a, InterfaceC83974a<FlightItinPriceSummaryWidgetViewModel> interfaceC83974a2, InterfaceC83974a<ItinViewReceiptViewModel> interfaceC83974a3, InterfaceC83974a<ItinPricingRewardsSubtotalWidgetViewModel> interfaceC83974a4, InterfaceC83974a<FlightItinPricingRewardsTotalPriceWidgetViewModel> interfaceC83974a5, InterfaceC83974a<ItinPricingRewardsAdditionalInfoWidgetViewModel> interfaceC83974a6, InterfaceC83974a<ItinPricingBundleDescriptionViewModel> interfaceC83974a7, InterfaceC83974a<ItinToolbarViewModel> interfaceC83974a8, InterfaceC83974a<ItinActiveInsuranceViewModel> interfaceC83974a9) {
        this.flightPricingScopeProvider = interfaceC83974a;
        this.flightItinPriceSummaryWidgetViewModelProvider = interfaceC83974a2;
        this.viewReceiptViewModelProvider = interfaceC83974a3;
        this.subtotalWidgetViewModelProvider = interfaceC83974a4;
        this.totalPriceWidgetViewModelProvider = interfaceC83974a5;
        this.additionalInfoWidgetViewModelProvider = interfaceC83974a6;
        this.pricingBundleDescriptionViewModelProvider = interfaceC83974a7;
        this.flightItinPricingRewardsToolbarViewModelProvider = interfaceC83974a8;
        this.itinActiveInsuranceViewModelProvider = interfaceC83974a9;
    }

    public static FlightItinPricingRewardsActivityViewModelImpl_Factory create(InterfaceC83974a<TripDetailsScope> interfaceC83974a, InterfaceC83974a<FlightItinPriceSummaryWidgetViewModel> interfaceC83974a2, InterfaceC83974a<ItinViewReceiptViewModel> interfaceC83974a3, InterfaceC83974a<ItinPricingRewardsSubtotalWidgetViewModel> interfaceC83974a4, InterfaceC83974a<FlightItinPricingRewardsTotalPriceWidgetViewModel> interfaceC83974a5, InterfaceC83974a<ItinPricingRewardsAdditionalInfoWidgetViewModel> interfaceC83974a6, InterfaceC83974a<ItinPricingBundleDescriptionViewModel> interfaceC83974a7, InterfaceC83974a<ItinToolbarViewModel> interfaceC83974a8, InterfaceC83974a<ItinActiveInsuranceViewModel> interfaceC83974a9) {
        return new FlightItinPricingRewardsActivityViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static FlightItinPricingRewardsActivityViewModelImpl newInstance(TripDetailsScope tripDetailsScope, FlightItinPriceSummaryWidgetViewModel flightItinPriceSummaryWidgetViewModel, ItinViewReceiptViewModel itinViewReceiptViewModel, ItinPricingRewardsSubtotalWidgetViewModel itinPricingRewardsSubtotalWidgetViewModel, FlightItinPricingRewardsTotalPriceWidgetViewModel flightItinPricingRewardsTotalPriceWidgetViewModel, ItinPricingRewardsAdditionalInfoWidgetViewModel itinPricingRewardsAdditionalInfoWidgetViewModel, ItinPricingBundleDescriptionViewModel itinPricingBundleDescriptionViewModel, ItinToolbarViewModel itinToolbarViewModel, ItinActiveInsuranceViewModel itinActiveInsuranceViewModel) {
        return new FlightItinPricingRewardsActivityViewModelImpl(tripDetailsScope, flightItinPriceSummaryWidgetViewModel, itinViewReceiptViewModel, itinPricingRewardsSubtotalWidgetViewModel, flightItinPricingRewardsTotalPriceWidgetViewModel, itinPricingRewardsAdditionalInfoWidgetViewModel, itinPricingBundleDescriptionViewModel, itinToolbarViewModel, itinActiveInsuranceViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinPricingRewardsActivityViewModelImpl get() {
        return newInstance(this.flightPricingScopeProvider.get(), this.flightItinPriceSummaryWidgetViewModelProvider.get(), this.viewReceiptViewModelProvider.get(), this.subtotalWidgetViewModelProvider.get(), this.totalPriceWidgetViewModelProvider.get(), this.additionalInfoWidgetViewModelProvider.get(), this.pricingBundleDescriptionViewModelProvider.get(), this.flightItinPricingRewardsToolbarViewModelProvider.get(), this.itinActiveInsuranceViewModelProvider.get());
    }
}
