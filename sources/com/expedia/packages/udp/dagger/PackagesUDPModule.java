package com.expedia.packages.udp.dagger;

import android.content.Context;
import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTrackingImpl;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.factory.UDSTypographyFactory;
import com.expedia.bookings.factory.UDSTypographyFactoryImpl;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.details.tracking.FlightsDetailsViewTracking;
import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource;
import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkSource;
import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsRepository;
import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsRepositoryImpl;
import com.expedia.flights.rateDetails.banners.tracking.FlightsBannerCardTracking;
import com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTracking;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTrackingImpl;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTrackingImpl;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProviderImpl;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.packages.checkout.tracking.PackagesPrepareCheckoutTracking;
import com.expedia.packages.checkout.tracking.PackagesPrepareCheckoutTrackingImpl;
import com.expedia.packages.common.udp.handler.flight.ChangeFareInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.ChangeFareInteractionHandlerImpl;
import com.expedia.packages.common.udp.handler.flight.ChangeFlightInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.ChangeFlightInteractionHandlerImpl;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandlerImpl;
import com.expedia.packages.common.udp.handler.flight.FlightDetailInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.FlightDetailInteractionHandlerImpl;
import com.expedia.packages.data.PackagesUdpHotelDetailsData;
import com.expedia.packages.data.PrepareCheckoutData;
import com.expedia.packages.hotels.PackagesHotelInfoSiteWidgetManager;
import com.expedia.packages.network.analytics.MergeMultiItemAnalyticsRepo;
import com.expedia.packages.network.analytics.MergeMultiItemAnalyticsRepoImpl;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutNetworkDataSource;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepositoryImpl;
import com.expedia.packages.network.details.PackagesDetailNetworkDataSource;
import com.expedia.packages.network.details.PackagesDetailRepository;
import com.expedia.packages.network.details.PackagesDetailRepositoryImpl;
import com.expedia.packages.network.save.TripSaveItemNetworkDataSource;
import com.expedia.packages.network.save.TripSaveItemRepository;
import com.expedia.packages.network.save.TripSaveItemRepositoryImpl;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTrackingImpl;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLoggerImpl;
import com.expedia.packages.psr.network.addProduct.PackagesAddProductNetworkDataSource;
import com.expedia.packages.psr.network.addProduct.PackagesAddProductRepository;
import com.expedia.packages.psr.network.addProduct.PackagesAddProductRepositoryImpl;
import com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductNetworkDataSource;
import com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductRepository;
import com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductRepositoryImpl;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductNetworkDataSource;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepository;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepositoryImpl;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidgetViewModel;
import com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidgetViewModelImpl;
import com.expedia.packages.udp.data.BottomPriceSummaryData;
import com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragmentViewModel;
import com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragmentViewModelImpl;
import com.expedia.packages.udp.priceSummary.PackagesPriceTableViewModelFactory;
import com.expedia.packages.udp.priceSummary.PackagesPriceTableViewModelFactoryImpl;
import com.expedia.packages.udp.sponsoredcontent.PackagesUDPSponsoredContentMapper;
import com.expedia.packages.udp.sponsoredcontent.PackagesUDPSponsoredContentMapperImpl;
import com.expedia.packages.udp.tracking.PackagesUDPExtensionProviderImpl;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import com.expedia.packages.udp.tracking.PackagesUDPTrackingImpl;
import com.expedia.packages.udp.tracking.PackagesUDPTrackingV2;
import com.expedia.packages.udp.tracking.PackagesUDPTrackingV2Impl;
import com.expedia.packages.udp.tracking.PackagesUdpPageLoadTracking;
import com.expedia.packages.udp.tracking.PackagesUdpPageLoadTrackingImpl;
import e43.C23948c;
import ih1.C34619c;
import jh1.LXCarouselDataModel;
import kotlin.Metadata;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import r72.InterfaceC63813b;
import sk.ActivityCrossSellQuery;
import tz2.InterfaceC74590v;
import ut3.C76443a;
import vs3.C78305b;
import vt3.C78332b;
import ws3.AbstractC80857y;

