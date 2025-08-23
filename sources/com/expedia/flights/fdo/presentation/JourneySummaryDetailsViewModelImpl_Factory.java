package com.expedia.flights.fdo.presentation;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.fdo.domain.JourneySummaryDetailUseCase;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class JourneySummaryDetailsViewModelImpl_Factory implements InterfaceC86007c<JourneySummaryDetailsViewModelImpl> {
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;
    private final InterfaceC83974a<JourneySummaryDetailUseCase> journeySummaryDetailUseCaseProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public JourneySummaryDetailsViewModelImpl_Factory(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<JourneySummaryDetailUseCase> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.flightsSharedViewModelProvider = interfaceC83974a;
        this.journeySummaryDetailUseCaseProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static JourneySummaryDetailsViewModelImpl_Factory create(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<JourneySummaryDetailUseCase> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new JourneySummaryDetailsViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static JourneySummaryDetailsViewModelImpl newInstance(FlightsSharedViewModel flightsSharedViewModel, JourneySummaryDetailUseCase journeySummaryDetailUseCase, StringSource stringSource, TnLEvaluator tnLEvaluator) {
        return new JourneySummaryDetailsViewModelImpl(flightsSharedViewModel, journeySummaryDetailUseCase, stringSource, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public JourneySummaryDetailsViewModelImpl get() {
        return newInstance(this.flightsSharedViewModelProvider.get(), this.journeySummaryDetailUseCaseProvider.get(), this.stringSourceProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
