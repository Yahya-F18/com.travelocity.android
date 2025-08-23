package com.expedia.flights.rateDetails.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.flights.details.tracking.FlightsDetailsViewTracking;
import com.expedia.flights.details.tracking.FlightsFareChoiceTracking;
import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource;
import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkSource;
import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsRepository;
import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsRepositoryImpl;
import com.expedia.flights.network.details.FlightsRateDetailsNetworkDataSource;
import com.expedia.flights.network.details.FlightsRateDetailsRepository;
import com.expedia.flights.network.details.FlightsRateDetailsRepositoryImpl;
import com.expedia.flights.rateDetails.FlightsRateDetailsViewModel;
import com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl;
import com.expedia.flights.rateDetails.banners.tracking.FlightsBannerCardTracking;
import com.expedia.flights.rateDetails.brandPolicies.BrandPoliciesData;
import com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingUseCase;
import com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking;
import com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager;
import com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManagerImpl;
import com.expedia.flights.rateDetails.tracking.FlightRateDetailsStepIndicatorTracking;
import com.expedia.flights.rateDetails.tracking.FlightRateDetailsStepIndicatorTrackingImpl;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTrackingImpl;
import com.expedia.flights.search.FlightsJourneyContinuationIdGraphqlRepo;
import com.expedia.flights.search.IFlightsJourneyContinuationIdGraphqlRepo;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTrackingImpl;
import com.expedia.flights.shared.imageLoader.PicassoImageLoader;
import com.expedia.flights.shared.imageLoader.PicassoImageLoaderImpl;
import com.expedia.flights.shared.styling.FlightsBadgeStyleSource;
import com.expedia.flights.shared.styling.FlightsBadgeStyleSourceProvider;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expedia.flights.shared.tracking.FlightsPageLoadOmnitureTracking;
import com.expedia.flights.shared.tracking.MergeTraces;
import com.expedia.flights.shared.tracking.MergeTracesImpl;
import com.expedia.flights.shared.tracking.RateDetailsExtensionProviderImpl;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPlacard;
import p415lq.FlightsPriceSummary;
import p573rf.AndroidFlightsRateDetailFlightsDetailLoadedQuery;
import ut3.C76443a;
import vs3.C78305b;
import vt3.C78331a;
import vt3.C78332b;
import ws3.AbstractC80857y;

