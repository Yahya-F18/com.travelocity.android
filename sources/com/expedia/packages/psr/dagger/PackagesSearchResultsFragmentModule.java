package com.expedia.packages.psr.dagger;

import android.os.Build;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactory;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactoryImpl;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.flights.shared.launchers.FlightsLinkLauncherImpl;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.tracking.FlightTravelerSelectorTracker;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.hotels.search.suggestion.HotelNameSuggestionAdapterViewModel;
import com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil;
import com.expedia.packages.common.udp.handler.flight.ChangeFareInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.ChangeFareInteractionHandlerImpl;
import com.expedia.packages.common.udp.handler.flight.ChangeFlightInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.ChangeFlightInteractionHandlerImpl;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandlerImpl;
import com.expedia.packages.common.udp.handler.flight.FlightDetailInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.FlightDetailInteractionHandlerImpl;
import com.expedia.packages.hotels.PackagesHotelInfoSiteWidgetManager;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutNetworkDataSource;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepositoryImpl;
import com.expedia.packages.psr.common.tracking.BasePackagesTracking;
import com.expedia.packages.psr.common.tracking.BasePackagesTrackingImpl;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTrackingImpl;
import com.expedia.packages.psr.common.tracking.PackagesSearchResultsExtensionProviderImpl;
import com.expedia.packages.psr.common.tracking.PackagesSearchResultsPageIdentityProvider;
import com.expedia.packages.psr.common.tracking.PackagesSearchResultsPageIdentityProviderImpl;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLoggerImpl;
import com.expedia.packages.psr.detailsPage.data.PackageDetailsPageSharedStateManager;
import com.expedia.packages.psr.detailsPage.data.PackageDetailsPageSharedStateManagerImpl;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageFragmentViewModel;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageFragmentViewModelImpl;
import com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTracking;
import com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTrackingImpl;
import com.expedia.packages.psr.network.details.PSRDetailsPageNetworkDataSource;
import com.expedia.packages.psr.network.details.PSRDetailsPageRepository;
import com.expedia.packages.psr.network.details.PSRDetailsPageRepositoryImpl;
import com.expedia.packages.psr.network.primers.PSRPrimersNetworkDataSource;
import com.expedia.packages.psr.network.primers.PSRPrimersRepository;
import com.expedia.packages.psr.network.primers.PSRPrimersRepositoryImpl;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductNetworkDataSource;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepository;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepositoryImpl;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesNetworkDataSource;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepository;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepositoryImpl;
import com.expedia.packages.psr.network.sortAndFilter.PSRSortAndFilterNetworkDataSource;
import com.expedia.packages.psr.network.sortAndFilter.PSRSortAndFilterRepository;
import com.expedia.packages.psr.network.sortAndFilter.PSRSortAndFilterRepositoryImpl;
import com.expedia.packages.psr.search.shared.PSRSortAndFilterSharedStateHandler;
import com.expedia.packages.psr.search.shared.PSRSortAndFilterSharedStateHandlerImpl;
import com.expedia.packages.psr.search.tracking.PackageSearchResultsScreenTracking;
import com.expedia.packages.psr.search.tracking.PackageSearchResultsScreenTrackingImpl;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRFilterSuggestionViewModel;
import com.expedia.packages.psr.sortAndFilter.tracking.PSRSortAndFilterTracking;
import com.expedia.packages.psr.sortAndFilter.tracking.PSRSortAndFilterTrackingImpl;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import e52.InterfaceC24057e1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import vs3.C78305b;
import vt3.C78332b;
import ws3.AbstractC80857y;

