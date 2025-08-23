package com.expedia.flights.search;

import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsRepository;
import com.expedia.flights.network.search.FlightSearchRepository;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilder;
import com.expedia.flights.results.trackPricesWidget.FlightTrackPricesServiceManager;
import com.expedia.flights.results.trackPricesWidget.TrackPricesUtil;
import com.expedia.flights.search.params.converter.JourneySearchCriteriaConverter;
import com.expedia.flights.shared.tracking.PageNameProvider;
import com.expedia.flights.sortAndFilter.LegSearchParams;
import com.expedia.legacy.data.FlightResultsMapper;
import com.google.gson.C19427e;
import md0.NotificationOptionalContextInput;
import vt3.C78331a;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsSearchHandlerImpl_Factory implements InterfaceC86007c<FlightsSearchHandlerImpl> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> bexApiContextInputProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<IContextInputProvider> contextInputProviderOldProvider;
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;
    private final InterfaceC83974a<FlightResultsMapper> flightResultsMapperProvider;
    private final InterfaceC83974a<FlightSearchParamsGraphQLParser> flightSearchParamsGraphQLParserProvider;
    private final InterfaceC83974a<FlightTrackPricesServiceManager> flightTrackPricesServiceManagerProvider;
    private final InterfaceC83974a<FlightsCustomerNotificationsRepository> flightsCustomerNotificationsRepositoryProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<JourneySearchCriteriaConverter> journeySearchCriteriaConverterProvider;
    private final InterfaceC83974a<LegSearchParams> legSearchParamsProvider;
    private final InterfaceC83974a<NonFatalLogger> loggingProvider;
    private final InterfaceC83974a<C78331a<NotificationOptionalContextInput>> notificationOptionalContextSubjectProvider;
    private final InterfaceC83974a<PageNameProvider> pageNameProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<SearchQueryParamsBuilder> searchQueryParamsBuilderProvider;
    private final InterfaceC83974a<FlightSearchRepository> searchRepositoryProvider;
    private final InterfaceC83974a<AbstractC80857y> singleSchedulerProvider;
    private final InterfaceC83974a<StepIndicatorRepository> stepIndicatorRepositoryProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TrackPricesUtil> trackPricesUtilProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public FlightsSearchHandlerImpl_Factory(InterfaceC83974a<FlightSearchRepository> interfaceC83974a, InterfaceC83974a<StepIndicatorRepository> interfaceC83974a2, InterfaceC83974a<FlightsCustomerNotificationsRepository> interfaceC83974a3, InterfaceC83974a<JourneySearchCriteriaConverter> interfaceC83974a4, InterfaceC83974a<IContextInputProvider> interfaceC83974a5, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a6, InterfaceC83974a<PageNameProvider> interfaceC83974a7, InterfaceC83974a<LegSearchParams> interfaceC83974a8, InterfaceC83974a<FlightTrackPricesServiceManager> interfaceC83974a9, InterfaceC83974a<TrackPricesUtil> interfaceC83974a10, InterfaceC83974a<ABTestEvaluator> interfaceC83974a11, InterfaceC83974a<TnLEvaluator> interfaceC83974a12, InterfaceC83974a<FlightSearchParamsGraphQLParser> interfaceC83974a13, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a14, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a15, InterfaceC83974a<AbstractC80857y> interfaceC83974a16, InterfaceC83974a<AbstractC84087k0> interfaceC83974a17, InterfaceC83974a<C19427e> interfaceC83974a18, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a19, InterfaceC83974a<NonFatalLogger> interfaceC83974a20, InterfaceC83974a<UserState> interfaceC83974a21, InterfaceC83974a<FlightResultsMapper> interfaceC83974a22, InterfaceC83974a<SearchQueryParamsBuilder> interfaceC83974a23) {
        this.searchRepositoryProvider = interfaceC83974a;
        this.stepIndicatorRepositoryProvider = interfaceC83974a2;
        this.flightsCustomerNotificationsRepositoryProvider = interfaceC83974a3;
        this.journeySearchCriteriaConverterProvider = interfaceC83974a4;
        this.contextInputProviderOldProvider = interfaceC83974a5;
        this.contextInputProvider = interfaceC83974a6;
        this.pageNameProvider = interfaceC83974a7;
        this.legSearchParamsProvider = interfaceC83974a8;
        this.flightTrackPricesServiceManagerProvider = interfaceC83974a9;
        this.trackPricesUtilProvider = interfaceC83974a10;
        this.abTestEvaluatorProvider = interfaceC83974a11;
        this.tnLEvaluatorProvider = interfaceC83974a12;
        this.flightSearchParamsGraphQLParserProvider = interfaceC83974a13;
        this.notificationOptionalContextSubjectProvider = interfaceC83974a14;
        this.bexApiContextInputProvider = interfaceC83974a15;
        this.singleSchedulerProvider = interfaceC83974a16;
        this.dispatcherProvider = interfaceC83974a17;
        this.gsonProvider = interfaceC83974a18;
        this.posInfoProvider = interfaceC83974a19;
        this.loggingProvider = interfaceC83974a20;
        this.userStateProvider = interfaceC83974a21;
        this.flightResultsMapperProvider = interfaceC83974a22;
        this.searchQueryParamsBuilderProvider = interfaceC83974a23;
    }

    public static FlightsSearchHandlerImpl_Factory create(InterfaceC83974a<FlightSearchRepository> interfaceC83974a, InterfaceC83974a<StepIndicatorRepository> interfaceC83974a2, InterfaceC83974a<FlightsCustomerNotificationsRepository> interfaceC83974a3, InterfaceC83974a<JourneySearchCriteriaConverter> interfaceC83974a4, InterfaceC83974a<IContextInputProvider> interfaceC83974a5, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a6, InterfaceC83974a<PageNameProvider> interfaceC83974a7, InterfaceC83974a<LegSearchParams> interfaceC83974a8, InterfaceC83974a<FlightTrackPricesServiceManager> interfaceC83974a9, InterfaceC83974a<TrackPricesUtil> interfaceC83974a10, InterfaceC83974a<ABTestEvaluator> interfaceC83974a11, InterfaceC83974a<TnLEvaluator> interfaceC83974a12, InterfaceC83974a<FlightSearchParamsGraphQLParser> interfaceC83974a13, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a14, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a15, InterfaceC83974a<AbstractC80857y> interfaceC83974a16, InterfaceC83974a<AbstractC84087k0> interfaceC83974a17, InterfaceC83974a<C19427e> interfaceC83974a18, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a19, InterfaceC83974a<NonFatalLogger> interfaceC83974a20, InterfaceC83974a<UserState> interfaceC83974a21, InterfaceC83974a<FlightResultsMapper> interfaceC83974a22, InterfaceC83974a<SearchQueryParamsBuilder> interfaceC83974a23) {
        return new FlightsSearchHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23);
    }

    public static FlightsSearchHandlerImpl newInstance(FlightSearchRepository flightSearchRepository, StepIndicatorRepository stepIndicatorRepository, FlightsCustomerNotificationsRepository flightsCustomerNotificationsRepository, JourneySearchCriteriaConverter journeySearchCriteriaConverter, IContextInputProvider iContextInputProvider, BexApiContextInputProvider bexApiContextInputProvider, PageNameProvider pageNameProvider, LegSearchParams legSearchParams, FlightTrackPricesServiceManager flightTrackPricesServiceManager, TrackPricesUtil trackPricesUtil, ABTestEvaluator aBTestEvaluator, TnLEvaluator tnLEvaluator, FlightSearchParamsGraphQLParser flightSearchParamsGraphQLParser, C78331a<NotificationOptionalContextInput> c78331a, BexApiContextInputProvider bexApiContextInputProvider2, AbstractC80857y abstractC80857y, AbstractC84087k0 abstractC84087k0, C19427e c19427e, IPOSInfoProvider iPOSInfoProvider, NonFatalLogger nonFatalLogger, UserState userState, FlightResultsMapper flightResultsMapper, SearchQueryParamsBuilder searchQueryParamsBuilder) {
        return new FlightsSearchHandlerImpl(flightSearchRepository, stepIndicatorRepository, flightsCustomerNotificationsRepository, journeySearchCriteriaConverter, iContextInputProvider, bexApiContextInputProvider, pageNameProvider, legSearchParams, flightTrackPricesServiceManager, trackPricesUtil, aBTestEvaluator, tnLEvaluator, flightSearchParamsGraphQLParser, c78331a, bexApiContextInputProvider2, abstractC80857y, abstractC84087k0, c19427e, iPOSInfoProvider, nonFatalLogger, userState, flightResultsMapper, searchQueryParamsBuilder);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSearchHandlerImpl get() {
        return newInstance(this.searchRepositoryProvider.get(), this.stepIndicatorRepositoryProvider.get(), this.flightsCustomerNotificationsRepositoryProvider.get(), this.journeySearchCriteriaConverterProvider.get(), this.contextInputProviderOldProvider.get(), this.contextInputProvider.get(), this.pageNameProvider.get(), this.legSearchParamsProvider.get(), this.flightTrackPricesServiceManagerProvider.get(), this.trackPricesUtilProvider.get(), this.abTestEvaluatorProvider.get(), this.tnLEvaluatorProvider.get(), this.flightSearchParamsGraphQLParserProvider.get(), this.notificationOptionalContextSubjectProvider.get(), this.bexApiContextInputProvider.get(), this.singleSchedulerProvider.get(), this.dispatcherProvider.get(), this.gsonProvider.get(), this.posInfoProvider.get(), this.loggingProvider.get(), this.userStateProvider.get(), this.flightResultsMapperProvider.get(), this.searchQueryParamsBuilderProvider.get());
    }
}
