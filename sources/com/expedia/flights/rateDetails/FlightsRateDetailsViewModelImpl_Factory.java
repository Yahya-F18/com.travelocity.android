package com.expedia.flights.rateDetails;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapterImpl;
import com.expedia.bookings.androidcommon.utils.DeeplinkTraceIdProvider;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.network.ancillary.domain.FlightsAncillaryBaggageUseCase;
import com.expedia.flights.network.ancillary.domain.FlightsAncillarySeatMapUseCase;
import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsRepository;
import com.expedia.flights.network.data.FlightDetailsCard;
import com.expedia.flights.network.details.FlightsRateDetailsRepository;
import com.expedia.flights.pricedrop.data.PdrpSelectedState;
import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import com.expedia.flights.rateDetails.brandPolicies.BrandPoliciesData;
import com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingUseCase;
import com.expedia.flights.search.FlightSearchParamsGraphQLParser;
import com.expedia.flights.search.IFlightsJourneyContinuationIdGraphqlRepo;
import com.expedia.flights.search.utils.FlightSearchFragmentJourneyHelper;
import com.expedia.flights.shared.ToolbarDataProvider;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.statemanagers.RateDetailsErrorHandler;
import com.expedia.flights.shared.tracking.MergeTraces;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import md0.NotificationOptionalContextInput;
import p415lq.FlightsPlacard;
import p573rf.AndroidFlightsRateDetailFlightsDetailLoadedQuery;
import p714wr.FlightsStandardFareSelectedJourneyDetails;
import vt3.C78331a;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsViewModelImpl_Factory implements InterfaceC86007c<FlightsRateDetailsViewModelImpl> {
    private final InterfaceC83974a<AccessibilityProvider> accessibilityProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> bexApiContextInputProvider;
    private final InterfaceC83974a<C78332b<BrandPoliciesData>> brandPoliciesDataSubjectProvider;
    private final InterfaceC83974a<C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog>> changeFlightsPopUpDataSubjectProvider;
    private final InterfaceC83974a<C78332b<CustomerNotificationsData>> customerNotificationsDataSubjectProvider;
    private final InterfaceC83974a<DeeplinkTraceIdProvider> deepLinkTraceIdProvider;
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<FlightSearchFragmentJourneyHelper> flightSearchFragmentJourneyHelperProvider;
    private final InterfaceC83974a<FlightSearchParamsGraphQLParser> flightSearchParamsGraphQLParserProvider;
    private final InterfaceC83974a<FlightsAncillaryBaggageUseCase> flightsAncillaryBaggageUseCaseProvider;
    private final InterfaceC83974a<FlightsAncillarySeatMapUseCase> flightsAncillarySeatMapUseCaseProvider;
    private final InterfaceC83974a<FlightsAncillaryDataHandler> flightsBaggageDataHandlerProvider;
    private final InterfaceC83974a<C78332b<List<FlightsPlacard>>> flightsBannerSubjectProvider;
    private final InterfaceC83974a<FlightsCustomerNotificationsRepository> flightsCustomerNotificationsRepositoryProvider;
    private final InterfaceC83974a<C78332b<List<FlightDetailsCard>>> flightsDetailsCardResponseSubjectProvider;
    private final InterfaceC83974a<IFlightsJourneyContinuationIdGraphqlRepo> flightsJourneyContinuationIdGraphqlRepoProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> flightsRateDetailsExtensionsDataProvider;
    private final InterfaceC83974a<FlightsRateDetailsRepository> flightsRateDetailsRepositoryProvider;
    private final InterfaceC83974a<FlightsAncillaryDataHandler> flightsSeatDataHandlerProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;
    private final InterfaceC83974a<C78332b<FlightsPlacard>> freeCancellationCardSubjectProvider;
    private final InterfaceC83974a<IHtmlCompat> htmlCompatProvider;
    private final InterfaceC83974a<InsurtechShoppingUseCase> insurtechShoppingUseCaseProvider;
    private final InterfaceC83974a<MergeTraces> mergeTracesProvider;
    private final InterfaceC83974a<C78332b<List<FlightsPlacard>>> messagingCardResponseSubjectProvider;
    private final InterfaceC83974a<C78331a<NotificationOptionalContextInput>> notificationOptionalContextInputSubjectProvider;
    private final InterfaceC83974a<UISPrimeData.PageIdentity> pageIdentityProvider;
    private final InterfaceC83974a<C78331a<PdrpSelectedState>> priceDropProtectionSelectedSubjectProvider;
    private final InterfaceC83974a<C78331a<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>> rateDetailsDataSubjectProvider;
    private final InterfaceC83974a<RateDetailsErrorHandler> rateDetailsErrorHandlerProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<C78332b<Pair<String, String>>> splitTicketMessagingCardDataSubjectProvider;
    private final InterfaceC83974a<StepIndicatorResponseAdapterImpl> stepIndicatorAdapterProvider;
    private final InterfaceC83974a<StepIndicatorRepository> stepIndicatorRepositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<ToolbarDataProvider> toolbarDataProvider;

    public FlightsRateDetailsViewModelImpl_Factory(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<FlightsRateDetailsRepository> interfaceC83974a2, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a3, InterfaceC83974a<AccessibilityProvider> interfaceC83974a4, InterfaceC83974a<StringSource> interfaceC83974a5, InterfaceC83974a<IHtmlCompat> interfaceC83974a6, InterfaceC83974a<ExtensionProvider> interfaceC83974a7, InterfaceC83974a<C78331a<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>> interfaceC83974a8, InterfaceC83974a<C78332b<List<FlightDetailsCard>>> interfaceC83974a9, InterfaceC83974a<C78332b<List<FlightsPlacard>>> interfaceC83974a10, InterfaceC83974a<C78332b<List<FlightsPlacard>>> interfaceC83974a11, InterfaceC83974a<C78332b<FlightsPlacard>> interfaceC83974a12, InterfaceC83974a<C78332b<CustomerNotificationsData>> interfaceC83974a13, InterfaceC83974a<C78332b<Pair<String, String>>> interfaceC83974a14, InterfaceC83974a<C78332b<BrandPoliciesData>> interfaceC83974a15, InterfaceC83974a<C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog>> interfaceC83974a16, InterfaceC83974a<C78331a<PdrpSelectedState>> interfaceC83974a17, InterfaceC83974a<RateDetailsErrorHandler> interfaceC83974a18, InterfaceC83974a<ToolbarDataProvider> interfaceC83974a19, InterfaceC83974a<StepIndicatorRepository> interfaceC83974a20, InterfaceC83974a<FlightsCustomerNotificationsRepository> interfaceC83974a21, InterfaceC83974a<StepIndicatorResponseAdapterImpl> interfaceC83974a22, InterfaceC83974a<FlightSearchParamsGraphQLParser> interfaceC83974a23, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a24, InterfaceC83974a<MergeTraces> interfaceC83974a25, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a26, InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a27, InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a28, InterfaceC83974a<DeeplinkTraceIdProvider> interfaceC83974a29, InterfaceC83974a<FlightsAncillarySeatMapUseCase> interfaceC83974a30, InterfaceC83974a<FlightsAncillaryBaggageUseCase> interfaceC83974a31, InterfaceC83974a<TnLEvaluator> interfaceC83974a32, InterfaceC83974a<RemoteLogger> interfaceC83974a33, InterfaceC83974a<IFetchResources> interfaceC83974a34, InterfaceC83974a<IFlightsJourneyContinuationIdGraphqlRepo> interfaceC83974a35, InterfaceC83974a<FlightSearchFragmentJourneyHelper> interfaceC83974a36, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a37, InterfaceC83974a<InsurtechShoppingUseCase> interfaceC83974a38) {
        this.bexApiContextInputProvider = interfaceC83974a;
        this.flightsRateDetailsRepositoryProvider = interfaceC83974a2;
        this.flightsSharedViewModelProvider = interfaceC83974a3;
        this.accessibilityProvider = interfaceC83974a4;
        this.stringSourceProvider = interfaceC83974a5;
        this.htmlCompatProvider = interfaceC83974a6;
        this.extensionProvider = interfaceC83974a7;
        this.rateDetailsDataSubjectProvider = interfaceC83974a8;
        this.flightsDetailsCardResponseSubjectProvider = interfaceC83974a9;
        this.flightsBannerSubjectProvider = interfaceC83974a10;
        this.messagingCardResponseSubjectProvider = interfaceC83974a11;
        this.freeCancellationCardSubjectProvider = interfaceC83974a12;
        this.customerNotificationsDataSubjectProvider = interfaceC83974a13;
        this.splitTicketMessagingCardDataSubjectProvider = interfaceC83974a14;
        this.brandPoliciesDataSubjectProvider = interfaceC83974a15;
        this.changeFlightsPopUpDataSubjectProvider = interfaceC83974a16;
        this.priceDropProtectionSelectedSubjectProvider = interfaceC83974a17;
        this.rateDetailsErrorHandlerProvider = interfaceC83974a18;
        this.toolbarDataProvider = interfaceC83974a19;
        this.stepIndicatorRepositoryProvider = interfaceC83974a20;
        this.flightsCustomerNotificationsRepositoryProvider = interfaceC83974a21;
        this.stepIndicatorAdapterProvider = interfaceC83974a22;
        this.flightSearchParamsGraphQLParserProvider = interfaceC83974a23;
        this.notificationOptionalContextInputSubjectProvider = interfaceC83974a24;
        this.mergeTracesProvider = interfaceC83974a25;
        this.flightsRateDetailsExtensionsDataProvider = interfaceC83974a26;
        this.flightsSeatDataHandlerProvider = interfaceC83974a27;
        this.flightsBaggageDataHandlerProvider = interfaceC83974a28;
        this.deepLinkTraceIdProvider = interfaceC83974a29;
        this.flightsAncillarySeatMapUseCaseProvider = interfaceC83974a30;
        this.flightsAncillaryBaggageUseCaseProvider = interfaceC83974a31;
        this.tnLEvaluatorProvider = interfaceC83974a32;
        this.remoteLoggerProvider = interfaceC83974a33;
        this.fetchResourcesProvider = interfaceC83974a34;
        this.flightsJourneyContinuationIdGraphqlRepoProvider = interfaceC83974a35;
        this.flightSearchFragmentJourneyHelperProvider = interfaceC83974a36;
        this.pageIdentityProvider = interfaceC83974a37;
        this.insurtechShoppingUseCaseProvider = interfaceC83974a38;
    }

    public static FlightsRateDetailsViewModelImpl_Factory create(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<FlightsRateDetailsRepository> interfaceC83974a2, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a3, InterfaceC83974a<AccessibilityProvider> interfaceC83974a4, InterfaceC83974a<StringSource> interfaceC83974a5, InterfaceC83974a<IHtmlCompat> interfaceC83974a6, InterfaceC83974a<ExtensionProvider> interfaceC83974a7, InterfaceC83974a<C78331a<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>> interfaceC83974a8, InterfaceC83974a<C78332b<List<FlightDetailsCard>>> interfaceC83974a9, InterfaceC83974a<C78332b<List<FlightsPlacard>>> interfaceC83974a10, InterfaceC83974a<C78332b<List<FlightsPlacard>>> interfaceC83974a11, InterfaceC83974a<C78332b<FlightsPlacard>> interfaceC83974a12, InterfaceC83974a<C78332b<CustomerNotificationsData>> interfaceC83974a13, InterfaceC83974a<C78332b<Pair<String, String>>> interfaceC83974a14, InterfaceC83974a<C78332b<BrandPoliciesData>> interfaceC83974a15, InterfaceC83974a<C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog>> interfaceC83974a16, InterfaceC83974a<C78331a<PdrpSelectedState>> interfaceC83974a17, InterfaceC83974a<RateDetailsErrorHandler> interfaceC83974a18, InterfaceC83974a<ToolbarDataProvider> interfaceC83974a19, InterfaceC83974a<StepIndicatorRepository> interfaceC83974a20, InterfaceC83974a<FlightsCustomerNotificationsRepository> interfaceC83974a21, InterfaceC83974a<StepIndicatorResponseAdapterImpl> interfaceC83974a22, InterfaceC83974a<FlightSearchParamsGraphQLParser> interfaceC83974a23, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a24, InterfaceC83974a<MergeTraces> interfaceC83974a25, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a26, InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a27, InterfaceC83974a<FlightsAncillaryDataHandler> interfaceC83974a28, InterfaceC83974a<DeeplinkTraceIdProvider> interfaceC83974a29, InterfaceC83974a<FlightsAncillarySeatMapUseCase> interfaceC83974a30, InterfaceC83974a<FlightsAncillaryBaggageUseCase> interfaceC83974a31, InterfaceC83974a<TnLEvaluator> interfaceC83974a32, InterfaceC83974a<RemoteLogger> interfaceC83974a33, InterfaceC83974a<IFetchResources> interfaceC83974a34, InterfaceC83974a<IFlightsJourneyContinuationIdGraphqlRepo> interfaceC83974a35, InterfaceC83974a<FlightSearchFragmentJourneyHelper> interfaceC83974a36, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a37, InterfaceC83974a<InsurtechShoppingUseCase> interfaceC83974a38) {
        return new FlightsRateDetailsViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32, interfaceC83974a33, interfaceC83974a34, interfaceC83974a35, interfaceC83974a36, interfaceC83974a37, interfaceC83974a38);
    }

    public static FlightsRateDetailsViewModelImpl newInstance(BexApiContextInputProvider bexApiContextInputProvider, FlightsRateDetailsRepository flightsRateDetailsRepository, FlightsSharedViewModel flightsSharedViewModel, AccessibilityProvider accessibilityProvider, StringSource stringSource, IHtmlCompat iHtmlCompat, ExtensionProvider extensionProvider, C78331a<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data> c78331a, C78332b<List<FlightDetailsCard>> c78332b, C78332b<List<FlightsPlacard>> c78332b2, C78332b<List<FlightsPlacard>> c78332b3, C78332b<FlightsPlacard> c78332b4, C78332b<CustomerNotificationsData> c78332b5, C78332b<Pair<String, String>> c78332b6, C78332b<BrandPoliciesData> c78332b7, C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog> c78331a2, C78331a<PdrpSelectedState> c78331a3, RateDetailsErrorHandler rateDetailsErrorHandler, ToolbarDataProvider toolbarDataProvider, StepIndicatorRepository stepIndicatorRepository, FlightsCustomerNotificationsRepository flightsCustomerNotificationsRepository, StepIndicatorResponseAdapterImpl stepIndicatorResponseAdapterImpl, FlightSearchParamsGraphQLParser flightSearchParamsGraphQLParser, C78331a<NotificationOptionalContextInput> c78331a4, MergeTraces mergeTraces, Map<Component, Map<String, Object>> map, FlightsAncillaryDataHandler flightsAncillaryDataHandler, FlightsAncillaryDataHandler flightsAncillaryDataHandler2, DeeplinkTraceIdProvider deeplinkTraceIdProvider, FlightsAncillarySeatMapUseCase flightsAncillarySeatMapUseCase, FlightsAncillaryBaggageUseCase flightsAncillaryBaggageUseCase, TnLEvaluator tnLEvaluator, RemoteLogger remoteLogger, IFetchResources iFetchResources, IFlightsJourneyContinuationIdGraphqlRepo iFlightsJourneyContinuationIdGraphqlRepo, FlightSearchFragmentJourneyHelper flightSearchFragmentJourneyHelper, UISPrimeData.PageIdentity pageIdentity, InsurtechShoppingUseCase insurtechShoppingUseCase) {
        return new FlightsRateDetailsViewModelImpl(bexApiContextInputProvider, flightsRateDetailsRepository, flightsSharedViewModel, accessibilityProvider, stringSource, iHtmlCompat, extensionProvider, c78331a, c78332b, c78332b2, c78332b3, c78332b4, c78332b5, c78332b6, c78332b7, c78331a2, c78331a3, rateDetailsErrorHandler, toolbarDataProvider, stepIndicatorRepository, flightsCustomerNotificationsRepository, stepIndicatorResponseAdapterImpl, flightSearchParamsGraphQLParser, c78331a4, mergeTraces, map, flightsAncillaryDataHandler, flightsAncillaryDataHandler2, deeplinkTraceIdProvider, flightsAncillarySeatMapUseCase, flightsAncillaryBaggageUseCase, tnLEvaluator, remoteLogger, iFetchResources, iFlightsJourneyContinuationIdGraphqlRepo, flightSearchFragmentJourneyHelper, pageIdentity, insurtechShoppingUseCase);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsRateDetailsViewModelImpl get() {
        return newInstance(this.bexApiContextInputProvider.get(), this.flightsRateDetailsRepositoryProvider.get(), this.flightsSharedViewModelProvider.get(), this.accessibilityProvider.get(), this.stringSourceProvider.get(), this.htmlCompatProvider.get(), this.extensionProvider.get(), this.rateDetailsDataSubjectProvider.get(), this.flightsDetailsCardResponseSubjectProvider.get(), this.flightsBannerSubjectProvider.get(), this.messagingCardResponseSubjectProvider.get(), this.freeCancellationCardSubjectProvider.get(), this.customerNotificationsDataSubjectProvider.get(), this.splitTicketMessagingCardDataSubjectProvider.get(), this.brandPoliciesDataSubjectProvider.get(), this.changeFlightsPopUpDataSubjectProvider.get(), this.priceDropProtectionSelectedSubjectProvider.get(), this.rateDetailsErrorHandlerProvider.get(), this.toolbarDataProvider.get(), this.stepIndicatorRepositoryProvider.get(), this.flightsCustomerNotificationsRepositoryProvider.get(), this.stepIndicatorAdapterProvider.get(), this.flightSearchParamsGraphQLParserProvider.get(), this.notificationOptionalContextInputSubjectProvider.get(), this.mergeTracesProvider.get(), this.flightsRateDetailsExtensionsDataProvider.get(), this.flightsSeatDataHandlerProvider.get(), this.flightsBaggageDataHandlerProvider.get(), this.deepLinkTraceIdProvider.get(), this.flightsAncillarySeatMapUseCaseProvider.get(), this.flightsAncillaryBaggageUseCaseProvider.get(), this.tnLEvaluatorProvider.get(), this.remoteLoggerProvider.get(), this.fetchResourcesProvider.get(), this.flightsJourneyContinuationIdGraphqlRepoProvider.get(), this.flightSearchFragmentJourneyHelperProvider.get(), this.pageIdentityProvider.get(), this.insurtechShoppingUseCaseProvider.get());
    }
}
