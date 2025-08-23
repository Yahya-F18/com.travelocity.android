package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.flight.pricingRewards.subtotal.FlightItinPricingRewardsSubtotalWidgetViewModelImpl;
import com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidgetViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideFlightItinPricingRewardsSubtotalWidgetViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10920xaa3ae14d implements InterfaceC86007c<ItinPricingRewardsSubtotalWidgetViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<FlightItinPricingRewardsSubtotalWidgetViewModelImpl> viewModelProvider;

    public C10920xaa3ae14d(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinPricingRewardsSubtotalWidgetViewModelImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10920xaa3ae14d create(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinPricingRewardsSubtotalWidgetViewModelImpl> interfaceC83974a) {
        return new C10920xaa3ae14d(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideFlightItinPricingRewardsSubtotalWidgetViewModel$project_travelocityRelease */
    public static ItinPricingRewardsSubtotalWidgetViewModel m40771x685233d4(ItinScreenModule itinScreenModule, FlightItinPricingRewardsSubtotalWidgetViewModelImpl flightItinPricingRewardsSubtotalWidgetViewModelImpl) {
        return (ItinPricingRewardsSubtotalWidgetViewModel) C86010f.m270122e(itinScreenModule.m40755x685233d4(flightItinPricingRewardsSubtotalWidgetViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinPricingRewardsSubtotalWidgetViewModel get() {
        return m40771x685233d4(this.module, this.viewModelProvider.get());
    }
}
