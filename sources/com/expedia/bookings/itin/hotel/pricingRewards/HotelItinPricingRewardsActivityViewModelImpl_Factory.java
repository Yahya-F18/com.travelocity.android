package com.expedia.bookings.itin.hotel.pricingRewards;

import com.expedia.bookings.itin.common.cancelledmessage.CancelledMessageWidgetViewModel;
import com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceViewModel;
import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleDescriptionViewModel;
import com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel;
import com.expedia.bookings.itin.scopes.TripDetailsScope;
import com.expedia.bookings.itin.utils.ItinScreenNameSetter;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelItinPricingRewardsActivityViewModelImpl_Factory implements InterfaceC86007c<HotelItinPricingRewardsActivityViewModelImpl> {
    private final InterfaceC83974a<CancelledMessageWidgetViewModel> cancelledMessageWidgetViewModelProvider;
    private final InterfaceC83974a<IHotelItinPricingSummaryViewModel> hotelItinPriceSummaryWidgetViewModelProvider;
    private final InterfaceC83974a<ItinPricingBundleDescriptionViewModel> hotelItinPricingBundleDescriptionViewModelProvider;
    private final InterfaceC83974a<TripDetailsScope> hotelPricingScopeProvider;
    private final InterfaceC83974a<ItinViewReceiptViewModel> hotelViewReceiptViewModelProvider;
    private final InterfaceC83974a<ItinActiveInsuranceViewModel> itinActiveInsuranceViewModelProvider;
    private final InterfaceC83974a<ItinScreenNameSetter> itinScreenNameSetterProvider;

    public HotelItinPricingRewardsActivityViewModelImpl_Factory(InterfaceC83974a<TripDetailsScope> interfaceC83974a, InterfaceC83974a<ItinPricingBundleDescriptionViewModel> interfaceC83974a2, InterfaceC83974a<ItinViewReceiptViewModel> interfaceC83974a3, InterfaceC83974a<ItinActiveInsuranceViewModel> interfaceC83974a4, InterfaceC83974a<IHotelItinPricingSummaryViewModel> interfaceC83974a5, InterfaceC83974a<CancelledMessageWidgetViewModel> interfaceC83974a6, InterfaceC83974a<ItinScreenNameSetter> interfaceC83974a7) {
        this.hotelPricingScopeProvider = interfaceC83974a;
        this.hotelItinPricingBundleDescriptionViewModelProvider = interfaceC83974a2;
        this.hotelViewReceiptViewModelProvider = interfaceC83974a3;
        this.itinActiveInsuranceViewModelProvider = interfaceC83974a4;
        this.hotelItinPriceSummaryWidgetViewModelProvider = interfaceC83974a5;
        this.cancelledMessageWidgetViewModelProvider = interfaceC83974a6;
        this.itinScreenNameSetterProvider = interfaceC83974a7;
    }

    public static HotelItinPricingRewardsActivityViewModelImpl_Factory create(InterfaceC83974a<TripDetailsScope> interfaceC83974a, InterfaceC83974a<ItinPricingBundleDescriptionViewModel> interfaceC83974a2, InterfaceC83974a<ItinViewReceiptViewModel> interfaceC83974a3, InterfaceC83974a<ItinActiveInsuranceViewModel> interfaceC83974a4, InterfaceC83974a<IHotelItinPricingSummaryViewModel> interfaceC83974a5, InterfaceC83974a<CancelledMessageWidgetViewModel> interfaceC83974a6, InterfaceC83974a<ItinScreenNameSetter> interfaceC83974a7) {
        return new HotelItinPricingRewardsActivityViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static HotelItinPricingRewardsActivityViewModelImpl newInstance(TripDetailsScope tripDetailsScope, ItinPricingBundleDescriptionViewModel itinPricingBundleDescriptionViewModel, ItinViewReceiptViewModel itinViewReceiptViewModel, ItinActiveInsuranceViewModel itinActiveInsuranceViewModel, IHotelItinPricingSummaryViewModel iHotelItinPricingSummaryViewModel, CancelledMessageWidgetViewModel cancelledMessageWidgetViewModel, ItinScreenNameSetter itinScreenNameSetter) {
        return new HotelItinPricingRewardsActivityViewModelImpl(tripDetailsScope, itinPricingBundleDescriptionViewModel, itinViewReceiptViewModel, itinActiveInsuranceViewModel, iHotelItinPricingSummaryViewModel, cancelledMessageWidgetViewModel, itinScreenNameSetter);
    }

    @Override // xt3.InterfaceC83974a
    public HotelItinPricingRewardsActivityViewModelImpl get() {
        return newInstance(this.hotelPricingScopeProvider.get(), this.hotelItinPricingBundleDescriptionViewModelProvider.get(), this.hotelViewReceiptViewModelProvider.get(), this.itinActiveInsuranceViewModelProvider.get(), this.hotelItinPriceSummaryWidgetViewModelProvider.get(), this.cancelledMessageWidgetViewModelProvider.get(), this.itinScreenNameSetterProvider.get());
    }
}
