package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidgetViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidgetViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideFlightItinPriceSummaryWidgetViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10916x6fdc5bb2 implements InterfaceC86007c<FlightItinPriceSummaryWidgetViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<FlightItinPriceSummaryWidgetViewModelImpl> viewModelProvider;

    public C10916x6fdc5bb2(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinPriceSummaryWidgetViewModelImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10916x6fdc5bb2 create(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinPriceSummaryWidgetViewModelImpl> interfaceC83974a) {
        return new C10916x6fdc5bb2(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideFlightItinPriceSummaryWidgetViewModel$project_travelocityRelease */
    public static FlightItinPriceSummaryWidgetViewModel m40767xb479c1cf(ItinScreenModule itinScreenModule, FlightItinPriceSummaryWidgetViewModelImpl flightItinPriceSummaryWidgetViewModelImpl) {
        return (FlightItinPriceSummaryWidgetViewModel) C86010f.m270122e(itinScreenModule.m40751xb479c1cf(flightItinPriceSummaryWidgetViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinPriceSummaryWidgetViewModel get() {
        return m40767xb479c1cf(this.module, this.viewModelProvider.get());
    }
}
