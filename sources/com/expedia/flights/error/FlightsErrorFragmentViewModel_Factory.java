package com.expedia.flights.error;

import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.flights.error.tracking.FlightsErrorTracking;
import com.expedia.flights.shared.ToolbarDataProvider;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.statemanagers.ErrorHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsErrorFragmentViewModel_Factory implements InterfaceC86007c<FlightsErrorFragmentViewModel> {
    private final InterfaceC83974a<ErrorHandler> errorHandlerProvider;
    private final InterfaceC83974a<FlightsErrorTracking> errorTrackingProvider;
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<ToolbarDataProvider> toolbarDataProvider;

    public FlightsErrorFragmentViewModel_Factory(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<FlightsErrorTracking> interfaceC83974a4, InterfaceC83974a<ErrorHandler> interfaceC83974a5, InterfaceC83974a<ToolbarDataProvider> interfaceC83974a6, InterfaceC83974a<NonFatalLogger> interfaceC83974a7) {
        this.sharedViewModelProvider = interfaceC83974a;
        this.namedDrawableFinderProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.errorTrackingProvider = interfaceC83974a4;
        this.errorHandlerProvider = interfaceC83974a5;
        this.toolbarDataProvider = interfaceC83974a6;
        this.nonFatalLoggerProvider = interfaceC83974a7;
    }

    public static FlightsErrorFragmentViewModel_Factory create(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<FlightsErrorTracking> interfaceC83974a4, InterfaceC83974a<ErrorHandler> interfaceC83974a5, InterfaceC83974a<ToolbarDataProvider> interfaceC83974a6, InterfaceC83974a<NonFatalLogger> interfaceC83974a7) {
        return new FlightsErrorFragmentViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static FlightsErrorFragmentViewModel newInstance(FlightsSharedViewModel flightsSharedViewModel, NamedDrawableFinder namedDrawableFinder, StringSource stringSource, FlightsErrorTracking flightsErrorTracking, ErrorHandler errorHandler, ToolbarDataProvider toolbarDataProvider, NonFatalLogger nonFatalLogger) {
        return new FlightsErrorFragmentViewModel(flightsSharedViewModel, namedDrawableFinder, stringSource, flightsErrorTracking, errorHandler, toolbarDataProvider, nonFatalLogger);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsErrorFragmentViewModel get() {
        return newInstance(this.sharedViewModelProvider.get(), this.namedDrawableFinderProvider.get(), this.stringSourceProvider.get(), this.errorTrackingProvider.get(), this.errorHandlerProvider.get(), this.toolbarDataProvider.get(), this.nonFatalLoggerProvider.get());
    }
}
