package com.expedia.shopping.flights.search.p146vm;

import com.expedia.bookings.androidcommon.error.CoroutineNetworkErrorHandler;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expedia.shopping.flights.search.FlightSearchFragmentDependencySource;
import com.expedia.shopping.flights.search.performance.FlightLaunchKeyComponents;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightSearchFragmentViewModel_Factory implements InterfaceC86007c<FlightSearchFragmentViewModel> {
    private final InterfaceC83974a<CoroutineNetworkErrorHandler> coroutineErrorHandlerProvider;
    private final InterfaceC83974a<FlightLaunchKeyComponents> flightLaunchKeyComponentsProvider;
    private final InterfaceC83974a<FlightSearchFragmentDependencySource> flightSearchFragmentDependencySourceProvider;
    private final InterfaceC83974a<AbstractC84087k0> mainDispatcherProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<SearchFormLogHelper> searchFormLogHelperProvider;

    public FlightSearchFragmentViewModel_Factory(InterfaceC83974a<CoroutineNetworkErrorHandler> interfaceC83974a, InterfaceC83974a<FlightSearchFragmentDependencySource> interfaceC83974a2, InterfaceC83974a<SearchFormHelper> interfaceC83974a3, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a4, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a5, InterfaceC83974a<FlightLaunchKeyComponents> interfaceC83974a6, InterfaceC83974a<AbstractC84087k0> interfaceC83974a7, InterfaceC83974a<NonFatalLogger> interfaceC83974a8) {
        this.coroutineErrorHandlerProvider = interfaceC83974a;
        this.flightSearchFragmentDependencySourceProvider = interfaceC83974a2;
        this.searchFormHelperProvider = interfaceC83974a3;
        this.searchFormLogHelperProvider = interfaceC83974a4;
        this.rumTrackerProvider = interfaceC83974a5;
        this.flightLaunchKeyComponentsProvider = interfaceC83974a6;
        this.mainDispatcherProvider = interfaceC83974a7;
        this.nonFatalLoggerProvider = interfaceC83974a8;
    }

    public static FlightSearchFragmentViewModel_Factory create(InterfaceC83974a<CoroutineNetworkErrorHandler> interfaceC83974a, InterfaceC83974a<FlightSearchFragmentDependencySource> interfaceC83974a2, InterfaceC83974a<SearchFormHelper> interfaceC83974a3, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a4, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a5, InterfaceC83974a<FlightLaunchKeyComponents> interfaceC83974a6, InterfaceC83974a<AbstractC84087k0> interfaceC83974a7, InterfaceC83974a<NonFatalLogger> interfaceC83974a8) {
        return new FlightSearchFragmentViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static FlightSearchFragmentViewModel newInstance(CoroutineNetworkErrorHandler coroutineNetworkErrorHandler, FlightSearchFragmentDependencySource flightSearchFragmentDependencySource, SearchFormHelper searchFormHelper, SearchFormLogHelper searchFormLogHelper, InterfaceC72640c0 interfaceC72640c0, FlightLaunchKeyComponents flightLaunchKeyComponents, AbstractC84087k0 abstractC84087k0, NonFatalLogger nonFatalLogger) {
        return new FlightSearchFragmentViewModel(coroutineNetworkErrorHandler, flightSearchFragmentDependencySource, searchFormHelper, searchFormLogHelper, interfaceC72640c0, flightLaunchKeyComponents, abstractC84087k0, nonFatalLogger);
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchFragmentViewModel get() {
        return newInstance(this.coroutineErrorHandlerProvider.get(), this.flightSearchFragmentDependencySourceProvider.get(), this.searchFormHelperProvider.get(), this.searchFormLogHelperProvider.get(), this.rumTrackerProvider.get(), this.flightLaunchKeyComponentsProvider.get(), this.mainDispatcherProvider.get(), this.nonFatalLoggerProvider.get());
    }
}