/* compiled from: PackagesUDPModule.kt */
@Metadata(m122959d1 = {"\u0000Ò\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010'\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\b+\u0010,J'\u00101\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020#H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b6\u00107J\u0017\u0010<\u001a\u0002092\u0006\u00104\u001a\u000208H\u0001¢\u0006\u0004\b:\u0010;J/\u0010F\u001a\u00020E2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020CH\u0007¢\u0006\u0004\bF\u0010GJ'\u0010H\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020#H\u0007¢\u0006\u0004\bH\u0010IJ\u000f\u0010K\u001a\u00020JH\u0007¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0002H\u0007¢\u0006\u0004\bM\u0010NJ/\u0010P\u001a\u00020O2\u0006\u0010>\u001a\u00020=2\u0006\u0010D\u001a\u00020C2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0007¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020R2\u0006\u00104\u001a\u00020OH\u0007¢\u0006\u0004\bS\u0010TJ\u0017\u0010W\u001a\u00020V2\u0006\u00104\u001a\u00020UH\u0007¢\u0006\u0004\bW\u0010XJG\u0010_\u001a\u00020^2\u0006\u0010Z\u001a\u00020Y2\u0006\u0010>\u001a\u00020=2\u0006\u0010D\u001a\u00020C2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\u0006\u0010[\u001a\u00020V2\u0006\u0010]\u001a\u00020\\H\u0007¢\u0006\u0004\b_\u0010`J\u0017\u0010b\u001a\u00020a2\u0006\u00104\u001a\u00020OH\u0007¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020d2\u0006\u00104\u001a\u00020OH\u0007¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020C2\u0006\u00104\u001a\u00020gH\u0007¢\u0006\u0004\bh\u0010iJ\u0017\u0010o\u001a\u00020l2\u0006\u0010k\u001a\u00020jH\u0001¢\u0006\u0004\bm\u0010nJ\u0015\u0010r\u001a\b\u0012\u0004\u0012\u00020q0pH\u0007¢\u0006\u0004\br\u0010sJ\u0015\u0010u\u001a\b\u0012\u0004\u0012\u00020t0pH\u0007¢\u0006\u0004\bu\u0010sJ'\u0010w\u001a\u00020v2\u0006\u0010>\u001a\u00020=2\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020CH\u0007¢\u0006\u0004\bw\u0010xJ\u000f\u0010z\u001a\u00020yH\u0007¢\u0006\u0004\bz\u0010{J\u0015\u0010}\u001a\b\u0012\u0004\u0012\u00020|0pH\u0007¢\u0006\u0004\b}\u0010sJ+\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u0006\u0010~\u001a\u00020!2\u0006\u0010\u007f\u001a\u00020.2\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001c\u0010\u0084\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0015\u001a\u00030\u0080\u0001H\u0007¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001Jv\u0010\u0093\u0001\u001a\u00030\u0092\u00012\u000f\b\u0001\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020|0p2\b\u0010\u0087\u0001\u001a\u00030\u0083\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0017\b\u0001\u0010\u008a\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00010\u0088\u00010p2\u0007\u0010\u008b\u0001\u001a\u00020O2\b\u0010\u008d\u0001\u001a\u00030\u008c\u00012\b\u0010\u008f\u0001\u001a\u00030\u008e\u00012\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001H\u0007¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001f\u0010\u0095\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00010\u0088\u00010pH\u0007¢\u0006\u0005\b\u0095\u0001\u0010sJ\u001c\u0010\u0098\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u0096\u0001\u001a\u00020lH\u0007¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001c\u0010\u009c\u0001\u001a\u00030\u009b\u00012\u0007\u00104\u001a\u00030\u009a\u0001H\u0007¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J:\u0010£\u0001\u001a\u00030¢\u00012\b\u0010\u009f\u0001\u001a\u00030\u009e\u00012\b\u0010¡\u0001\u001a\u00030 \u00012\u0007\u0010\u008b\u0001\u001a\u00020O2\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001H\u0007¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0013\u0010¦\u0001\u001a\u00030¥\u0001H\u0007¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001b\u0010©\u0001\u001a\u00030¨\u00012\u0006\u00104\u001a\u00020?H\u0007¢\u0006\u0006\b©\u0001\u0010ª\u0001J3\u0010¬\u0001\u001a\u00030«\u00012\u0006\u0010>\u001a\u00020=2\u0006\u0010D\u001a\u00020C2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0007¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001c\u0010°\u0001\u001a\u00030¯\u00012\u0007\u00104\u001a\u00030®\u0001H\u0007¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001c\u0010´\u0001\u001a\u00030³\u00012\u0007\u00104\u001a\u00030²\u0001H\u0007¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u001c\u0010¸\u0001\u001a\u00030·\u00012\u0007\u00104\u001a\u00030¶\u0001H\u0007¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u001c\u0010¾\u0001\u001a\u00030»\u00012\u0007\u00104\u001a\u00030º\u0001H\u0001¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u001c\u0010Á\u0001\u001a\u00030À\u00012\u0007\u00104\u001a\u00030¿\u0001H\u0007¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u001c\u0010Å\u0001\u001a\u00030Ä\u00012\u0007\u00104\u001a\u00030Ã\u0001H\u0007¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u001c\u0010É\u0001\u001a\u00030È\u00012\u0007\u00104\u001a\u00030Ç\u0001H\u0007¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u001c\u0010Í\u0001\u001a\u00030Ì\u00012\u0007\u00104\u001a\u00030Ë\u0001H\u0007¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\u0018\u0010Ð\u0001\u001a\t\u0012\u0005\u0012\u00030Ï\u00010pH\u0007¢\u0006\u0005\bÐ\u0001\u0010sJ\u001d\u0010Ô\u0001\u001a\u00030Ó\u00012\b\u0010Ò\u0001\u001a\u00030Ñ\u0001H\u0007¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J\u001c\u0010Ø\u0001\u001a\u00030×\u00012\u0007\u00104\u001a\u00030Ö\u0001H\u0007¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u001d\u0010Ý\u0001\u001a\u00030Ü\u00012\b\u0010Û\u0001\u001a\u00030Ú\u0001H\u0007¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J+\u0010ä\u0001\u001a\u0011\u0012\u0005\u0012\u00030â\u0001\u0012\u0005\u0012\u00030ã\u00010á\u00012\b\u0010à\u0001\u001a\u00030ß\u0001H\u0007¢\u0006\u0006\bä\u0001\u0010å\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010æ\u0001¨\u0006ç\u0001"}, m122960d2 = {"Lcom/expedia/packages/udp/dagger/PackagesUDPModule;", "", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "navigationSource", "<init>", "(Lcom/expedia/packages/shared/PackagesNavigationSource;)V", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/factory/UDSTypographyFactory;", "provideUdsTypographyFactory", "(Landroid/content/Context;)Lcom/expedia/bookings/factory/UDSTypographyFactory;", "Lcom/expedia/packages/network/details/PackagesDetailNetworkDataSource;", "detailNetworkDataSource", "Lcom/expedia/packages/network/details/PackagesDetailRepository;", "providePackagesDetailRepository", "(Lcom/expedia/packages/network/details/PackagesDetailNetworkDataSource;)Lcom/expedia/packages/network/details/PackagesDetailRepository;", "Lcom/expedia/packages/network/save/TripSaveItemNetworkDataSource;", "Lcom/expedia/packages/network/save/TripSaveItemRepository;", "provideTripSaveItemRepository", "(Lcom/expedia/packages/network/save/TripSaveItemNetworkDataSource;)Lcom/expedia/packages/network/save/TripSaveItemRepository;", "Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductNetworkDataSource;", "networkDataSource", "Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;", "providePSRMishopUIUpdateProductRepository", "(Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductNetworkDataSource;)Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;", "Lcom/expedia/packages/psr/network/addProduct/PackagesAddProductNetworkDataSource;", "Lcom/expedia/packages/psr/network/addProduct/PackagesAddProductRepository;", "provideAddProductRepository", "(Lcom/expedia/packages/psr/network/addProduct/PackagesAddProductNetworkDataSource;)Lcom/expedia/packages/psr/network/addProduct/PackagesAddProductRepository;", "Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductNetworkDataSource;", "Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductRepository;", "provideRemoveProductRepository", "(Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductNetworkDataSource;)Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductRepository;", "Lla/c;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInput", "providePSRMishopUIUpdateProductNetworkDataSource$packages_release", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductNetworkDataSource;", "providePSRMishopUIUpdateProductNetworkDataSource", "providePackagesAddProductNetworkDataSource$packages_release", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/psr/network/addProduct/PackagesAddProductNetworkDataSource;", "providePackagesAddProductNetworkDataSource", "providePackagesRemoveProductNetworkDataSource$packages_release", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductNetworkDataSource;", "providePackagesRemoveProductNetworkDataSource", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3Apollo", "contextInputProvider", "providePackagesDetailNetworkDataSource", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/network/details/PackagesDetailNetworkDataSource;", "Lcom/expedia/packages/udp/sponsoredcontent/PackagesUDPSponsoredContentMapperImpl;", "impl", "Lcom/expedia/packages/udp/sponsoredcontent/PackagesUDPSponsoredContentMapper;", "providePackageUDPSponsoredContentContextMapper", "(Lcom/expedia/packages/udp/sponsoredcontent/PackagesUDPSponsoredContentMapperImpl;)Lcom/expedia/packages/udp/sponsoredcontent/PackagesUDPSponsoredContentMapper;", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLoggerImpl;", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "providePackageSearchResultsTelemetryLogger$packages_release", "(Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLoggerImpl;)Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "providePackageSearchResultsTelemetryLogger", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "packagesPageIdentityProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/flights/results/sponsoredContent/tracking/InterstitialAdTracking;", "provideInterstitialAdTracking", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)Lcom/expedia/flights/results/sponsoredContent/tracking/InterstitialAdTracking;", "provideTripSaveNetworkDataSource", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/network/save/TripSaveItemNetworkDataSource;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "provideFlightsNavigationSource", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "providePackagesNavigationSource", "()Lcom/expedia/packages/shared/PackagesNavigationSource;", "Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;", "providePackagesUDPTracking", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;)Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;", "Lcom/expedia/flights/details/tracking/FlightsDetailsViewTracking;", "provideFlightsDetailsViewTracking", "(Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;)Lcom/expedia/flights/details/tracking/FlightsDetailsViewTracking;", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTrackingImpl;", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "providePageLoadOmnitureTracking", "(Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTrackingImpl;)Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "appAnalytics", "pageLoadOmnitureTracking", "Ltz2/v;", "clickstreamTracking", "Lcom/expedia/packages/udp/tracking/PackagesUDPTrackingV2;", "providePackagesUDPTrackingV2", "(Lcom/expedia/analytics/legacy/AppAnalytics;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;Ltz2/v;)Lcom/expedia/packages/udp/tracking/PackagesUDPTrackingV2;", "Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "provideFlightsMessagingCardTracking", "(Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;)Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "Lcom/expedia/flights/rateDetails/banners/tracking/FlightsBannerCardTracking;", "provideFlightsBannerCardTracking", "(Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;)Lcom/expedia/flights/rateDetails/banners/tracking/FlightsBannerCardTracking;", "Lcom/expedia/packages/udp/tracking/PackagesUDPExtensionProviderImpl;", "provideExtensionProvider", "(Lcom/expedia/packages/udp/tracking/PackagesUDPExtensionProviderImpl;)Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "pkgSharedViewModel", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "provideFlightsSharedViewModel$packages_release", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;)Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "provideFlightsSharedViewModel", "Lvt3/b;", "Lcom/expedia/packages/data/PackagesUdpHotelDetailsData;", "providePackagesHotelDetailsDataSubject", "()Lvt3/b;", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "provideChangeHotelSubject", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "provideCustomerNotificationTracking", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "Lmd0/xx1;", "provideExpLineOfBusiness", "()Lmd0/xx1;", "Lcom/expedia/packages/udp/data/BottomPriceSummaryData;", "provideBottomPriceSummarySubject", "apolloClient", "rx3ApolloSource", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;", "providePackagesPrepareCheckoutNetworkDataSource", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "providePackagesPrepareCheckoutRepository", "(Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;)Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "bottomPriceSummarySubject", "checkoutRepository", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/packages/data/PrepareCheckoutData;", "communicateCheckoutStateSubject", "pkgUDPTracking", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "packagesErrorDetails", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModel;", "providePackagesUDPBottomPriceSummaryWidgetViewModel", "(Lvt3/b;Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;Lcom/expedia/packages/shared/PackagesNavigationSource;Lvt3/b;Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;Lcom/expedia/packages/statemanagers/PackagesErrorDetails;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/tnl/TnLEvaluator;)Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModel;", "provideCommunicateCheckoutStateSubject", "sharedViewModel", "Lcom/expedia/flights/search/FlightsSearchHandler;", "provideSearchHandler", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;)Lcom/expedia/flights/search/FlightsSearchHandler;", "Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragmentViewModelImpl;", "Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragmentViewModel;", "providePackagesPriceSummaryFragmentViewModel", "(Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragmentViewModelImpl;)Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragmentViewModel;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "resourceSource", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "drawableFinder", "Lcom/expedia/packages/udp/priceSummary/PackagesPriceTableViewModelFactory;", "providePackagesPriceTableViewModelFactory", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;Lcom/expedia/bookings/tnl/TnLEvaluator;)Lcom/expedia/packages/udp/priceSummary/PackagesPriceTableViewModelFactory;", "Le43/c;", "provideEGPriceTableItemViewFactory", "()Le43/c;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "providePageIdentity", "(Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;)Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/expedia/packages/checkout/tracking/PackagesPrepareCheckoutTracking;", "providePrepareCkoTracking", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;)Lcom/expedia/packages/checkout/tracking/PackagesPrepareCheckoutTracking;", "Lcom/expedia/packages/udp/tracking/PackagesUdpPageLoadTrackingImpl;", "Lcom/expedia/packages/udp/tracking/PackagesUdpPageLoadTracking;", "providePackagesUdpPageLoadTracking", "(Lcom/expedia/packages/udp/tracking/PackagesUdpPageLoadTrackingImpl;)Lcom/expedia/packages/udp/tracking/PackagesUdpPageLoadTracking;", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTrackingImpl;", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "provideStepIndicatorTracking", "(Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTrackingImpl;)Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProviderImpl;", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "provideFlightsPageIdentityProvider", "(Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProviderImpl;)Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "Lcom/expedia/packages/hotels/PackagesHotelInfoSiteWidgetManager;", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "provideInfoSiteWidgetManager$packages_release", "(Lcom/expedia/packages/hotels/PackagesHotelInfoSiteWidgetManager;)Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "provideInfoSiteWidgetManager", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandlerImpl;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandler;", "provideFlightCardInterInteractionHandler", "(Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandlerImpl;)Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandler;", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFlightInteractionHandlerImpl;", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFlightInteractionHandler;", "provideChangeFlightInteractionHandler", "(Lcom/expedia/packages/common/udp/handler/flight/ChangeFlightInteractionHandlerImpl;)Lcom/expedia/packages/common/udp/handler/flight/ChangeFlightInteractionHandler;", "Lcom/expedia/packages/common/udp/handler/flight/FlightDetailInteractionHandlerImpl;", "Lcom/expedia/packages/common/udp/handler/flight/FlightDetailInteractionHandler;", "provideFlightDetailInteractionHandler", "(Lcom/expedia/packages/common/udp/handler/flight/FlightDetailInteractionHandlerImpl;)Lcom/expedia/packages/common/udp/handler/flight/FlightDetailInteractionHandler;", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandlerImpl;", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandler;", "provideChangeFareInteractionHandler", "(Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandlerImpl;)Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandler;", "", "provideChangeFareLoaderSubject", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepositoryImpl;", "flightsAncillaryDetailsRepositoryImpl", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepository;", "provideFlightAncillaryDetailsRepository", "(Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepositoryImpl;)Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepository;", "Lcom/expedia/packages/network/analytics/MergeMultiItemAnalyticsRepoImpl;", "Lcom/expedia/packages/network/analytics/MergeMultiItemAnalyticsRepo;", "provideMergeMultiItemAnalyticsRepo", "(Lcom/expedia/packages/network/analytics/MergeMultiItemAnalyticsRepoImpl;)Lcom/expedia/packages/network/analytics/MergeMultiItemAnalyticsRepo;", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsNetworkDataSource;", "flightsAncillaryDetailsNetworkDataSource", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsNetworkSource;", "provideFlightsAncillaryDetailsNetworkDataSource", "(Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsNetworkDataSource;)Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsNetworkSource;", "Lih1/c;", "lxUdpCarouselDataMapper", "Lr72/b;", "Lsk/a$e;", "Ljh1/g;", "provideLXCarouselUDPMapper", "(Lih1/c;)Lr72/b;", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesUDPModule {
    public static final int $stable = 8;

    @NotNull
    private final PackagesNavigationSource navigationSource;

    public PackagesUDPModule(@NotNull PackagesNavigationSource navigationSource) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        this.navigationSource = navigationSource;
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesAddProductRepository provideAddProductRepository(@NotNull PackagesAddProductNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new PackagesAddProductRepositoryImpl(networkDataSource);
    }

    @PackagesUDPScope
    @NotNull
    public final C78332b<BottomPriceSummaryData> provideBottomPriceSummarySubject() {
        C78332b<BottomPriceSummaryData> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @PackagesUDPScope
    @NotNull
    public final ChangeFareInteractionHandler provideChangeFareInteractionHandler(@NotNull ChangeFareInteractionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final C78332b<Boolean> provideChangeFareLoaderSubject() {
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @PackagesUDPScope
    @NotNull
    public final ChangeFlightInteractionHandler provideChangeFlightInteractionHandler(@NotNull ChangeFlightInteractionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final C78332b<MultiItemSessionInfo> provideChangeHotelSubject() {
        C78332b<MultiItemSessionInfo> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @PackagesUDPScope
    @NotNull
    public final C78332b<EGResult<PrepareCheckoutData>> provideCommunicateCheckoutStateSubject() {
        C78332b<EGResult<PrepareCheckoutData>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @PackagesUDPScope
    @JvmSuppressWildcards
    @NotNull
    public final CustomerNotificationTracking provideCustomerNotificationTracking(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        return new CustomerNotificationTrackingImpl(uisPrimeTracking, parentViewProvider, extensionProvider);
    }

    @PackagesUDPScope
    @NotNull
    public final C23948c provideEGPriceTableItemViewFactory() {
        return new C23948c();
    }

    @PackagesUDPScope
    @NotNull
    public final xx1 provideExpLineOfBusiness() {
        return xx1.f206409m;
    }

    @PackagesUDPScope
    @NotNull
    public final ExtensionProvider provideExtensionProvider(@NotNull PackagesUDPExtensionProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final FlightsAncillaryDetailsRepository provideFlightAncillaryDetailsRepository(@NotNull FlightsAncillaryDetailsRepositoryImpl flightsAncillaryDetailsRepositoryImpl) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDetailsRepositoryImpl, "flightsAncillaryDetailsRepositoryImpl");
        return flightsAncillaryDetailsRepositoryImpl;
    }

    @PackagesUDPScope
    @NotNull
    public final FlightCardInterInteractionHandler provideFlightCardInterInteractionHandler(@NotNull FlightCardInterInteractionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final FlightDetailInteractionHandler provideFlightDetailInteractionHandler(@NotNull FlightDetailInteractionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final FlightsAncillaryDetailsNetworkSource provideFlightsAncillaryDetailsNetworkDataSource(@NotNull FlightsAncillaryDetailsNetworkDataSource flightsAncillaryDetailsNetworkDataSource) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDetailsNetworkDataSource, "flightsAncillaryDetailsNetworkDataSource");
        return flightsAncillaryDetailsNetworkDataSource;
    }

    @PackagesUDPScope
    @NotNull
    public final FlightsBannerCardTracking provideFlightsBannerCardTracking(@NotNull PackagesUDPTracking impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final FlightsDetailsViewTracking provideFlightsDetailsViewTracking(@NotNull PackagesUDPTracking impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final FlightsMessagingCardTracking provideFlightsMessagingCardTracking(@NotNull PackagesUDPTracking impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final FlightsNavigationSource provideFlightsNavigationSource() {
        return this.navigationSource;
    }

    @PackagesUDPScope
    @NotNull
    public final FlightsPageIdentityProvider provideFlightsPageIdentityProvider(@NotNull FlightsPageIdentityProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final FlightsSharedViewModel provideFlightsSharedViewModel$packages_release(@NotNull PackagesSharedViewModel pkgSharedViewModel) {
        Intrinsics.checkNotNullParameter(pkgSharedViewModel, "pkgSharedViewModel");
        return pkgSharedViewModel;
    }

    @PackagesUDPScope
    @NotNull
    public final InfoSiteWidgetManager provideInfoSiteWidgetManager$packages_release(@NotNull PackagesHotelInfoSiteWidgetManager impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final InterstitialAdTracking provideInterstitialAdTracking(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull PackagesPageIdentityProvider packagesPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(packagesPageIdentityProvider, "packagesPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        return new InterstitialAdTrackingImpl(uisPrimeTracking, packagesPageIdentityProvider, parentViewProvider, extensionProvider);
    }

    @PackagesUDPScope
    @NotNull
    public final InterfaceC63813b<ActivityCrossSellQuery.Data, LXCarouselDataModel> provideLXCarouselUDPMapper(@NotNull C34619c lxUdpCarouselDataMapper) {
        Intrinsics.checkNotNullParameter(lxUdpCarouselDataMapper, "lxUdpCarouselDataMapper");
        return lxUdpCarouselDataMapper;
    }

    @PackagesUDPScope
    @NotNull
    public final MergeMultiItemAnalyticsRepo provideMergeMultiItemAnalyticsRepo(@NotNull MergeMultiItemAnalyticsRepoImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    /* renamed from: providePSRMishopUIUpdateProductNetworkDataSource$packages_release */
    public final PSRMishopUIUpdateProductNetworkDataSource m44659xebb066b8(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInput) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new PSRMishopUIUpdateProductNetworkDataSource(client, contextInput);
    }

    @PackagesUDPScope
    @NotNull
    public final PSRMishopUIUpdateProductRepository providePSRMishopUIUpdateProductRepository(@NotNull PSRMishopUIUpdateProductNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new PSRMishopUIUpdateProductRepositoryImpl(networkDataSource);
    }

    @PackagesUDPScope
    @NotNull
    public final PSRTelemetryLogger providePackageSearchResultsTelemetryLogger$packages_release(@NotNull PSRTelemetryLoggerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesUDPSponsoredContentMapper providePackageUDPSponsoredContentContextMapper(@NotNull PackagesUDPSponsoredContentMapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesAddProductNetworkDataSource providePackagesAddProductNetworkDataSource$packages_release(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInput) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new PackagesAddProductNetworkDataSource(client, contextInput);
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesDetailNetworkDataSource providePackagesDetailNetworkDataSource(@NotNull C43325c client, @NotNull Rx3ApolloSource rx3Apollo, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(rx3Apollo, "rx3Apollo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new PackagesDetailNetworkDataSource(client, abstractC80857yM245982b, abstractC80857yM239500d, contextInputProvider, rx3Apollo);
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesDetailRepository providePackagesDetailRepository(@NotNull PackagesDetailNetworkDataSource detailNetworkDataSource) {
        Intrinsics.checkNotNullParameter(detailNetworkDataSource, "detailNetworkDataSource");
        return new PackagesDetailRepositoryImpl(detailNetworkDataSource);
    }

    @PackagesUDPScope
    @NotNull
    public final C78332b<PackagesUdpHotelDetailsData> providePackagesHotelDetailsDataSubject() {
        C78332b<PackagesUdpHotelDetailsData> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @PackagesUDPScope
    @NotNull
    /* renamed from: providePackagesNavigationSource, reason: from getter */
    public final PackagesNavigationSource getNavigationSource() {
        return this.navigationSource;
    }

    @PackagesUDPScope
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

    @PackagesUDPScope
    @NotNull
    public final PackagesPrepareCheckoutRepository providePackagesPrepareCheckoutRepository(@NotNull PackagesPrepareCheckoutNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new PackagesPrepareCheckoutRepositoryImpl(networkDataSource);
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesPriceSummaryFragmentViewModel providePackagesPriceSummaryFragmentViewModel(@NotNull PackagesPriceSummaryFragmentViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesPriceTableViewModelFactory providePackagesPriceTableViewModelFactory(@NotNull IFetchResources resourceSource, @NotNull NamedDrawableFinder drawableFinder, @NotNull PackagesUDPTracking pkgUDPTracking, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(resourceSource, "resourceSource");
        Intrinsics.checkNotNullParameter(drawableFinder, "drawableFinder");
        Intrinsics.checkNotNullParameter(pkgUDPTracking, "pkgUDPTracking");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        return new PackagesPriceTableViewModelFactoryImpl(resourceSource, drawableFinder, pkgUDPTracking, tnLEvaluator);
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesRemoveProductNetworkDataSource providePackagesRemoveProductNetworkDataSource$packages_release(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInput) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new PackagesRemoveProductNetworkDataSource(client, contextInput);
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesUDPBottomPriceSummaryWidgetViewModel providePackagesUDPBottomPriceSummaryWidgetViewModel(@NotNull C78332b<BottomPriceSummaryData> bottomPriceSummarySubject, @NotNull PackagesPrepareCheckoutRepository checkoutRepository, @NotNull PackagesNavigationSource navigationSource, @NotNull C78332b<EGResult<PrepareCheckoutData>> communicateCheckoutStateSubject, @NotNull PackagesUDPTracking pkgUDPTracking, @NotNull PackagesErrorDetails packagesErrorDetails, @NotNull StringSource stringSource, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(bottomPriceSummarySubject, "bottomPriceSummarySubject");
        Intrinsics.checkNotNullParameter(checkoutRepository, "checkoutRepository");
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        Intrinsics.checkNotNullParameter(communicateCheckoutStateSubject, "communicateCheckoutStateSubject");
        Intrinsics.checkNotNullParameter(pkgUDPTracking, "pkgUDPTracking");
        Intrinsics.checkNotNullParameter(packagesErrorDetails, "packagesErrorDetails");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        return new PackagesUDPBottomPriceSummaryWidgetViewModelImpl(bottomPriceSummarySubject, checkoutRepository, navigationSource, communicateCheckoutStateSubject, pkgUDPTracking, packagesErrorDetails, stringSource, tnLEvaluator);
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesUDPTracking providePackagesUDPTracking(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull ExtensionProvider extensionProvider, @NotNull PackagesPageIdentityProvider packagesPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(packagesPageIdentityProvider, "packagesPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        return new PackagesUDPTrackingImpl(uisPrimeTracking, extensionProvider, packagesPageIdentityProvider, parentViewProvider);
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesUDPTrackingV2 providePackagesUDPTrackingV2(@NotNull AppAnalytics appAnalytics, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull ExtensionProvider extensionProvider, @NotNull PackagesPageIdentityProvider packagesPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider, @NotNull PackageSearchResultsPageLoadOmnitureTracking pageLoadOmnitureTracking, @NotNull InterfaceC74590v clickstreamTracking) {
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(packagesPageIdentityProvider, "packagesPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(pageLoadOmnitureTracking, "pageLoadOmnitureTracking");
        Intrinsics.checkNotNullParameter(clickstreamTracking, "clickstreamTracking");
        return new PackagesUDPTrackingV2Impl(appAnalytics, uisPrimeTracking, extensionProvider, packagesPageIdentityProvider, parentViewProvider, pageLoadOmnitureTracking, clickstreamTracking);
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesUdpPageLoadTracking providePackagesUdpPageLoadTracking(@NotNull PackagesUdpPageLoadTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final UISPrimeData.PageIdentity providePageIdentity(@NotNull PackagesPageIdentityProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl.getRateDetailsPageIdentity();
    }

    @PackagesUDPScope
    @NotNull
    public final PackageSearchResultsPageLoadOmnitureTracking providePageLoadOmnitureTracking(@NotNull PackageSearchResultsPageLoadOmnitureTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesPrepareCheckoutTracking providePrepareCkoTracking(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull ExtensionProvider extensionProvider, @NotNull PackagesPageIdentityProvider packagesPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(packagesPageIdentityProvider, "packagesPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        return new PackagesPrepareCheckoutTrackingImpl(uisPrimeTracking, extensionProvider, packagesPageIdentityProvider, parentViewProvider);
    }

    @PackagesUDPScope
    @NotNull
    public final PackagesRemoveProductRepository provideRemoveProductRepository(@NotNull PackagesRemoveProductNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new PackagesRemoveProductRepositoryImpl(networkDataSource);
    }

    @PackagesUDPScope
    @NotNull
    public final FlightsSearchHandler provideSearchHandler(@NotNull FlightsSharedViewModel sharedViewModel) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        return sharedViewModel.getSearchHandler();
    }

    @PackagesUDPScope
    @NotNull
    public final StepIndicatorTracking provideStepIndicatorTracking(@NotNull StepIndicatorTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesUDPScope
    @NotNull
    public final TripSaveItemRepository provideTripSaveItemRepository(@NotNull TripSaveItemNetworkDataSource detailNetworkDataSource) {
        Intrinsics.checkNotNullParameter(detailNetworkDataSource, "detailNetworkDataSource");
        return new TripSaveItemRepositoryImpl(detailNetworkDataSource);
    }

    @PackagesUDPScope
    @NotNull
    public final TripSaveItemNetworkDataSource provideTripSaveNetworkDataSource(@NotNull C43325c client, @NotNull Rx3ApolloSource rx3Apollo, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(rx3Apollo, "rx3Apollo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new TripSaveItemNetworkDataSource(client, abstractC80857yM245982b, abstractC80857yM239500d, contextInputProvider, rx3Apollo);
    }

    @PackagesUDPScope
    @NotNull
    public final UDSTypographyFactory provideUdsTypographyFactory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new UDSTypographyFactoryImpl(context);
    }
}
