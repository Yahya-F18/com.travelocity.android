package com.expedia.flights.results.dagger;

import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilder;
import com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideDetailsAndFaresResultsVMFactory implements InterfaceC86007c<DetailsAndFaresResultsVM> {
    private final InterfaceC83974a<CodeShareFlightsSearchUseCase> codeShareFlightsSearchUseCaseProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;
    private final InterfaceC83974a<NonFatalLogger> loggerProvider;
    private final FlightsResultModule module;
    private final InterfaceC83974a<SearchQueryParamsBuilder> searchQueryBuilderProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public FlightsResultModule_ProvideDetailsAndFaresResultsVMFactory(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<CodeShareFlightsSearchUseCase> interfaceC83974a3, InterfaceC83974a<SearchQueryParamsBuilder> interfaceC83974a4, InterfaceC83974a<NonFatalLogger> interfaceC83974a5) {
        this.module = flightsResultModule;
        this.flightsSharedViewModelProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.codeShareFlightsSearchUseCaseProvider = interfaceC83974a3;
        this.searchQueryBuilderProvider = interfaceC83974a4;
        this.loggerProvider = interfaceC83974a5;
    }

    public static FlightsResultModule_ProvideDetailsAndFaresResultsVMFactory create(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<CodeShareFlightsSearchUseCase> interfaceC83974a3, InterfaceC83974a<SearchQueryParamsBuilder> interfaceC83974a4, InterfaceC83974a<NonFatalLogger> interfaceC83974a5) {
        return new FlightsResultModule_ProvideDetailsAndFaresResultsVMFactory(flightsResultModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static DetailsAndFaresResultsVM provideDetailsAndFaresResultsVM(FlightsResultModule flightsResultModule, FlightsSharedViewModel flightsSharedViewModel, TnLEvaluator tnLEvaluator, CodeShareFlightsSearchUseCase codeShareFlightsSearchUseCase, SearchQueryParamsBuilder searchQueryParamsBuilder, NonFatalLogger nonFatalLogger) {
        return (DetailsAndFaresResultsVM) C86010f.m270122e(flightsResultModule.provideDetailsAndFaresResultsVM(flightsSharedViewModel, tnLEvaluator, codeShareFlightsSearchUseCase, searchQueryParamsBuilder, nonFatalLogger));
    }

    @Override // xt3.InterfaceC83974a
    public DetailsAndFaresResultsVM get() {
        return provideDetailsAndFaresResultsVM(this.module, this.flightsSharedViewModelProvider.get(), this.tnLEvaluatorProvider.get(), this.codeShareFlightsSearchUseCaseProvider.get(), this.searchQueryBuilderProvider.get(), this.loggerProvider.get());
    }
}
