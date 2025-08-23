package com.expedia.flights.results.priceInsights.presentation.viewmodel;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.results.common.presentation.tracking.FlightsTrackingHelper;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PriceInsightsViewModel_Factory implements InterfaceC86007c<PriceInsightsViewModel> {
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<FlightsTrackingHelper> flightsTrackingHelperProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PriceInsightsViewModel_Factory(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<FlightsTrackingHelper> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a4, InterfaceC83974a<Tracker> interfaceC83974a5) {
        this.sharedViewModelProvider = interfaceC83974a;
        this.flightsTrackingHelperProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
        this.contextInputProvider = interfaceC83974a4;
        this.clickstreamTrackerProvider = interfaceC83974a5;
    }

    public static PriceInsightsViewModel_Factory create(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<FlightsTrackingHelper> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a4, InterfaceC83974a<Tracker> interfaceC83974a5) {
        return new PriceInsightsViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static PriceInsightsViewModel newInstance(FlightsSharedViewModel flightsSharedViewModel, FlightsTrackingHelper flightsTrackingHelper, TnLEvaluator tnLEvaluator, BexApiContextInputProvider bexApiContextInputProvider, Tracker tracker) {
        return new PriceInsightsViewModel(flightsSharedViewModel, flightsTrackingHelper, tnLEvaluator, bexApiContextInputProvider, tracker);
    }

    @Override // xt3.InterfaceC83974a
    public PriceInsightsViewModel get() {
        return newInstance(this.sharedViewModelProvider.get(), this.flightsTrackingHelperProvider.get(), this.tnLEvaluatorProvider.get(), this.contextInputProvider.get(), this.clickstreamTrackerProvider.get());
    }
}
