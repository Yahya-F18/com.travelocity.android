package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.flight.pricingRewards.totalPrice.FlightItinPricingRewardsTotalPriceWidgetViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.totalPrice.FlightItinPricingRewardsTotalPriceWidgetViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideFlightItinPricingRewardsTotalPriceWidgetViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10922xa6a0a0c implements InterfaceC86007c<FlightItinPricingRewardsTotalPriceWidgetViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<FlightItinPricingRewardsTotalPriceWidgetViewModelImpl> viewModelProvider;

    public C10922xa6a0a0c(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinPricingRewardsTotalPriceWidgetViewModelImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10922xa6a0a0c create(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinPricingRewardsTotalPriceWidgetViewModelImpl> interfaceC83974a) {
        return new C10922xa6a0a0c(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideFlightItinPricingRewardsTotalPriceWidgetViewModel$project_travelocityRelease */
    public static FlightItinPricingRewardsTotalPriceWidgetViewModel m40773x44a47a35(ItinScreenModule itinScreenModule, FlightItinPricingRewardsTotalPriceWidgetViewModelImpl flightItinPricingRewardsTotalPriceWidgetViewModelImpl) {
        return (FlightItinPricingRewardsTotalPriceWidgetViewModel) C86010f.m270122e(itinScreenModule.m40757x44a47a35(flightItinPricingRewardsTotalPriceWidgetViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinPricingRewardsTotalPriceWidgetViewModel get() {
        return m40773x44a47a35(this.module, this.viewModelProvider.get());
    }
}
