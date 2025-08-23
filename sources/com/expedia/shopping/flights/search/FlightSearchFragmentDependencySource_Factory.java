package com.expedia.shopping.flights.search;

import android.location.Location;
import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.travelerselector.utils.FlightConfig;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.IoUtilsWrapper;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.data.AppDatabase;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.server.FlightRoutesRefresher;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.flights.search.FlightMultiDestSearchMapper;
import com.expedia.flights.search.IFlightsJourneyContinuationIdGraphqlRepo;
import com.expedia.flights.search.utils.FlightSearchFragmentJourneyHelper;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.shopping.flights.fragments.INavHostFragment;
import com.expedia.shopping.flights.mapper.FlightMapper;
import com.expedia.shopping.flights.search.tracking.FlightSearchTrackingDataBuilder;
import com.expedia.shopping.flights.search.tracking.FlightsSearchClickStreamTracking;
import com.expedia.shopping.flights.search.tracking.FlightsSearchTracking;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightSearchFragmentDependencySource_Factory implements InterfaceC86007c<FlightSearchFragmentDependencySource> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<AppDatabase> appDbProvider;
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<CalendarTracking> calendarTrackingProvider;
    private final InterfaceC83974a<CarnivalTracking> carnivalTrackingProvider;
    private final InterfaceC83974a<NonFatalLogger> exceptionLoggingProvider;
    private final InterfaceC83974a<Features> featureProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<FlightConfig> flightConfigProvider;
    private final InterfaceC83974a<FlightMapper> flightMapperProvider;
    private final InterfaceC83974a<FlightRoutesRefresher> flightRoutesRefresherProvider;
    private final InterfaceC83974a<FlightSearchFragmentJourneyHelper> flightSearchFragmentJourneyHelperProvider;
    private final InterfaceC83974a<FlightSearchTrackingDataBuilder> flightSearchTrackingDataBuilderProvider;
    private final InterfaceC83974a<IFlightsJourneyContinuationIdGraphqlRepo> flightsJourneyContinuationIdGraphqlRepoProvider;
    private final InterfaceC83974a<FlightsSearchClickStreamTracking> flightsSearchClickStreamTrackingProvider;
    private final InterfaceC83974a<FlightsSearchTracking> flightsSearchTrackingProvider;
    private final InterfaceC83974a<IHtmlCompat> htmlToolsProvider;
    private final InterfaceC83974a<IoUtilsWrapper> ioUtilsProvider;
    private final InterfaceC83974a<AbstractC80849q<Location>> locationObservableProvider;
    private final InterfaceC83974a<FlightMultiDestSearchMapper> multiDestSearchMapperProvider;
    private final InterfaceC83974a<INavHostFragment> navHostFragmentProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<ISuggestionV4Services> suggestionServicesProvider;
    private final InterfaceC83974a<ISuggestionV4Utils> suggestionUtilsProvider;
    private final InterfaceC83974a<UDSDatePickerFactory> udsDatePickerFactoryProvider;

    public FlightSearchFragmentDependencySource_Factory(InterfaceC83974a<INavHostFragment> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a4, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a5, InterfaceC83974a<CarnivalTracking> interfaceC83974a6, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a7, InterfaceC83974a<IFetchResources> interfaceC83974a8, InterfaceC83974a<FlightsSearchTracking> interfaceC83974a9, InterfaceC83974a<IHtmlCompat> interfaceC83974a10, InterfaceC83974a<FlightSearchTrackingDataBuilder> interfaceC83974a11, InterfaceC83974a<FlightMapper> interfaceC83974a12, InterfaceC83974a<AppDatabase> interfaceC83974a13, InterfaceC83974a<Features> interfaceC83974a14, InterfaceC83974a<IoUtilsWrapper> interfaceC83974a15, InterfaceC83974a<NonFatalLogger> interfaceC83974a16, InterfaceC83974a<FlightMultiDestSearchMapper> interfaceC83974a17, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a18, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a19, InterfaceC83974a<FlightRoutesRefresher> interfaceC83974a20, InterfaceC83974a<AppTestingStateSource> interfaceC83974a21, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a22, InterfaceC83974a<CalendarTracking> interfaceC83974a23, InterfaceC83974a<FlightConfig> interfaceC83974a24, InterfaceC83974a<IFlightsJourneyContinuationIdGraphqlRepo> interfaceC83974a25, InterfaceC83974a<FlightSearchFragmentJourneyHelper> interfaceC83974a26, InterfaceC83974a<FeatureSource> interfaceC83974a27, InterfaceC83974a<RemoteLogger> interfaceC83974a28, InterfaceC83974a<FlightsSearchClickStreamTracking> interfaceC83974a29) {
        this.navHostFragmentProvider = interfaceC83974a;
        this.abTestEvaluatorProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.suggestionServicesProvider = interfaceC83974a4;
        this.suggestionUtilsProvider = interfaceC83974a5;
        this.carnivalTrackingProvider = interfaceC83974a6;
        this.locationObservableProvider = interfaceC83974a7;
        this.fetchResourcesProvider = interfaceC83974a8;
        this.flightsSearchTrackingProvider = interfaceC83974a9;
        this.htmlToolsProvider = interfaceC83974a10;
        this.flightSearchTrackingDataBuilderProvider = interfaceC83974a11;
        this.flightMapperProvider = interfaceC83974a12;
        this.appDbProvider = interfaceC83974a13;
        this.featureProvider = interfaceC83974a14;
        this.ioUtilsProvider = interfaceC83974a15;
        this.exceptionLoggingProvider = interfaceC83974a16;
        this.multiDestSearchMapperProvider = interfaceC83974a17;
        this.sharedViewModelProvider = interfaceC83974a18;
        this.posInfoProvider = interfaceC83974a19;
        this.flightRoutesRefresherProvider = interfaceC83974a20;
        this.appTestingStateSourceProvider = interfaceC83974a21;
        this.udsDatePickerFactoryProvider = interfaceC83974a22;
        this.calendarTrackingProvider = interfaceC83974a23;
        this.flightConfigProvider = interfaceC83974a24;
        this.flightsJourneyContinuationIdGraphqlRepoProvider = interfaceC83974a25;
        this.flightSearchFragmentJourneyHelperProvider = interfaceC83974a26;
        this.featureSourceProvider = interfaceC83974a27;
        this.remoteLoggerProvider = interfaceC83974a28;
        this.flightsSearchClickStreamTrackingProvider = interfaceC83974a29;
    }

    public static FlightSearchFragmentDependencySource_Factory create(InterfaceC83974a<INavHostFragment> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a4, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a5, InterfaceC83974a<CarnivalTracking> interfaceC83974a6, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a7, InterfaceC83974a<IFetchResources> interfaceC83974a8, InterfaceC83974a<FlightsSearchTracking> interfaceC83974a9, InterfaceC83974a<IHtmlCompat> interfaceC83974a10, InterfaceC83974a<FlightSearchTrackingDataBuilder> interfaceC83974a11, InterfaceC83974a<FlightMapper> interfaceC83974a12, InterfaceC83974a<AppDatabase> interfaceC83974a13, InterfaceC83974a<Features> interfaceC83974a14, InterfaceC83974a<IoUtilsWrapper> interfaceC83974a15, InterfaceC83974a<NonFatalLogger> interfaceC83974a16, InterfaceC83974a<FlightMultiDestSearchMapper> interfaceC83974a17, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a18, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a19, InterfaceC83974a<FlightRoutesRefresher> interfaceC83974a20, InterfaceC83974a<AppTestingStateSource> interfaceC83974a21, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a22, InterfaceC83974a<CalendarTracking> interfaceC83974a23, InterfaceC83974a<FlightConfig> interfaceC83974a24, InterfaceC83974a<IFlightsJourneyContinuationIdGraphqlRepo> interfaceC83974a25, InterfaceC83974a<FlightSearchFragmentJourneyHelper> interfaceC83974a26, InterfaceC83974a<FeatureSource> interfaceC83974a27, InterfaceC83974a<RemoteLogger> interfaceC83974a28, InterfaceC83974a<FlightsSearchClickStreamTracking> interfaceC83974a29) {
        return new FlightSearchFragmentDependencySource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29);
    }

    public static FlightSearchFragmentDependencySource newInstance(INavHostFragment iNavHostFragment, ABTestEvaluator aBTestEvaluator, StringSource stringSource, ISuggestionV4Services iSuggestionV4Services, ISuggestionV4Utils iSuggestionV4Utils, CarnivalTracking carnivalTracking, AbstractC80849q<Location> abstractC80849q, IFetchResources iFetchResources, FlightsSearchTracking flightsSearchTracking, IHtmlCompat iHtmlCompat, FlightSearchTrackingDataBuilder flightSearchTrackingDataBuilder, FlightMapper flightMapper, AppDatabase appDatabase, Features features, IoUtilsWrapper ioUtilsWrapper, NonFatalLogger nonFatalLogger, FlightMultiDestSearchMapper flightMultiDestSearchMapper, FlightsSharedViewModel flightsSharedViewModel, IPOSInfoProvider iPOSInfoProvider, FlightRoutesRefresher flightRoutesRefresher, AppTestingStateSource appTestingStateSource, UDSDatePickerFactory uDSDatePickerFactory, CalendarTracking calendarTracking, FlightConfig flightConfig, IFlightsJourneyContinuationIdGraphqlRepo iFlightsJourneyContinuationIdGraphqlRepo, FlightSearchFragmentJourneyHelper flightSearchFragmentJourneyHelper, FeatureSource featureSource, RemoteLogger remoteLogger, FlightsSearchClickStreamTracking flightsSearchClickStreamTracking) {
        return new FlightSearchFragmentDependencySource(iNavHostFragment, aBTestEvaluator, stringSource, iSuggestionV4Services, iSuggestionV4Utils, carnivalTracking, abstractC80849q, iFetchResources, flightsSearchTracking, iHtmlCompat, flightSearchTrackingDataBuilder, flightMapper, appDatabase, features, ioUtilsWrapper, nonFatalLogger, flightMultiDestSearchMapper, flightsSharedViewModel, iPOSInfoProvider, flightRoutesRefresher, appTestingStateSource, uDSDatePickerFactory, calendarTracking, flightConfig, iFlightsJourneyContinuationIdGraphqlRepo, flightSearchFragmentJourneyHelper, featureSource, remoteLogger, flightsSearchClickStreamTracking);
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchFragmentDependencySource get() {
        return newInstance(this.navHostFragmentProvider.get(), this.abTestEvaluatorProvider.get(), this.stringSourceProvider.get(), this.suggestionServicesProvider.get(), this.suggestionUtilsProvider.get(), this.carnivalTrackingProvider.get(), this.locationObservableProvider.get(), this.fetchResourcesProvider.get(), this.flightsSearchTrackingProvider.get(), this.htmlToolsProvider.get(), this.flightSearchTrackingDataBuilderProvider.get(), this.flightMapperProvider.get(), this.appDbProvider.get(), this.featureProvider.get(), this.ioUtilsProvider.get(), this.exceptionLoggingProvider.get(), this.multiDestSearchMapperProvider.get(), this.sharedViewModelProvider.get(), this.posInfoProvider.get(), this.flightRoutesRefresherProvider.get(), this.appTestingStateSourceProvider.get(), this.udsDatePickerFactoryProvider.get(), this.calendarTrackingProvider.get(), this.flightConfigProvider.get(), this.flightsJourneyContinuationIdGraphqlRepoProvider.get(), this.flightSearchFragmentJourneyHelperProvider.get(), this.featureSourceProvider.get(), this.remoteLoggerProvider.get(), this.flightsSearchClickStreamTrackingProvider.get());
    }
}
