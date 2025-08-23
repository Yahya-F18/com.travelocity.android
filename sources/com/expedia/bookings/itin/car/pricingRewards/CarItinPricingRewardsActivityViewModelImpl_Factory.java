package com.expedia.bookings.itin.car.pricingRewards;

import com.expedia.bookings.itin.common.cancelledmessage.CancelledMessageWidgetViewModel;
import com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel;
import com.expedia.bookings.itin.scopes.TripDetailsScope;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarItinPricingRewardsActivityViewModelImpl_Factory implements InterfaceC86007c<CarItinPricingRewardsActivityViewModelImpl> {
    private final InterfaceC83974a<CancelledMessageWidgetViewModel> carItinCancelledMessageWidgetViewModelProvider;
    private final InterfaceC83974a<CarItinPricingSummaryViewModel> carItinPriceSummaryWidgetViewModelProvider;
    private final InterfaceC83974a<ItinToolbarViewModel> carItinPricingRewardsToolbarViewModelProvider;
    private final InterfaceC83974a<TripDetailsScope> carPricingScopeProvider;

    public CarItinPricingRewardsActivityViewModelImpl_Factory(InterfaceC83974a<TripDetailsScope> interfaceC83974a, InterfaceC83974a<CarItinPricingSummaryViewModel> interfaceC83974a2, InterfaceC83974a<ItinToolbarViewModel> interfaceC83974a3, InterfaceC83974a<CancelledMessageWidgetViewModel> interfaceC83974a4) {
        this.carPricingScopeProvider = interfaceC83974a;
        this.carItinPriceSummaryWidgetViewModelProvider = interfaceC83974a2;
        this.carItinPricingRewardsToolbarViewModelProvider = interfaceC83974a3;
        this.carItinCancelledMessageWidgetViewModelProvider = interfaceC83974a4;
    }

    public static CarItinPricingRewardsActivityViewModelImpl_Factory create(InterfaceC83974a<TripDetailsScope> interfaceC83974a, InterfaceC83974a<CarItinPricingSummaryViewModel> interfaceC83974a2, InterfaceC83974a<ItinToolbarViewModel> interfaceC83974a3, InterfaceC83974a<CancelledMessageWidgetViewModel> interfaceC83974a4) {
        return new CarItinPricingRewardsActivityViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static CarItinPricingRewardsActivityViewModelImpl newInstance(TripDetailsScope tripDetailsScope, CarItinPricingSummaryViewModel carItinPricingSummaryViewModel, ItinToolbarViewModel itinToolbarViewModel, CancelledMessageWidgetViewModel cancelledMessageWidgetViewModel) {
        return new CarItinPricingRewardsActivityViewModelImpl(tripDetailsScope, carItinPricingSummaryViewModel, itinToolbarViewModel, cancelledMessageWidgetViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public CarItinPricingRewardsActivityViewModelImpl get() {
        return newInstance(this.carPricingScopeProvider.get(), this.carItinPriceSummaryWidgetViewModelProvider.get(), this.carItinPricingRewardsToolbarViewModelProvider.get(), this.carItinCancelledMessageWidgetViewModelProvider.get());
    }
}
