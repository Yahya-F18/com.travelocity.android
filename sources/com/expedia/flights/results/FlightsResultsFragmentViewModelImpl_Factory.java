package com.expedia.flights.results;

import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchUseCase;
import com.expedia.flights.search.utils.DurationRecorder;
import com.expedia.flights.shared.ToolbarDataProvider;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.statemanagers.ResultsErrorHandler;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expedia.flights.shared.tracking.MergeTraces;
import java.util.Map;
import mr3.InterfaceC53109a;
import tj0.InterfaceC72640c0;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultsFragmentViewModelImpl_Factory implements InterfaceC86007c<FlightsResultsFragmentViewModelImpl> {
    private final InterfaceC83974a<AccessibilityProvider> accessibilityProvider;
    private final InterfaceC83974a<NamedDrawableFinder> drawableFinderProvider;
    private final InterfaceC83974a<DurationRecorder> durationRecorderProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsDataProvider;
    private final InterfaceC83974a<FlightsFlexSearchUseCase> flightsFlexSearchUseCaseProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;
    private final InterfaceC83974a<StepIndicatorResponseAdapter> flightsStepIndicatorAdapterProvider;
    private final InterfaceC83974a<C78332b<Boolean>> floatingLoaderProvider;
    private final InterfaceC83974a<IHtmlCompat> htmlCompatProvider;
    private final InterfaceC83974a<MergeTraces> mergeTracesProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<FlightsPageIdentityProvider> pageIdentityProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<ResultsErrorHandler> resultsErrorHandlerProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<FlightResultsShareDataSource> shareDataSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<ToolbarDataProvider> toolbarDataProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public FlightsResultsFragmentViewModelImpl_Factory(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<PageUsableData> interfaceC83974a3, InterfaceC83974a<IHtmlCompat> interfaceC83974a4, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a5, InterfaceC83974a<AccessibilityProvider> interfaceC83974a6, InterfaceC83974a<ResultsErrorHandler> interfaceC83974a7, InterfaceC83974a<ToolbarDataProvider> interfaceC83974a8, InterfaceC83974a<MergeTraces> interfaceC83974a9, InterfaceC83974a<StepIndicatorResponseAdapter> interfaceC83974a10, InterfaceC83974a<C78332b<Boolean>> interfaceC83974a11, InterfaceC83974a<NonFatalLogger> interfaceC83974a12, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a13, InterfaceC83974a<RemoteLogger> interfaceC83974a14, InterfaceC83974a<TnLEvaluator> interfaceC83974a15, InterfaceC83974a<DurationRecorder> interfaceC83974a16, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a17, InterfaceC83974a<FlightsFlexSearchUseCase> interfaceC83974a18, InterfaceC83974a<FlightResultsShareDataSource> interfaceC83974a19, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a20, InterfaceC83974a<UserState> interfaceC83974a21, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a22) {
        this.flightsSharedViewModelProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.pageUsableDataProvider = interfaceC83974a3;
        this.htmlCompatProvider = interfaceC83974a4;
        this.drawableFinderProvider = interfaceC83974a5;
        this.accessibilityProvider = interfaceC83974a6;
        this.resultsErrorHandlerProvider = interfaceC83974a7;
        this.toolbarDataProvider = interfaceC83974a8;
        this.mergeTracesProvider = interfaceC83974a9;
        this.flightsStepIndicatorAdapterProvider = interfaceC83974a10;
        this.floatingLoaderProvider = interfaceC83974a11;
        this.nonFatalLoggerProvider = interfaceC83974a12;
        this.pageIdentityProvider = interfaceC83974a13;
        this.remoteLoggerProvider = interfaceC83974a14;
        this.tnLEvaluatorProvider = interfaceC83974a15;
        this.durationRecorderProvider = interfaceC83974a16;
        this.userLoginStateChangeListenerProvider = interfaceC83974a17;
        this.flightsFlexSearchUseCaseProvider = interfaceC83974a18;
        this.shareDataSourceProvider = interfaceC83974a19;
        this.rumTrackerProvider = interfaceC83974a20;
        this.userStateProvider = interfaceC83974a21;
        this.extensionsDataProvider = interfaceC83974a22;
    }

    public static FlightsResultsFragmentViewModelImpl_Factory create(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<PageUsableData> interfaceC83974a3, InterfaceC83974a<IHtmlCompat> interfaceC83974a4, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a5, InterfaceC83974a<AccessibilityProvider> interfaceC83974a6, InterfaceC83974a<ResultsErrorHandler> interfaceC83974a7, InterfaceC83974a<ToolbarDataProvider> interfaceC83974a8, InterfaceC83974a<MergeTraces> interfaceC83974a9, InterfaceC83974a<StepIndicatorResponseAdapter> interfaceC83974a10, InterfaceC83974a<C78332b<Boolean>> interfaceC83974a11, InterfaceC83974a<NonFatalLogger> interfaceC83974a12, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a13, InterfaceC83974a<RemoteLogger> interfaceC83974a14, InterfaceC83974a<TnLEvaluator> interfaceC83974a15, InterfaceC83974a<DurationRecorder> interfaceC83974a16, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a17, InterfaceC83974a<FlightsFlexSearchUseCase> interfaceC83974a18, InterfaceC83974a<FlightResultsShareDataSource> interfaceC83974a19, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a20, InterfaceC83974a<UserState> interfaceC83974a21, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a22) {
        return new FlightsResultsFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22);
    }

    public static FlightsResultsFragmentViewModelImpl newInstance(FlightsSharedViewModel flightsSharedViewModel, StringSource stringSource, PageUsableData pageUsableData, IHtmlCompat iHtmlCompat, NamedDrawableFinder namedDrawableFinder, AccessibilityProvider accessibilityProvider, ResultsErrorHandler resultsErrorHandler, ToolbarDataProvider toolbarDataProvider, MergeTraces mergeTraces, StepIndicatorResponseAdapter stepIndicatorResponseAdapter, C78332b<Boolean> c78332b, NonFatalLogger nonFatalLogger, FlightsPageIdentityProvider flightsPageIdentityProvider, RemoteLogger remoteLogger, TnLEvaluator tnLEvaluator, InterfaceC53109a<DurationRecorder> interfaceC53109a, UserLoginStateChangeListener userLoginStateChangeListener, FlightsFlexSearchUseCase flightsFlexSearchUseCase, FlightResultsShareDataSource flightResultsShareDataSource, InterfaceC72640c0 interfaceC72640c0, UserState userState, Map<Component, Map<String, Object>> map) {
        return new FlightsResultsFragmentViewModelImpl(flightsSharedViewModel, stringSource, pageUsableData, iHtmlCompat, namedDrawableFinder, accessibilityProvider, resultsErrorHandler, toolbarDataProvider, mergeTraces, stepIndicatorResponseAdapter, c78332b, nonFatalLogger, flightsPageIdentityProvider, remoteLogger, tnLEvaluator, interfaceC53109a, userLoginStateChangeListener, flightsFlexSearchUseCase, flightResultsShareDataSource, interfaceC72640c0, userState, map);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsResultsFragmentViewModelImpl get() {
        return newInstance(this.flightsSharedViewModelProvider.get(), this.stringSourceProvider.get(), this.pageUsableDataProvider.get(), this.htmlCompatProvider.get(), this.drawableFinderProvider.get(), this.accessibilityProvider.get(), this.resultsErrorHandlerProvider.get(), this.toolbarDataProvider.get(), this.mergeTracesProvider.get(), this.flightsStepIndicatorAdapterProvider.get(), this.floatingLoaderProvider.get(), this.nonFatalLoggerProvider.get(), this.pageIdentityProvider.get(), this.remoteLoggerProvider.get(), this.tnLEvaluatorProvider.get(), C86006b.m270108a(this.durationRecorderProvider), this.userLoginStateChangeListenerProvider.get(), this.flightsFlexSearchUseCaseProvider.get(), this.shareDataSourceProvider.get(), this.rumTrackerProvider.get(), this.userStateProvider.get(), this.extensionsDataProvider.get());
    }
}