/* compiled from: PackagesSearchResultsFragmentModule.kt */
@Metadata(m122959d1 = {"\u0000¢\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\"\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u001eH\u0001¢\u0006\u0004\b \u0010!J\u0017\u0010'\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020#H\u0001¢\u0006\u0004\b%\u0010&J\u0017\u0010,\u001a\u00020)2\u0006\u0010\u0019\u001a\u00020(H\u0001¢\u0006\u0004\b*\u0010+J\u0017\u00101\u001a\u00020.2\u0006\u0010\u0019\u001a\u00020-H\u0001¢\u0006\u0004\b/\u00100J\u001f\u00108\u001a\u00020\u001e2\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0001¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\u00020\u00182\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0001¢\u0006\u0004\b9\u0010:J\u001f\u0010>\u001a\u00020(2\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0001¢\u0006\u0004\b<\u0010=J\u001f\u0010A\u001a\u00020#2\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0001¢\u0006\u0004\b?\u0010@J\u001f\u0010D\u001a\u00020-2\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0001¢\u0006\u0004\bB\u0010CJ\u0017\u0010G\u001a\u00020F2\u0006\u0010\u0010\u001a\u00020EH\u0007¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020J2\u0006\u0010\u0010\u001a\u00020IH\u0007¢\u0006\u0004\bK\u0010LJ\u0017\u0010Q\u001a\u00020N2\u0006\u0010\u0010\u001a\u00020MH\u0001¢\u0006\u0004\bO\u0010PJ\u0017\u0010V\u001a\u00020S2\u0006\u0010\u0010\u001a\u00020RH\u0001¢\u0006\u0004\bT\u0010UJ\u0017\u0010[\u001a\u00020X2\u0006\u0010\u0010\u001a\u00020WH\u0001¢\u0006\u0004\bY\u0010ZJ\u000f\u0010]\u001a\u00020\\H\u0007¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020_2\u0006\u0010\u0010\u001a\u00020\\H\u0007¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020_2\u0006\u0010\u0010\u001a\u00020\\H\u0007¢\u0006\u0004\bb\u0010aJ\u0017\u0010e\u001a\u00020d2\u0006\u0010\u0010\u001a\u00020cH\u0007¢\u0006\u0004\be\u0010fJ\u0017\u0010k\u001a\u00020h2\u0006\u0010\u0010\u001a\u00020gH\u0001¢\u0006\u0004\bi\u0010jJ\u0017\u0010p\u001a\u00020m2\u0006\u0010\u0010\u001a\u00020lH\u0001¢\u0006\u0004\bn\u0010oJ\u0017\u0010u\u001a\u00020r2\u0006\u0010\u0010\u001a\u00020qH\u0001¢\u0006\u0004\bs\u0010tJ\u000f\u0010w\u001a\u00020vH\u0007¢\u0006\u0004\bw\u0010xJ*\u0010\u0080\u0001\u001a\u00020\u007f2\u0006\u0010z\u001a\u00020y2\u0006\u0010|\u001a\u00020{2\u0006\u0010~\u001a\u00020}H\u0007¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0084\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0010\u001a\u00030\u0082\u0001H\u0007¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001c\u0010\u008a\u0001\u001a\u00030\u0087\u00012\u0007\u0010\u0010\u001a\u00030\u0086\u0001H\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J.\u0010\u008f\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u008b\u0001\u001a\u0002022\b\u0010\u008d\u0001\u001a\u00030\u008c\u00012\u0006\u00105\u001a\u000204H\u0007¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001c\u0010\u0092\u0001\u001a\u00030\u0091\u00012\u0007\u0010\u0019\u001a\u00030\u008e\u0001H\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001c\u0010\u0096\u0001\u001a\u00030\u0095\u00012\u0007\u0010\u0010\u001a\u00030\u0094\u0001H\u0007¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0013\u0010\u0099\u0001\u001a\u00030\u0098\u0001H\u0007¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001c\u0010\u009d\u0001\u001a\u00030\u009c\u00012\u0007\u0010\u0010\u001a\u00030\u009b\u0001H\u0007¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001c\u0010¡\u0001\u001a\u00030 \u00012\u0007\u0010\u0010\u001a\u00030\u009f\u0001H\u0007¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001c\u0010¥\u0001\u001a\u00030¤\u00012\u0007\u0010\u0010\u001a\u00030£\u0001H\u0007¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001c\u0010©\u0001\u001a\u00030¨\u00012\u0007\u0010\u0010\u001a\u00030§\u0001H\u0007¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u001a\u0010\u00ad\u0001\u001a\n\u0012\u0005\u0012\u00030¬\u00010«\u0001H\u0007¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001R\u0019\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0003\u0010¯\u0001\u001a\u0005\b°\u0001\u0010\n¨\u0006±\u0001"}, m122960d2 = {"Lcom/expedia/packages/psr/dagger/PackagesSearchResultsFragmentModule;", "", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "navigationSource", "<init>", "(Lcom/expedia/packages/shared/PackagesNavigationSource;)V", "", "provideDeviceIdString", "()Ljava/lang/String;", "packagesNavigationSource", "()Lcom/expedia/packages/shared/PackagesNavigationSource;", "Lcom/expedia/legacy/utils/PackagesSearchParamsHistoryUtil;", "providePackagesSearchParamsHistoryUtil$packages_release", "()Lcom/expedia/legacy/utils/PackagesSearchParamsHistoryUtil;", "providePackagesSearchParamsHistoryUtil", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactoryImpl;", "impl", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactory;", "provideHotelTravelerSelectorFactory", "(Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactoryImpl;)Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactory;", "Lcom/expedia/flights/tracking/FlightTravelerSelectorTracker;", "Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "provideTravelerSelectorTracker", "(Lcom/expedia/flights/tracking/FlightTravelerSelectorTracker;)Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesNetworkDataSource;", "networkDataSource", "Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;", "providePSRSelectPackagesRepository$packages_release", "(Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesNetworkDataSource;)Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;", "providePSRSelectPackagesRepository", "Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterNetworkDataSource;", "Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterRepository;", "providePSRSortAndFilterRepository$packages_release", "(Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterNetworkDataSource;)Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterRepository;", "providePSRSortAndFilterRepository", "Lcom/expedia/packages/psr/network/details/PSRDetailsPageNetworkDataSource;", "Lcom/expedia/packages/psr/network/details/PSRDetailsPageRepository;", "providePSRDetailsPageRepository$packages_release", "(Lcom/expedia/packages/psr/network/details/PSRDetailsPageNetworkDataSource;)Lcom/expedia/packages/psr/network/details/PSRDetailsPageRepository;", "providePSRDetailsPageRepository", "Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductNetworkDataSource;", "Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;", "providePSRMishopUIUpdateProductRepository$packages_release", "(Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductNetworkDataSource;)Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;", "providePSRMishopUIUpdateProductRepository", "Lcom/expedia/packages/psr/network/primers/PSRPrimersNetworkDataSource;", "Lcom/expedia/packages/psr/network/primers/PSRPrimersRepository;", "providesPSRPrimersRepository$packages_release", "(Lcom/expedia/packages/psr/network/primers/PSRPrimersNetworkDataSource;)Lcom/expedia/packages/psr/network/primers/PSRPrimersRepository;", "providesPSRPrimersRepository", "Lla/c;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInput", "providePSRSortAndFilterNetworkDataSource$packages_release", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterNetworkDataSource;", "providePSRSortAndFilterNetworkDataSource", "providePSRSelectPackagesNetworkDataSource$packages_release", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesNetworkDataSource;", "providePSRSelectPackagesNetworkDataSource", "providePSRMishopUIUpdateProductNetworkDataSource$packages_release", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductNetworkDataSource;", "providePSRMishopUIUpdateProductNetworkDataSource", "providePSRDetailsPageNetworkDataSource$packages_release", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/psr/network/details/PSRDetailsPageNetworkDataSource;", "providePSRDetailsPageNetworkDataSource", "providePSRPrimersNetworkDataSource$packages_release", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/psr/network/primers/PSRPrimersNetworkDataSource;", "providePSRPrimersNetworkDataSource", "Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedStateHandlerImpl;", "Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedStateHandler;", "providePackagesSearchResultsFragmentSharedStateHandler", "(Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedStateHandlerImpl;)Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedStateHandler;", "Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedStateManagerImpl;", "Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedStateManager;", "providePackageDetailsPageSharedStateManager", "(Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedStateManagerImpl;)Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedStateManager;", "Lcom/expedia/packages/psr/common/tracking/BasePackagesTrackingImpl;", "Lcom/expedia/packages/psr/common/tracking/BasePackagesTracking;", "providePackagesSearchResultsTrackingImpl$packages_release", "(Lcom/expedia/packages/psr/common/tracking/BasePackagesTrackingImpl;)Lcom/expedia/packages/psr/common/tracking/BasePackagesTracking;", "providePackagesSearchResultsTrackingImpl", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageFragmentViewModelImpl;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageFragmentViewModel;", "providePSRDetailsPageFragmentViewModel$packages_release", "(Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageFragmentViewModelImpl;)Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageFragmentViewModel;", "providePSRDetailsPageFragmentViewModel", "Lcom/expedia/packages/psr/sortAndFilter/tracking/PSRSortAndFilterTrackingImpl;", "Lcom/expedia/packages/psr/sortAndFilter/tracking/PSRSortAndFilterTracking;", "providePSRSortAndFilterTrackingImpl$packages_release", "(Lcom/expedia/packages/psr/sortAndFilter/tracking/PSRSortAndFilterTrackingImpl;)Lcom/expedia/packages/psr/sortAndFilter/tracking/PSRSortAndFilterTracking;", "providePSRSortAndFilterTrackingImpl", "Lcom/expedia/packages/psr/common/tracking/PackagesSearchResultsPageIdentityProvider;", "providePSRPageIdentityProvider", "()Lcom/expedia/packages/psr/common/tracking/PackagesSearchResultsPageIdentityProvider;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "providePSRPageIdentity", "(Lcom/expedia/packages/psr/common/tracking/PackagesSearchResultsPageIdentityProvider;)Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "providePackageDetailsPageIdentity", "Lcom/expedia/packages/psr/common/tracking/PackagesSearchResultsExtensionProviderImpl;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "provideExtensionProvider", "(Lcom/expedia/packages/psr/common/tracking/PackagesSearchResultsExtensionProviderImpl;)Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/packages/psr/search/tracking/PackageSearchResultsScreenTrackingImpl;", "Lcom/expedia/packages/psr/search/tracking/PackageSearchResultsScreenTracking;", "providePackageSearchResultsScreenTracking$packages_release", "(Lcom/expedia/packages/psr/search/tracking/PackageSearchResultsScreenTrackingImpl;)Lcom/expedia/packages/psr/search/tracking/PackageSearchResultsScreenTracking;", "providePackageSearchResultsScreenTracking", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLoggerImpl;", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "providePackageSearchResultsTelemetryLogger$packages_release", "(Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLoggerImpl;)Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "providePackageSearchResultsTelemetryLogger", "Lcom/expedia/packages/hotels/PackagesHotelInfoSiteWidgetManager;", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "provideInfoSiteWidgetManager$packages_release", "(Lcom/expedia/packages/hotels/PackagesHotelInfoSiteWidgetManager;)Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "provideInfoSiteWidgetManager", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "providePageUsableData", "()Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/hotels/search/suggestion/HotelNameSuggestionAdapterViewModel;", "vm", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "pkgSharedViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "provideFilterSearchSuggestionViewModel", "(Lcom/expedia/hotels/search/suggestion/HotelNameSuggestionAdapterViewModel;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/packages/shared/PackagesSharedViewModel;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTrackingImpl;", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "providePageLoadOmnitureTracking", "(Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTrackingImpl;)Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTrackingImpl;", "Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTracking;", "providePackageDetailsPageTracking$packages_release", "(Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTrackingImpl;)Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTracking;", "providePackageDetailsPageTracking", "apolloClient", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;", "providePackagesPrepareCheckoutNetworkDataSource", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "providePackagesPrepareCheckoutRepository", "(Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;)Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "Lcom/expedia/flights/shared/launchers/FlightsLinkLauncherImpl;", "Le52/e1;", "provideFlightsLinkLauncher", "(Lcom/expedia/flights/shared/launchers/FlightsLinkLauncherImpl;)Le52/e1;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "provideFlightsNavigationSource", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandlerImpl;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandler;", "provideFlightCardInterInteractionHandler", "(Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandlerImpl;)Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandler;", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFlightInteractionHandlerImpl;", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFlightInteractionHandler;", "provideChangeFlightInteractionHandler", "(Lcom/expedia/packages/common/udp/handler/flight/ChangeFlightInteractionHandlerImpl;)Lcom/expedia/packages/common/udp/handler/flight/ChangeFlightInteractionHandler;", "Lcom/expedia/packages/common/udp/handler/flight/FlightDetailInteractionHandlerImpl;", "Lcom/expedia/packages/common/udp/handler/flight/FlightDetailInteractionHandler;", "provideFlightDetailInteractionHandler", "(Lcom/expedia/packages/common/udp/handler/flight/FlightDetailInteractionHandlerImpl;)Lcom/expedia/packages/common/udp/handler/flight/FlightDetailInteractionHandler;", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandlerImpl;", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandler;", "provideChangeFareInteractionHandler", "(Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandlerImpl;)Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandler;", "Lvt3/b;", "", "provideChangeFareLoaderSubject", "()Lvt3/b;", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "getNavigationSource", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesSearchResultsFragmentModule {
    public static final int $stable = 8;

    @NotNull
    private final PackagesNavigationSource navigationSource;

    public PackagesSearchResultsFragmentModule(@NotNull PackagesNavigationSource navigationSource) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        this.navigationSource = navigationSource;
    }

    @NotNull
    public final PackagesNavigationSource getNavigationSource() {
        return this.navigationSource;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PackagesNavigationSource packagesNavigationSource() {
        return this.navigationSource;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final ChangeFareInteractionHandler provideChangeFareInteractionHandler(@NotNull ChangeFareInteractionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final C78332b<Boolean> provideChangeFareLoaderSubject() {
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final ChangeFlightInteractionHandler provideChangeFlightInteractionHandler(@NotNull ChangeFlightInteractionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final String provideDeviceIdString() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        return MODEL;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final ExtensionProvider provideExtensionProvider(@NotNull PackagesSearchResultsExtensionProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel(@NotNull HotelNameSuggestionAdapterViewModel vm4, @NotNull StringSource stringSource, @NotNull PackagesSharedViewModel pkgSharedViewModel) {
        Intrinsics.checkNotNullParameter(vm4, "vm");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(pkgSharedViewModel, "pkgSharedViewModel");
        return new PSRFilterSuggestionViewModel(vm4, pkgSharedViewModel, stringSource);
    }

    @PackagesSearchResultsScope
    @NotNull
    public final FlightCardInterInteractionHandler provideFlightCardInterInteractionHandler(@NotNull FlightCardInterInteractionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final FlightDetailInteractionHandler provideFlightDetailInteractionHandler(@NotNull FlightDetailInteractionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final InterfaceC24057e1 provideFlightsLinkLauncher(@NotNull FlightsLinkLauncherImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final FlightsNavigationSource provideFlightsNavigationSource() {
        return this.navigationSource;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final TravelerSelectorFactory provideHotelTravelerSelectorFactory(@NotNull TravelerSelectorFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final InfoSiteWidgetManager provideInfoSiteWidgetManager$packages_release(@NotNull PackagesHotelInfoSiteWidgetManager impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PackageDetailsPageFragmentViewModel providePSRDetailsPageFragmentViewModel$packages_release(@NotNull PackageDetailsPageFragmentViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PSRDetailsPageNetworkDataSource providePSRDetailsPageNetworkDataSource$packages_release(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInput) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new PSRDetailsPageNetworkDataSource(client, contextInput);
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PSRDetailsPageRepository providePSRDetailsPageRepository$packages_release(@NotNull PSRDetailsPageNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new PSRDetailsPageRepositoryImpl(networkDataSource);
    }

    @PackagesSearchResultsScope
    @NotNull
    /* renamed from: providePSRMishopUIUpdateProductNetworkDataSource$packages_release */
    public final PSRMishopUIUpdateProductNetworkDataSource m44400xebb066b8(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInput) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new PSRMishopUIUpdateProductNetworkDataSource(client, contextInput);
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PSRMishopUIUpdateProductRepository providePSRMishopUIUpdateProductRepository$packages_release(@NotNull PSRMishopUIUpdateProductNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new PSRMishopUIUpdateProductRepositoryImpl(networkDataSource);
    }

    @PackagesSearchResultsScope
    @NotNull
    public final UISPrimeData.PageIdentity providePSRPageIdentity(@NotNull PackagesSearchResultsPageIdentityProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl.getPSRPageIdentity();
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PackagesSearchResultsPageIdentityProvider providePSRPageIdentityProvider() {
        return new PackagesSearchResultsPageIdentityProviderImpl();
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PSRPrimersNetworkDataSource providePSRPrimersNetworkDataSource$packages_release(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInput) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new PSRPrimersNetworkDataSource(client, contextInput);
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PSRSelectPackagesNetworkDataSource providePSRSelectPackagesNetworkDataSource$packages_release(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInput) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new PSRSelectPackagesNetworkDataSource(client, contextInput);
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PSRSelectPackagesRepository providePSRSelectPackagesRepository$packages_release(@NotNull PSRSelectPackagesNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new PSRSelectPackagesRepositoryImpl(networkDataSource);
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PSRSortAndFilterNetworkDataSource providePSRSortAndFilterNetworkDataSource$packages_release(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInput) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new PSRSortAndFilterNetworkDataSource(client, contextInput);
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PSRSortAndFilterRepository providePSRSortAndFilterRepository$packages_release(@NotNull PSRSortAndFilterNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new PSRSortAndFilterRepositoryImpl(networkDataSource);
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PSRSortAndFilterTracking providePSRSortAndFilterTrackingImpl$packages_release(@NotNull PSRSortAndFilterTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final UISPrimeData.PageIdentity providePackageDetailsPageIdentity(@NotNull PackagesSearchResultsPageIdentityProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl.getPackageDetailsPageIdentity();
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PackageDetailsPageSharedStateManager providePackageDetailsPageSharedStateManager(@NotNull PackageDetailsPageSharedStateManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PackageDetailsPageTracking providePackageDetailsPageTracking$packages_release(@NotNull PackageDetailsPageTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PackageSearchResultsScreenTracking providePackageSearchResultsScreenTracking$packages_release(@NotNull PackageSearchResultsScreenTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PSRTelemetryLogger providePackageSearchResultsTelemetryLogger$packages_release(@NotNull PSRTelemetryLoggerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PackagesPrepareCheckoutNetworkDataSource providePackagesPrepareCheckoutNetworkDataSource(@NotNull C43325c apolloClient, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull BexApiContextInputProvider contextInput) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new PackagesPrepareCheckoutNetworkDataSource(apolloClient, abstractC80857yM245982b, abstractC80857yM239500d, rx3ApolloSource, contextInput.getContextInput());
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PackagesPrepareCheckoutRepository providePackagesPrepareCheckoutRepository(@NotNull PackagesPrepareCheckoutNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new PackagesPrepareCheckoutRepositoryImpl(networkDataSource);
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PackagesSearchParamsHistoryUtil providePackagesSearchParamsHistoryUtil$packages_release() {
        return PackagesSearchParamsHistoryUtil.INSTANCE;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PSRSortAndFilterSharedStateHandler providePackagesSearchResultsFragmentSharedStateHandler(@NotNull PSRSortAndFilterSharedStateHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final BasePackagesTracking providePackagesSearchResultsTrackingImpl$packages_release(@NotNull BasePackagesTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PackageSearchResultsPageLoadOmnitureTracking providePageLoadOmnitureTracking(@NotNull PackageSearchResultsPageLoadOmnitureTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PageUsableData providePageUsableData() {
        return new PageUsableData();
    }

    @PackagesSearchResultsScope
    @NotNull
    public final TravelerSelectorTracker provideTravelerSelectorTracker(@NotNull FlightTravelerSelectorTracker impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchResultsScope
    @NotNull
    public final PSRPrimersRepository providesPSRPrimersRepository$packages_release(@NotNull PSRPrimersNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new PSRPrimersRepositoryImpl(networkDataSource);
    }
}
