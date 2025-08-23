package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.FlightItinPricingRewardsAdditionalInfoWidgetViewModelImpl;
import com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoWidgetViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideFlightItinPricingRewardsAdditionalInfoWidgetViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10919xc16abafc implements InterfaceC86007c<ItinPricingRewardsAdditionalInfoWidgetViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<FlightItinPricingRewardsAdditionalInfoWidgetViewModelImpl> viewModelProvider;

    public C10919xc16abafc(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinPricingRewardsAdditionalInfoWidgetViewModelImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10919xc16abafc create(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinPricingRewardsAdditionalInfoWidgetViewModelImpl> interfaceC83974a) {
        return new C10919xc16abafc(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideFlightItinPricingRewardsAdditionalInfoWidgetViewModel$project_travelocityRelease */
    public static ItinPricingRewardsAdditionalInfoWidgetViewModel m40770xac8f93c5(ItinScreenModule itinScreenModule, FlightItinPricingRewardsAdditionalInfoWidgetViewModelImpl flightItinPricingRewardsAdditionalInfoWidgetViewModelImpl) {
        return (ItinPricingRewardsAdditionalInfoWidgetViewModel) C86010f.m270122e(itinScreenModule.m40754xac8f93c5(flightItinPricingRewardsAdditionalInfoWidgetViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinPricingRewardsAdditionalInfoWidgetViewModel get() {
        return m40770xac8f93c5(this.module, this.viewModelProvider.get());
    }
}
