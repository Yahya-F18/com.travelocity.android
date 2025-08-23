package com.expedia.flights.results.detailsAndFares;

import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilder;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DetailsAndFaresResultsVM_Factory implements InterfaceC86007c<DetailsAndFaresResultsVM> {
    private final InterfaceC83974a<CodeShareFlightsSearchUseCase> codeShareFlightsSearchUseCaseProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;
    private final InterfaceC83974a<NonFatalLogger> loggerProvider;
    private final InterfaceC83974a<SearchQueryParamsBuilder> searchQueryParamsBuilderProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public DetailsAndFaresResultsVM_Factory(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<CodeShareFlightsSearchUseCase> interfaceC83974a3, InterfaceC83974a<SearchQueryParamsBuilder> interfaceC83974a4, InterfaceC83974a<NonFatalLogger> interfaceC83974a5) {
        this.flightsSharedViewModelProvider = interfaceC83974a;
        this.tnlEvaluatorProvider = interfaceC83974a2;
        this.codeShareFlightsSearchUseCaseProvider = interfaceC83974a3;
        this.searchQueryParamsBuilderProvider = interfaceC83974a4;
        this.loggerProvider = interfaceC83974a5;
    }

    public static DetailsAndFaresResultsVM_Factory create(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<CodeShareFlightsSearchUseCase> interfaceC83974a3, InterfaceC83974a<SearchQueryParamsBuilder> interfaceC83974a4, InterfaceC83974a<NonFatalLogger> interfaceC83974a5) {
        return new DetailsAndFaresResultsVM_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static DetailsAndFaresResultsVM newInstance(FlightsSharedViewModel flightsSharedViewModel, TnLEvaluator tnLEvaluator, CodeShareFlightsSearchUseCase codeShareFlightsSearchUseCase, SearchQueryParamsBuilder searchQueryParamsBuilder, NonFatalLogger nonFatalLogger) {
        return new DetailsAndFaresResultsVM(flightsSharedViewModel, tnLEvaluator, codeShareFlightsSearchUseCase, searchQueryParamsBuilder, nonFatalLogger);
    }

    @Override // xt3.InterfaceC83974a
    public DetailsAndFaresResultsVM get() {
        return newInstance(this.flightsSharedViewModelProvider.get(), this.tnlEvaluatorProvider.get(), this.codeShareFlightsSearchUseCaseProvider.get(), this.searchQueryParamsBuilderProvider.get(), this.loggerProvider.get());
    }
}
