package com.expedia.flights.results.flexSearch.presentation.viewmodel;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.results.common.presentation.tracking.FlightsTrackingHelper;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchV2UseCase;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsFlexSearchV2ViewModel_Factory implements InterfaceC86007c<FlightsFlexSearchV2ViewModel> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<FlightsFlexSearchV2UseCase> flexGridUseCaseProvider;
    private final InterfaceC83974a<FlightsTrackingHelper> flightsTrackingHelperProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public FlightsFlexSearchV2ViewModel_Factory(InterfaceC83974a<FlightsFlexSearchV2UseCase> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a4, InterfaceC83974a<FlightsTrackingHelper> interfaceC83974a5) {
        this.flexGridUseCaseProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
        this.sharedViewModelProvider = interfaceC83974a4;
        this.flightsTrackingHelperProvider = interfaceC83974a5;
    }

    public static FlightsFlexSearchV2ViewModel_Factory create(InterfaceC83974a<FlightsFlexSearchV2UseCase> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a4, InterfaceC83974a<FlightsTrackingHelper> interfaceC83974a5) {
        return new FlightsFlexSearchV2ViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static FlightsFlexSearchV2ViewModel newInstance(FlightsFlexSearchV2UseCase flightsFlexSearchV2UseCase, TnLEvaluator tnLEvaluator, BexApiContextInputProvider bexApiContextInputProvider, FlightsSharedViewModel flightsSharedViewModel, FlightsTrackingHelper flightsTrackingHelper) {
        return new FlightsFlexSearchV2ViewModel(flightsFlexSearchV2UseCase, tnLEvaluator, bexApiContextInputProvider, flightsSharedViewModel, flightsTrackingHelper);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsFlexSearchV2ViewModel get() {
        return newInstance(this.flexGridUseCaseProvider.get(), this.tnLEvaluatorProvider.get(), this.contextInputProvider.get(), this.sharedViewModelProvider.get(), this.flightsTrackingHelperProvider.get());
    }
}
