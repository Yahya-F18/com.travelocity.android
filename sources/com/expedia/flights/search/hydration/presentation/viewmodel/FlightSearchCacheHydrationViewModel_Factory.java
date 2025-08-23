package com.expedia.flights.search.hydration.presentation.viewmodel;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.search.hydration.domain.useCases.HydrateCacheUseCase;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightSearchCacheHydrationViewModel_Factory implements InterfaceC86007c<FlightSearchCacheHydrationViewModel> {
    private final InterfaceC83974a<BexApiContextInputProvider> bexApiContextInputProvider;
    private final InterfaceC83974a<HydrateCacheUseCase> hydrateCacheUseCaseProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public FlightSearchCacheHydrationViewModel_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<RemoteLogger> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3, InterfaceC83974a<HydrateCacheUseCase> interfaceC83974a4) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.remoteLoggerProvider = interfaceC83974a2;
        this.bexApiContextInputProvider = interfaceC83974a3;
        this.hydrateCacheUseCaseProvider = interfaceC83974a4;
    }

    public static FlightSearchCacheHydrationViewModel_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<RemoteLogger> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3, InterfaceC83974a<HydrateCacheUseCase> interfaceC83974a4) {
        return new FlightSearchCacheHydrationViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static FlightSearchCacheHydrationViewModel newInstance(TnLEvaluator tnLEvaluator, RemoteLogger remoteLogger, BexApiContextInputProvider bexApiContextInputProvider, HydrateCacheUseCase hydrateCacheUseCase) {
        return new FlightSearchCacheHydrationViewModel(tnLEvaluator, remoteLogger, bexApiContextInputProvider, hydrateCacheUseCase);
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchCacheHydrationViewModel get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.remoteLoggerProvider.get(), this.bexApiContextInputProvider.get(), this.hydrateCacheUseCaseProvider.get());
    }
}
