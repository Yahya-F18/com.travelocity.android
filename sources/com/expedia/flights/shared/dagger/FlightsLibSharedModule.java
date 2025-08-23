package com.expedia.flights.shared.dagger;

import android.content.Context;
import com.expedia.analytics.tracking.helpers.AnalyticsFactory;
import com.expedia.analytics.tracking.helpers.AnalyticsFactoryImpl;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTrackingImpl;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.data.ShareScreenState;
import com.expedia.bookings.androidcommon.utils.NotificationManagerCompatProvider;
import com.expedia.bookings.androidcommon.utils.NotificationManagerCompatSource;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.flights.FlightServicesSource;
import com.expedia.bookings.services.flights.FlightTrackPricesServiceProvider;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.bookings.services.stepIndicator.StepIndicatorNetworkDataSource;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepositoryImpl;
import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsNetworkDataSource;
import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsRepository;
import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsRepositoryImpl;
import com.expedia.flights.network.search.FlightLoadingSearchCacheDataStore;
import com.expedia.flights.network.search.FlightSearchNetworkDataSource;
import com.expedia.flights.network.search.FlightSearchRepository;
import com.expedia.flights.network.search.FlightSearchRepositoryImpl;
import com.expedia.flights.network.search.FlightsBRLNetworkDataSource;
import com.expedia.flights.pricedrop.data.PdrpSelectedState;
import com.expedia.flights.results.oneKeyLoyalty.repository.FlightsOneKeyLoyaltyNetworkDataSource;
import com.expedia.flights.results.trackPricesWidget.FlightTrackPricesServiceManager;
import com.expedia.flights.results.trackPricesWidget.TrackPricesUtil;
import com.expedia.flights.results.trackPricesWidget.TrackPricesUtilImpl;
import com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.hydration.repository.FlightCacheHydrationDataStore;
import com.expedia.flights.search.hydration.repository.FlightCacheHydrationRepository;
import com.expedia.flights.search.hydration.repository.FlightCacheHydrationRepositoryImpl;
import com.expedia.flights.search.params.converter.JourneySearchCriteriaConverter;
import com.expedia.flights.search.params.converter.JourneySearchCriteriaConverterImpl;
import com.expedia.flights.shared.ToolbarDataProvider;
import com.expedia.flights.shared.ToolbarDataProviderImpl;
import com.expedia.flights.shared.dagger.FlightsLibSharedModule;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.statemanagers.ErrorFetcher;
import com.expedia.flights.shared.statemanagers.ErrorHandler;
import com.expedia.flights.shared.statemanagers.ErrorStateManager;
import com.expedia.flights.shared.statemanagers.RateDetailsErrorHandler;
import com.expedia.flights.shared.statemanagers.ResultsErrorHandler;
import com.expedia.flights.shared.tracking.FlightsPageLoadOmnitureTracking;
import com.expedia.flights.sortAndFilter.data.ApolloFlightsUniversalSortAndFilterRepository;
import com.expedia.flights.sortAndFilter.domain.FlightsUniversalSortAndFilterRepository;
import com.expedia.flights.sortAndFilter.domain.GetFlightsUniversalSortAndFilterUseCase;
import com.expedia.shopping.flights.tracking.FlightsTracking;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import vs3.C78305b;
import vt3.C78331a;
import ws3.AbstractC80857y;