/* compiled from: FlightsRateDetailsModule.kt */
@Metadata(m122959d1 = {"\u0000à\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+H\u0007¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\b\u0012\u0004\u0012\u0002000/H\u0007¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\b\u0012\u0004\u0012\u0002000+H\u0007¢\u0006\u0004\b3\u0010.J!\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000200040/H\u0007¢\u0006\u0004\b6\u00102J\u000f\u00108\u001a\u000207H\u0007¢\u0006\u0004\b8\u00109J\u0017\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0004\b=\u0010>J?\u0010K\u001a\u00020:2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020IH\u0007¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020M2\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020AH\u0007¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020R2\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020U2\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020I2\u0006\u0010\u0005\u001a\u00020XH\u0007¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\\2\u0006\u0010\u0005\u001a\u00020[H\u0007¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020_2\u0006\u0010\u0005\u001a\u00020EH\u0007¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020c2\u0006\u0010\u0005\u001a\u00020bH\u0007¢\u0006\u0004\bd\u0010eJ\u0017\u0010h\u001a\u00020g2\u0006\u0010\u0005\u001a\u00020fH\u0007¢\u0006\u0004\bh\u0010iJ\u0015\u0010k\u001a\b\u0012\u0004\u0012\u00020j0/H\u0007¢\u0006\u0004\bk\u00102J\u001d\u0010n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010m0l0/H\u0007¢\u0006\u0004\bn\u00102J\u0015\u0010p\u001a\b\u0012\u0004\u0012\u00020o0/H\u0007¢\u0006\u0004\bp\u00102J+\u0010u\u001a\u001e\u0012\u0004\u0012\u00020r\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010s0qH\u0007¢\u0006\u0004\bu\u0010vJ'\u0010}\u001a\u00020|2\u0006\u0010w\u001a\u00020\t2\u0006\u0010y\u001a\u00020x2\u0006\u0010{\u001a\u00020zH\u0007¢\u0006\u0004\b}\u0010~R%\u0010\u0080\u0001\u001a\u0010\u0012\f\u0012\n \u007f*\u0004\u0018\u00010,0,0+8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0082\u0001"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/dagger/FlightsRateDetailsModule;", "", "<init>", "()V", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsViewModelImpl;", "impl", "Landroidx/lifecycle/d1;", "provideFlightsRateDetailsViewModel", "(Lcom/expedia/flights/rateDetails/FlightsRateDetailsViewModelImpl;)Landroidx/lifecycle/d1;", "Lla/c;", "client", "Lcom/expedia/flights/network/details/FlightsRateDetailsNetworkDataSource;", "provideFlightsRateDetailsNetworkDataSource", "(Lla/c;)Lcom/expedia/flights/network/details/FlightsRateDetailsNetworkDataSource;", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsNetworkDataSource;", "flightsAncillaryDetailsNetworkDataSource", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsNetworkSource;", "provideFlightsAncillaryDetailsNetworkDataSource", "(Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsNetworkDataSource;)Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsNetworkSource;", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepositoryImpl;", "flightsAncillaryDetailsRepositoryImpl", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepository;", "provideFlightAncillaryDetailsRepository", "(Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepositoryImpl;)Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepository;", "Lcom/expedia/flights/network/details/FlightsRateDetailsRepositoryImpl;", "Lcom/expedia/flights/network/details/FlightsRateDetailsRepository;", "provideFlightsRateDetailsRepository", "(Lcom/expedia/flights/network/details/FlightsRateDetailsRepositoryImpl;)Lcom/expedia/flights/network/details/FlightsRateDetailsRepository;", "Lcom/expedia/flights/shared/imageLoader/PicassoImageLoaderImpl;", "Lcom/expedia/flights/shared/imageLoader/PicassoImageLoader;", "provideImageLoader", "(Lcom/expedia/flights/shared/imageLoader/PicassoImageLoaderImpl;)Lcom/expedia/flights/shared/imageLoader/PicassoImageLoader;", "Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManagerImpl;", "Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManager;", "provideBottomPriceSummaryManager", "(Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManagerImpl;)Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManager;", "Lmd0/xx1;", "provideExpLineOfBusiness", "()Lmd0/xx1;", "Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;", "insurtechShoppingUseCase", "provideInsurtechShoppingDataHandler", "(Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;)Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;", "Lvt3/a;", "Lrf/b$b;", "provideDataSubject", "()Lvt3/a;", "Lvt3/b;", "", "provideSelectedFareButtonSubject", "()Lvt3/b;", "provideSelectedFareSubject", "Lkotlin/Pair;", "", "provideExpandCollapseAmenitySubject", "Lcom/expedia/flights/shared/styling/FlightsBadgeStyleSource;", "provideFlightsBadgeStyleSource", "()Lcom/expedia/flights/shared/styling/FlightsBadgeStyleSource;", "Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;", "flightRateDetailsTracking", "Lcom/expedia/flights/details/tracking/FlightsFareChoiceTracking;", "provideFlightsFareChoiceTracking", "(Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;)Lcom/expedia/flights/details/tracking/FlightsFareChoiceTracking;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/flights/shared/tracking/FlightsPageLoadOmnitureTracking;", "pageLoadOmnitureTracking", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "flightsPageIdentityProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "provideFlightsRateDetailsTracking", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/flights/shared/tracking/FlightsPageLoadOmnitureTracking;Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;", "Lcom/expedia/flights/details/tracking/FlightsDetailsViewTracking;", "provideFlightsDetailsViewTracking", "(Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;)Lcom/expedia/flights/details/tracking/FlightsDetailsViewTracking;", "providePageUsableData", "()Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "provideFlightsMessagingCardTracking", "(Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;)Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "Lcom/expedia/flights/rateDetails/banners/tracking/FlightsBannerCardTracking;", "provideFlightsBannerCardTracking", "(Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;)Lcom/expedia/flights/rateDetails/banners/tracking/FlightsBannerCardTracking;", "Lcom/expedia/flights/shared/tracking/RateDetailsExtensionProviderImpl;", "provideExtensionProvider", "(Lcom/expedia/flights/shared/tracking/RateDetailsExtensionProviderImpl;)Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/flights/rateDetails/tracking/FlightRateDetailsStepIndicatorTrackingImpl;", "Lcom/expedia/flights/rateDetails/tracking/FlightRateDetailsStepIndicatorTracking;", "provideFlightsStepIndicatorTracking", "(Lcom/expedia/flights/rateDetails/tracking/FlightRateDetailsStepIndicatorTrackingImpl;)Lcom/expedia/flights/rateDetails/tracking/FlightRateDetailsStepIndicatorTracking;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "providePageIdentity", "(Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;)Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/expedia/flights/shared/tracking/MergeTracesImpl;", "Lcom/expedia/flights/shared/tracking/MergeTraces;", "provideMergeTraces", "(Lcom/expedia/flights/shared/tracking/MergeTracesImpl;)Lcom/expedia/flights/shared/tracking/MergeTraces;", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTrackingImpl;", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "provideCustomerNotificationTracking", "(Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTrackingImpl;)Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "Llq/hd;", "provideFlightPriceSummarySubject", "", "Llq/pc;", "provideFlightsBannerSubject", "Lcom/expedia/flights/rateDetails/brandPolicies/BrandPoliciesData;", "provideBrandPoliciesDataSubject", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "provideExtensionsDataMap", "()Ljava/util/Map;", "apolloClient", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/flights/search/IFlightsJourneyContinuationIdGraphqlRepo;", "providesFlightsJourneyContinuationIdGraphqlRepo", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/flights/search/IFlightsJourneyContinuationIdGraphqlRepo;", "kotlin.jvm.PlatformType", "rateDetailsDataSubject", "Lvt3/a;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule {
    public static final int $stable = 8;

    @NotNull
    private final C78331a<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data> rateDetailsDataSubject;

    public FlightsRateDetailsModule() {
        C78331a<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.rateDetailsDataSubject = c78331aM246046c;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final FlightsRateDetailsBottomPriceSummaryManager provideBottomPriceSummaryManager(@NotNull FlightsRateDetailsBottomPriceSummaryManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final C78332b<BrandPoliciesData> provideBrandPoliciesDataSubject() {
        C78332b<BrandPoliciesData> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final CustomerNotificationTracking provideCustomerNotificationTracking(@NotNull CustomerNotificationTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final C78331a<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data> provideDataSubject() {
        return this.rateDetailsDataSubject;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final xx1 provideExpLineOfBusiness() {
        return xx1.f206406j;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final C78332b<Pair<Boolean, Integer>> provideExpandCollapseAmenitySubject() {
        C78332b<Pair<Boolean, Integer>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final ExtensionProvider provideExtensionProvider(@NotNull RateDetailsExtensionProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final Map<Component, Map<String, Object>> provideExtensionsDataMap() {
        return new LinkedHashMap();
    }

    @FlightsRateDetailsScope
    @NotNull
    public final FlightsAncillaryDetailsRepository provideFlightAncillaryDetailsRepository(@NotNull FlightsAncillaryDetailsRepositoryImpl flightsAncillaryDetailsRepositoryImpl) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDetailsRepositoryImpl, "flightsAncillaryDetailsRepositoryImpl");
        return flightsAncillaryDetailsRepositoryImpl;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final C78332b<FlightsPriceSummary> provideFlightPriceSummarySubject() {
        C78332b<FlightsPriceSummary> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final FlightsAncillaryDetailsNetworkSource provideFlightsAncillaryDetailsNetworkDataSource(@NotNull FlightsAncillaryDetailsNetworkDataSource flightsAncillaryDetailsNetworkDataSource) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDetailsNetworkDataSource, "flightsAncillaryDetailsNetworkDataSource");
        return flightsAncillaryDetailsNetworkDataSource;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final FlightsBadgeStyleSource provideFlightsBadgeStyleSource() {
        return new FlightsBadgeStyleSourceProvider();
    }

    @FlightsRateDetailsScope
    @NotNull
    public final FlightsBannerCardTracking provideFlightsBannerCardTracking(@NotNull FlightsRateDetailsTracking flightRateDetailsTracking) {
        Intrinsics.checkNotNullParameter(flightRateDetailsTracking, "flightRateDetailsTracking");
        return flightRateDetailsTracking;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final C78332b<List<FlightsPlacard>> provideFlightsBannerSubject() {
        C78332b<List<FlightsPlacard>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final FlightsDetailsViewTracking provideFlightsDetailsViewTracking(@NotNull FlightsRateDetailsTracking flightRateDetailsTracking) {
        Intrinsics.checkNotNullParameter(flightRateDetailsTracking, "flightRateDetailsTracking");
        return flightRateDetailsTracking;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final FlightsFareChoiceTracking provideFlightsFareChoiceTracking(@NotNull FlightsRateDetailsTracking flightRateDetailsTracking) {
        Intrinsics.checkNotNullParameter(flightRateDetailsTracking, "flightRateDetailsTracking");
        return flightRateDetailsTracking;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final FlightsMessagingCardTracking provideFlightsMessagingCardTracking(@NotNull FlightsRateDetailsTracking flightRateDetailsTracking) {
        Intrinsics.checkNotNullParameter(flightRateDetailsTracking, "flightRateDetailsTracking");
        return flightRateDetailsTracking;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final FlightsRateDetailsNetworkDataSource provideFlightsRateDetailsNetworkDataSource(@NotNull C43325c client) {
        Intrinsics.checkNotNullParameter(client, "client");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new FlightsRateDetailsNetworkDataSource(client, abstractC80857yM245982b, abstractC80857yM239500d);
    }

    @FlightsRateDetailsScope
    @NotNull
    public final FlightsRateDetailsRepository provideFlightsRateDetailsRepository(@NotNull FlightsRateDetailsRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final FlightsRateDetailsTracking provideFlightsRateDetailsTracking(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull PageUsableData pageUsableData, @NotNull FlightsPageLoadOmnitureTracking pageLoadOmnitureTracking, @NotNull FlightsPageIdentityProvider flightsPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(pageLoadOmnitureTracking, "pageLoadOmnitureTracking");
        Intrinsics.checkNotNullParameter(flightsPageIdentityProvider, "flightsPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        return new FlightsRateDetailsTrackingImpl(uisPrimeTracking, pageUsableData, pageLoadOmnitureTracking, flightsPageIdentityProvider, parentViewProvider, extensionProvider);
    }

    @FlightsRateDetailsScope
    @ViewModelKey(FlightsRateDetailsViewModel.class)
    @NotNull
    public final AbstractC4086d1 provideFlightsRateDetailsViewModel(@NotNull FlightsRateDetailsViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final FlightRateDetailsStepIndicatorTracking provideFlightsStepIndicatorTracking(@NotNull FlightRateDetailsStepIndicatorTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final PicassoImageLoader provideImageLoader(@NotNull PicassoImageLoaderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final InsurtechShoppingUseCase provideInsurtechShoppingDataHandler(@NotNull InsurtechShoppingUseCase insurtechShoppingUseCase) {
        Intrinsics.checkNotNullParameter(insurtechShoppingUseCase, "insurtechShoppingUseCase");
        return insurtechShoppingUseCase;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final MergeTraces provideMergeTraces(@NotNull MergeTracesImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final UISPrimeData.PageIdentity providePageIdentity(@NotNull FlightsPageIdentityProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl.getRateDetailsPageIdentity();
    }

    @FlightsRateDetailsScope
    @NotNull
    public final PageUsableData providePageUsableData() {
        return new PageUsableData();
    }

    @FlightsRateDetailsScope
    @NotNull
    public final C78332b<Integer> provideSelectedFareButtonSubject() {
        C78332b<Integer> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @FlightsRateDetailsScope
    @NotNull
    public final C78331a<Integer> provideSelectedFareSubject() {
        C78331a<Integer> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        return c78331aM246046c;
    }

    @NotNull
    public final IFlightsJourneyContinuationIdGraphqlRepo providesFlightsJourneyContinuationIdGraphqlRepo(@NotNull C43325c apolloClient, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new FlightsJourneyContinuationIdGraphqlRepo(apolloClient, rx3ApolloSource, abstractC80857yM245982b, abstractC80857yM239500d, contextInputProvider);
    }
}