/* compiled from: FlightsLibSharedModule.kt */
@Metadata(m122959d1 = {"\u0000þ\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b \u0010!J\u0017\u0010(\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\b&\u0010'J\u000f\u0010,\u001a\u00020)H\u0001¢\u0006\u0004\b*\u0010+J\u0017\u00101\u001a\u00020.2\u0006\u0010-\u001a\u00020)H\u0001¢\u0006\u0004\b/\u00100J\u0017\u00105\u001a\u0002022\u0006\u0010-\u001a\u00020)H\u0001¢\u0006\u0004\b3\u00104J\u0017\u00109\u001a\u0002062\u0006\u0010-\u001a\u00020)H\u0001¢\u0006\u0004\b7\u00108J\u0017\u0010=\u001a\u00020:2\u0006\u0010-\u001a\u00020)H\u0001¢\u0006\u0004\b;\u0010<J\u001b\u0010A\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020@0>H\u0007¢\u0006\u0004\bA\u0010BJ\u0017\u0010H\u001a\u00020E2\u0006\u0010D\u001a\u00020CH\u0001¢\u0006\u0004\bF\u0010GJ\u000f\u0010L\u001a\u00020IH\u0001¢\u0006\u0004\bJ\u0010KJ\u000f\u0010P\u001a\u00020MH\u0001¢\u0006\u0004\bN\u0010OJ\u0017\u0010T\u001a\u00020S2\u0006\u0010R\u001a\u00020QH\u0007¢\u0006\u0004\bT\u0010UJ'\u0010[\u001a\u00020Z2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010W\u001a\u00020V2\u0006\u0010Y\u001a\u00020XH\u0007¢\u0006\u0004\b[\u0010\\J\u001f\u0010^\u001a\u00020]2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020XH\u0007¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020`2\u0006\u0010\u0012\u001a\u00020ZH\u0007¢\u0006\u0004\ba\u0010bJ#\u0010f\u001a\u00020d2\u0012\u0010e\u001a\u000e\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u00020d0>H\u0007¢\u0006\u0004\bf\u0010gJ#\u0010h\u001a\u00020d2\u0012\u0010e\u001a\u000e\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u00020d0>H\u0007¢\u0006\u0004\bh\u0010gJ\u0017\u0010j\u001a\u00020i2\u0006\u0010\u0012\u001a\u00020]H\u0007¢\u0006\u0004\bj\u0010kJ'\u0010s\u001a\u00020r2\u0006\u0010m\u001a\u00020l2\u0006\u0010o\u001a\u00020n2\u0006\u0010q\u001a\u00020pH\u0007¢\u0006\u0004\bs\u0010tJ\u0017\u0010x\u001a\u00020w2\u0006\u0010v\u001a\u00020uH\u0007¢\u0006\u0004\bx\u0010yJ\u0017\u0010|\u001a\u00020u2\u0006\u0010{\u001a\u00020zH\u0007¢\u0006\u0004\b|\u0010}J\u0018\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0~H\u0007¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001d\u0010\u0085\u0001\u001a\u00030\u0084\u00012\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0007¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001d\u0010\u008a\u0001\u001a\u00030\u0089\u00012\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0007¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0019\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010~H\u0007¢\u0006\u0006\b\u008d\u0001\u0010\u0081\u0001J\u001b\u0010\u008f\u0001\u001a\u00030\u008e\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001d\u0010\u0093\u0001\u001a\u00030\u0092\u00012\b\u0010\u0091\u0001\u001a\u00030\u008e\u0001H\u0007¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J1\u0010\u0098\u0001\u001a!\u0012\u0005\u0012\u00030\u0096\u0001\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020?\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0097\u00010\u0095\u0001H\u0007¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0019\u0010-\u001a\u00020)8\u0006¢\u0006\u000e\n\u0005\b-\u0010\u009a\u0001\u001a\u0005\b\u009b\u0001\u0010+R\"\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0~8\u0006¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u0081\u0001¨\u0006\u009f\u0001"}, m122960d2 = {"Lcom/expedia/flights/shared/dagger/FlightsLibSharedModule;", "", "<init>", "()V", "Lla/c;", "client", "Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyNetworkDataSource;", "provideFlightsOneKeyLoyaltyNetworkDataSource", "(Lla/c;)Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyNetworkDataSource;", "Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource;", "provideFlightSearchNetworkDataSource$flights_release", "(Lla/c;)Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource;", "provideFlightSearchNetworkDataSource", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/flights/network/search/FlightsBRLNetworkDataSource;", "provideFlightsBRLNetworkDataSource$flights_release", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;)Lcom/expedia/flights/network/search/FlightsBRLNetworkDataSource;", "provideFlightsBRLNetworkDataSource", "networkDataSource", "Lcom/expedia/flights/network/search/FlightLoadingSearchCacheDataStore;", "cacheDataStore", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/flights/network/search/FlightSearchRepository;", "provideFlightSearchRepository$flights_release", "(Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource;Lcom/expedia/flights/network/search/FlightLoadingSearchCacheDataStore;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;)Lcom/expedia/flights/network/search/FlightSearchRepository;", "provideFlightSearchRepository", "Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationDataStore;", "flightsCacheHydrationDataStore", "Lcom/expedia/bookings/services/flights/FlightServicesSource;", "flightServicesSource", "Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationRepository;", "provideFlightCacheHydrationRepository$flights_release", "(Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationDataStore;Lcom/expedia/bookings/services/flights/FlightServicesSource;)Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationRepository;", "provideFlightCacheHydrationRepository", "Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverterImpl;", "journeySearchCriteriaConverterImpl", "Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "provideJourneySearchCriteriaConverter$flights_release", "(Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverterImpl;)Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "provideJourneySearchCriteriaConverter", "Lcom/expedia/flights/shared/statemanagers/ErrorStateManager;", "provideErrorStateManager$flights_release", "()Lcom/expedia/flights/shared/statemanagers/ErrorStateManager;", "provideErrorStateManager", "errorStateManager", "Lcom/expedia/flights/shared/statemanagers/ErrorHandler;", "provideErrorHandler$flights_release", "(Lcom/expedia/flights/shared/statemanagers/ErrorStateManager;)Lcom/expedia/flights/shared/statemanagers/ErrorHandler;", "provideErrorHandler", "Lcom/expedia/flights/shared/statemanagers/RateDetailsErrorHandler;", "provideRateDetailsErrorHandler$flights_release", "(Lcom/expedia/flights/shared/statemanagers/ErrorStateManager;)Lcom/expedia/flights/shared/statemanagers/RateDetailsErrorHandler;", "provideRateDetailsErrorHandler", "Lcom/expedia/flights/shared/statemanagers/ResultsErrorHandler;", "provideResultsErrorHandler$flights_release", "(Lcom/expedia/flights/shared/statemanagers/ErrorStateManager;)Lcom/expedia/flights/shared/statemanagers/ResultsErrorHandler;", "provideResultsErrorHandler", "Lcom/expedia/flights/shared/statemanagers/ErrorFetcher;", "provideErrorFetcher$flights_release", "(Lcom/expedia/flights/shared/statemanagers/ErrorStateManager;)Lcom/expedia/flights/shared/statemanagers/ErrorFetcher;", "provideErrorFetcher", "Lkotlin/Function1;", "", "Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "provideChromeTabsHelper", "()Lkotlin/jvm/functions/Function1;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "uisPrimeService", "Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;", "provideAnalyticsFactory$flights_release", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;)Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;", "provideAnalyticsFactory", "Lcom/expedia/flights/shared/tracking/FlightsPageLoadOmnitureTracking;", "provideFlightsPageLoadOmnitureTracking$flights_release", "()Lcom/expedia/flights/shared/tracking/FlightsPageLoadOmnitureTracking;", "provideFlightsPageLoadOmnitureTracking", "Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;", "provideFlightsPriceAlertTracking$flights_release", "()Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;", "provideFlightsPriceAlertTracking", "Lcom/expedia/flights/shared/ToolbarDataProviderImpl;", "toolbarDataProviderImpl", "Lcom/expedia/flights/shared/ToolbarDataProvider;", "provideToolbarDataProvider", "(Lcom/expedia/flights/shared/ToolbarDataProviderImpl;)Lcom/expedia/flights/shared/ToolbarDataProvider;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorNetworkDataSource;", "provideFlightsStepIndicatorNetworkDataSource", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/services/Rx3ApolloSource;)Lcom/expedia/bookings/services/stepIndicator/StepIndicatorNetworkDataSource;", "Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsNetworkDataSource;", "provideFlightsCustomerNotificationNetworkDataSource", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;)Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsNetworkDataSource;", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "provideFlightsStepIndicatorRepository", "(Lcom/expedia/bookings/services/stepIndicator/StepIndicatorNetworkDataSource;)Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareScreenState;", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "growthShareViewModelBuilder", "provideShareFlightInfoVM", "(Lkotlin/jvm/functions/Function1;)Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "provideShareFlightResultsVM", "Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepository;", "provideFlightsCustomerNotificationsRepository", "(Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsNetworkDataSource;)Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepository;", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lokhttp3/Interceptor;", "interceptor", "Lcom/expedia/flights/results/trackPricesWidget/FlightTrackPricesServiceManager;", "provideFlightTrackServicesManager", "(Lokhttp3/OkHttpClient;Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/Interceptor;)Lcom/expedia/flights/results/trackPricesWidget/FlightTrackPricesServiceManager;", "Lcom/expedia/bookings/androidcommon/utils/NotificationManagerCompatSource;", "notificationManagerCompatSource", "Lcom/expedia/flights/results/trackPricesWidget/TrackPricesUtil;", "provideTrackPricesRequestUtil", "(Lcom/expedia/bookings/androidcommon/utils/NotificationManagerCompatSource;)Lcom/expedia/flights/results/trackPricesWidget/TrackPricesUtil;", "Landroid/content/Context;", "context", "provideNotificationManagerCompat", "(Landroid/content/Context;)Lcom/expedia/bookings/androidcommon/utils/NotificationManagerCompatSource;", "Lvt3/a;", "", "provideUpsellSliceMonitor", "()Lvt3/a;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "sharedViewModel", "Lcom/expedia/flights/search/FlightsSearchHandler;", "provideSearchHandler", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;)Lcom/expedia/flights/search/FlightsSearchHandler;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTrackingImpl;", "impl", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "provideFlightsTracker", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTrackingImpl;)Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/flights/pricedrop/data/PdrpSelectedState;", "providePdrpSelectedSubject", "Lcom/expedia/flights/sortAndFilter/domain/FlightsUniversalSortAndFilterRepository;", "provideFlightsUniversalSortAndFilterClient", "(Lla/c;)Lcom/expedia/flights/sortAndFilter/domain/FlightsUniversalSortAndFilterRepository;", "flightsUniversalSortAndFilterRepository", "Lcom/expedia/flights/sortAndFilter/domain/GetFlightsUniversalSortAndFilterUseCase;", "provideGetFlightsUniversalSortAndFilterUseCase", "(Lcom/expedia/flights/sortAndFilter/domain/FlightsUniversalSortAndFilterRepository;)Lcom/expedia/flights/sortAndFilter/domain/GetFlightsUniversalSortAndFilterUseCase;", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "provideExtensionsDataMap", "()Ljava/util/Map;", "Lcom/expedia/flights/shared/statemanagers/ErrorStateManager;", "getErrorStateManager", "upsellSliceMonitor", "Lvt3/a;", "getUpsellSliceMonitor", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsLibSharedModule {
    public static final int $stable = 8;

    @NotNull
    private final ErrorStateManager errorStateManager = new ErrorStateManager();

    @NotNull
    private final C78331a<Boolean> upsellSliceMonitor;

    public FlightsLibSharedModule() {
        C78331a<Boolean> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.upsellSliceMonitor = c78331aM246046c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChromeTabsHelper provideChromeTabsHelper$lambda$0(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new ChromeTabsHelper(url);
    }

    @NotNull
    public final ErrorStateManager getErrorStateManager() {
        return this.errorStateManager;
    }

    @NotNull
    public final C78331a<Boolean> getUpsellSliceMonitor() {
        return this.upsellSliceMonitor;
    }

    @FlightsLibSharedScope
    @NotNull
    public final AnalyticsFactory provideAnalyticsFactory$flights_release(@NotNull UISPrimeService uisPrimeService) {
        Intrinsics.checkNotNullParameter(uisPrimeService, "uisPrimeService");
        return new AnalyticsFactoryImpl(uisPrimeService);
    }

    @FlightsLibSharedScope
    @JvmSuppressWildcards
    @NotNull
    public final Function1<String, ChromeTabsHelper> provideChromeTabsHelper() {
        return new Function1() { // from class: r73.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightsLibSharedModule.provideChromeTabsHelper$lambda$0((String) obj);
            }
        };
    }

    @FlightsLibSharedScope
    @NotNull
    public final ErrorFetcher provideErrorFetcher$flights_release(@NotNull ErrorStateManager errorStateManager) {
        Intrinsics.checkNotNullParameter(errorStateManager, "errorStateManager");
        return errorStateManager;
    }

    @FlightsLibSharedScope
    @NotNull
    public final ErrorHandler provideErrorHandler$flights_release(@NotNull ErrorStateManager errorStateManager) {
        Intrinsics.checkNotNullParameter(errorStateManager, "errorStateManager");
        return errorStateManager;
    }

    @FlightsLibSharedScope
    @NotNull
    public final ErrorStateManager provideErrorStateManager$flights_release() {
        return this.errorStateManager;
    }

    @FlightsLibSharedScope
    @NotNull
    public final Map<Component, Map<String, Object>> provideExtensionsDataMap() {
        return new LinkedHashMap();
    }

    @FlightsLibSharedScope
    @NotNull
    public final FlightCacheHydrationRepository provideFlightCacheHydrationRepository$flights_release(@NotNull FlightCacheHydrationDataStore flightsCacheHydrationDataStore, @NotNull FlightServicesSource flightServicesSource) {
        Intrinsics.checkNotNullParameter(flightsCacheHydrationDataStore, "flightsCacheHydrationDataStore");
        Intrinsics.checkNotNullParameter(flightServicesSource, "flightServicesSource");
        return new FlightCacheHydrationRepositoryImpl(flightsCacheHydrationDataStore, flightServicesSource);
    }

    @FlightsLibSharedScope
    @NotNull
    public final FlightSearchNetworkDataSource provideFlightSearchNetworkDataSource$flights_release(@NotNull C43325c client) {
        Intrinsics.checkNotNullParameter(client, "client");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new FlightSearchNetworkDataSource(client, abstractC80857yM245982b, abstractC80857yM239500d);
    }

    @FlightsLibSharedScope
    @NotNull
    public final FlightSearchRepository provideFlightSearchRepository$flights_release(@NotNull FlightSearchNetworkDataSource networkDataSource, @NotNull FlightLoadingSearchCacheDataStore cacheDataStore, RemoteLogger remoteLogger) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        Intrinsics.checkNotNullParameter(cacheDataStore, "cacheDataStore");
        return new FlightSearchRepositoryImpl(networkDataSource, cacheDataStore, remoteLogger);
    }

    @FlightsLibSharedScope
    @NotNull
    public final FlightTrackPricesServiceManager provideFlightTrackServicesManager(@NotNull OkHttpClient okHttpClient, @NotNull EndpointProviderInterface endpointProvider, @NotNull Interceptor interceptor) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        String e3EndpointUrl = endpointProvider.getE3EndpointUrl();
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new FlightTrackPricesServiceManager(new FlightTrackPricesServiceProvider(e3EndpointUrl, okHttpClient, interceptor, abstractC80857yM245982b, abstractC80857yM239500d));
    }

    @FlightsLibSharedScope
    @NotNull
    public final FlightsBRLNetworkDataSource provideFlightsBRLNetworkDataSource$flights_release(@NotNull GraphqlClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        return new FlightsBRLNetworkDataSource(client);
    }

    @FlightsLibSharedScope
    @NotNull
    public final FlightsCustomerNotificationsNetworkDataSource provideFlightsCustomerNotificationNetworkDataSource(@NotNull C43325c client, @NotNull Rx3ApolloSource rx3ApolloSource) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new FlightsCustomerNotificationsNetworkDataSource(client, abstractC80857yM245982b, abstractC80857yM239500d, rx3ApolloSource);
    }

    @FlightsLibSharedScope
    @NotNull
    public final FlightsCustomerNotificationsRepository provideFlightsCustomerNotificationsRepository(@NotNull FlightsCustomerNotificationsNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new FlightsCustomerNotificationsRepositoryImpl(networkDataSource);
    }

    @FlightsLibSharedScope
    @NotNull
    public final FlightsOneKeyLoyaltyNetworkDataSource provideFlightsOneKeyLoyaltyNetworkDataSource(@NotNull C43325c client) {
        Intrinsics.checkNotNullParameter(client, "client");
        return new FlightsOneKeyLoyaltyNetworkDataSource(client);
    }

    @FlightsLibSharedScope
    @NotNull
    public final FlightsPageLoadOmnitureTracking provideFlightsPageLoadOmnitureTracking$flights_release() {
        return FlightsTracking.INSTANCE;
    }

    @FlightsLibSharedScope
    @NotNull
    public final FlightsPriceAlertTracking provideFlightsPriceAlertTracking$flights_release() {
        return FlightsTracking.INSTANCE;
    }

    @FlightsLibSharedScope
    @NotNull
    public final StepIndicatorNetworkDataSource provideFlightsStepIndicatorNetworkDataSource(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull Rx3ApolloSource rx3ApolloSource) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new StepIndicatorNetworkDataSource(client, abstractC80857yM245982b, abstractC80857yM239500d, rx3ApolloSource, contextInputProvider);
    }

    @FlightsLibSharedScope
    @NotNull
    public final StepIndicatorRepository provideFlightsStepIndicatorRepository(@NotNull StepIndicatorNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new StepIndicatorRepositoryImpl(networkDataSource);
    }

    @FlightsLibSharedScope
    @NotNull
    public final UISPrimeTracking provideFlightsTracker(@NotNull UISPrimeTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsLibSharedScope
    @NotNull
    public final FlightsUniversalSortAndFilterRepository provideFlightsUniversalSortAndFilterClient(@NotNull C43325c client) {
        Intrinsics.checkNotNullParameter(client, "client");
        return new ApolloFlightsUniversalSortAndFilterRepository(client);
    }

    @FlightsLibSharedScope
    @NotNull
    public final GetFlightsUniversalSortAndFilterUseCase provideGetFlightsUniversalSortAndFilterUseCase(@NotNull FlightsUniversalSortAndFilterRepository flightsUniversalSortAndFilterRepository) {
        Intrinsics.checkNotNullParameter(flightsUniversalSortAndFilterRepository, "flightsUniversalSortAndFilterRepository");
        return new GetFlightsUniversalSortAndFilterUseCase(flightsUniversalSortAndFilterRepository);
    }

    @FlightsLibSharedScope
    @NotNull
    public final JourneySearchCriteriaConverter provideJourneySearchCriteriaConverter$flights_release(@NotNull JourneySearchCriteriaConverterImpl journeySearchCriteriaConverterImpl) {
        Intrinsics.checkNotNullParameter(journeySearchCriteriaConverterImpl, "journeySearchCriteriaConverterImpl");
        return journeySearchCriteriaConverterImpl;
    }

    @FlightsLibSharedScope
    @NotNull
    public final NotificationManagerCompatSource provideNotificationManagerCompat(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NotificationManagerCompatProvider(context);
    }

    @FlightsLibSharedScope
    @NotNull
    public final C78331a<PdrpSelectedState> providePdrpSelectedSubject() {
        C78331a<PdrpSelectedState> c78331aM246047d = C78331a.m246047d(PdrpSelectedState.NOT_SELECTED);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        return c78331aM246047d;
    }

    @FlightsLibSharedScope
    @NotNull
    public final RateDetailsErrorHandler provideRateDetailsErrorHandler$flights_release(@NotNull ErrorStateManager errorStateManager) {
        Intrinsics.checkNotNullParameter(errorStateManager, "errorStateManager");
        return errorStateManager;
    }

    @FlightsLibSharedScope
    @NotNull
    public final ResultsErrorHandler provideResultsErrorHandler$flights_release(@NotNull ErrorStateManager errorStateManager) {
        Intrinsics.checkNotNullParameter(errorStateManager, "errorStateManager");
        return errorStateManager;
    }

    @FlightsLibSharedScope
    @NotNull
    public final FlightsSearchHandler provideSearchHandler(@NotNull FlightsSharedViewModel sharedViewModel) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        return sharedViewModel.getSearchHandler();
    }

    @NotNull
    public final GrowthShareViewModel provideShareFlightInfoVM(@NotNull Function1<? super ShareScreenState, ? extends GrowthShareViewModel> growthShareViewModelBuilder) {
        Intrinsics.checkNotNullParameter(growthShareViewModelBuilder, "growthShareViewModelBuilder");
        return growthShareViewModelBuilder.invoke(ShareScreenState.FLIGHT_INFO);
    }

    @NotNull
    public final GrowthShareViewModel provideShareFlightResultsVM(@NotNull Function1<? super ShareScreenState, ? extends GrowthShareViewModel> growthShareViewModelBuilder) {
        Intrinsics.checkNotNullParameter(growthShareViewModelBuilder, "growthShareViewModelBuilder");
        return growthShareViewModelBuilder.invoke(ShareScreenState.FLIGHT_SEARCH);
    }

    @FlightsLibSharedScope
    @NotNull
    public final ToolbarDataProvider provideToolbarDataProvider(@NotNull ToolbarDataProviderImpl toolbarDataProviderImpl) {
        Intrinsics.checkNotNullParameter(toolbarDataProviderImpl, "toolbarDataProviderImpl");
        return toolbarDataProviderImpl;
    }

    @FlightsLibSharedScope
    @NotNull
    public final TrackPricesUtil provideTrackPricesRequestUtil(@NotNull NotificationManagerCompatSource notificationManagerCompatSource) {
        Intrinsics.checkNotNullParameter(notificationManagerCompatSource, "notificationManagerCompatSource");
        return new TrackPricesUtilImpl(notificationManagerCompatSource);
    }

    @FlightsLibSharedScope
    @NotNull
    public final C78331a<Boolean> provideUpsellSliceMonitor() {
        return this.upsellSliceMonitor;
    }
}
