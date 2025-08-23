package com.expedia.packages.hotels.results;

import com.expedia.analytics.legacy.UISPrimeMergeInterceptor;
import com.expedia.analytics.tracking.TravelerSelectorTrackerImpl;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTrackingImpl;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactory;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactoryImpl;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.apollographql.type.ExposureInput;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.GraphQLHotelServices;
import com.expedia.bookings.services.IHotelServices;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.utils.LoyaltyUtil;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import com.expedia.hotels.dagger.HotelScope;
import com.expedia.hotels.onekey.OneKeyDataSource;
import com.expedia.hotels.onekey.OneKeyDataSourceImpl;
import com.expedia.hotels.search.thematicsearch.IHotelThematicSearchCriteriaHandler;
import com.expedia.hotels.search.thematicsearch.NoOpHotelThematicSearchCriteriaHandler;
import com.expedia.hotels.search.tracking.HotelSearchTrackingDataBuilder;
import com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour;
import com.expedia.hotels.searchresults.tracking.PackagesHotelTracking;
import com.expedia.hotels.searchresults.tracking.PackagesHotelTrackingImpl;
import com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandler;
import com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandlerImpl;
import com.expedia.hotels.tracking.HotelErrorTracking;
import com.expedia.hotels.tracking.HotelErrorTrackingImpl;
import com.expedia.hotels.utils.HotelExposureInputs;
import com.expedia.hotels.utils.LoyaltyUtilImpl;
import com.expedia.packages.hotels.tracking.PackagesHotelResultsExtensionProviderImpl;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import com.expedia.search.utils.PackagesSearchUtilsKt;
import com.expedia.tempGraphQLDataConverters.CommonGraphQLMapperKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import la.C43325c;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import vs3.C78305b;
import ws3.AbstractC80857y;

/* compiled from: PackagesHotelFragmentModule.kt */
@Metadata(m122959d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001b\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b$\u0010%J\u001f\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b+\u0010,J\u0017\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0002H\u0007¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u0002052\u0006\u0010.\u001a\u000204H\u0007¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u000208H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020<2\u0006\u0010.\u001a\u00020;H\u0007¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020@2\u0006\u0010.\u001a\u00020?H\u0007¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020D2\u0006\u0010.\u001a\u00020CH\u0007¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020H2\u0006\u0010.\u001a\u00020GH\u0007¢\u0006\u0004\bI\u0010JJ/\u0010R\u001a\u00020Q2\u0006\u0010L\u001a\u00020K2\u0006\u0010N\u001a\u00020M2\u0006\u0010O\u001a\u00020H2\u0006\u0010P\u001a\u00020DH\u0007¢\u0006\u0004\bR\u0010SJ'\u0010X\u001a\u00020W2\u0006\u0010\t\u001a\u00020T2\u0006\u0010V\u001a\u00020U2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\bX\u0010YR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010Z¨\u0006["}, m122960d2 = {"Lcom/expedia/packages/hotels/results/PackagesHotelFragmentModule;", "", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "navSource", "<init>", "(Lcom/expedia/packages/shared/PackagesNavigationSource;)V", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/Interceptor;", "interceptor", "Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;", "uisPrimeMergeTraceIdInterceptor", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/hotels/utils/HotelExposureInputs;", "exposureInputUtil", "Lcom/expedia/bookings/services/IHotelServices;", "provideIHotelServices", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/hotels/utils/HotelExposureInputs;)Lcom/expedia/bookings/services/IHotelServices;", "Lcom/expedia/hotels/tracking/HotelErrorTracking;", "provideErrorTracking", "()Lcom/expedia/hotels/tracking/HotelErrorTracking;", "Lcom/expedia/hotels/search/thematicsearch/IHotelThematicSearchCriteriaHandler;", "provideHotelThematicSearchCriteriaHandler", "()Lcom/expedia/hotels/search/thematicsearch/IHotelThematicSearchCriteriaHandler;", "provideIHotelSearchServices", "Lcom/expedia/hotels/search/tracking/HotelSearchTrackingDataBuilder;", "provideHotelTrackingBuilder", "()Lcom/expedia/hotels/search/tracking/HotelSearchTrackingDataBuilder;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFeatureConfiguration", "Lcom/expedia/bookings/utils/LoyaltyUtil;", "provideLoyaltyUtil", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)Lcom/expedia/bookings/utils/LoyaltyUtil;", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "packagesErrorDetails", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/hotels/searchresults/helpers/HotelResultsFunctionalityBehaviour;", "provideHotelResultsFunctionalityBehaviour", "(Lcom/expedia/packages/statemanagers/PackagesErrorDetails;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)Lcom/expedia/hotels/searchresults/helpers/HotelResultsFunctionalityBehaviour;", "Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandlerImpl;", "impl", "Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;", "recentActivitiesAnalyticsHandler", "(Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandlerImpl;)Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;", "provideNavSource", "()Lcom/expedia/packages/shared/PackagesNavigationSource;", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactoryImpl;", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactory;", "provideHotelTravelerSelectorFactory", "(Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactoryImpl;)Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactory;", "Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "provideTravelerSelectorTracker", "()Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;", "provideHotelsTrackingConstants", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;)Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTrackingImpl;", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "provideStepIndicatorTracking", "(Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTrackingImpl;)Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "Lcom/expedia/packages/hotels/tracking/PackagesHotelResultsExtensionProviderImpl;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "provideExtensionProvider", "(Lcom/expedia/packages/hotels/tracking/PackagesHotelResultsExtensionProviderImpl;)Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "providePageIdentity", "(Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;)Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", CarConstants.KEY_PAGE_IDENTITY, "extensionProvider", "Lcom/expedia/hotels/searchresults/tracking/PackagesHotelTracking;", "packageHotelTracking", "(Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)Lcom/expedia/hotels/searchresults/tracking/PackagesHotelTracking;", "Lla/c;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "apolloSource", "Lcom/expedia/hotels/onekey/OneKeyDataSource;", "provideOneKeyDataSource", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/hotels/onekey/OneKeyDataSource;", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesHotelFragmentModule {
    public static final int $stable = 8;

    @NotNull
    private final PackagesNavigationSource navSource;

    public PackagesHotelFragmentModule(@NotNull PackagesNavigationSource navSource) {
        Intrinsics.checkNotNullParameter(navSource, "navSource");
        this.navSource = navSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String provideHotelsTrackingConstants$lambda$1(PackagesSharedViewModel packagesSharedViewModel) {
        PackageSearchParams.PackageType packageType = PackagesSearchUtilsKt.toPackageType(packagesSharedViewModel.getPackageType());
        if (packageType != null) {
            return packageType.getPackageIdentifier();
        }
        return null;
    }

    @HotelScope
    @NotNull
    public final PackagesHotelTracking packageHotelTracking(@NotNull ParentViewProvider parentViewProvider, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        return new PackagesHotelTrackingImpl(parentViewProvider, uisPrimeTracking, pageIdentity, extensionProvider);
    }

    @HotelScope
    @NotNull
    public final HotelErrorTracking provideErrorTracking() {
        return new HotelErrorTrackingImpl();
    }

    @HotelScope
    @NotNull
    public final ExtensionProvider provideExtensionProvider(@NotNull PackagesHotelResultsExtensionProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final HotelResultsFunctionalityBehaviour provideHotelResultsFunctionalityBehaviour(@NotNull PackagesErrorDetails packagesErrorDetails, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(packagesErrorDetails, "packagesErrorDetails");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return new PackagesHotelResultsFunctionalityBehaviourImpl(packagesErrorDetails, this.navSource, stringSource);
    }

    @HotelScope
    @NotNull
    public final IHotelThematicSearchCriteriaHandler provideHotelThematicSearchCriteriaHandler() {
        return new NoOpHotelThematicSearchCriteriaHandler();
    }

    @HotelScope
    @NotNull
    public final HotelSearchTrackingDataBuilder provideHotelTrackingBuilder() {
        return new HotelSearchTrackingDataBuilder();
    }

    @HotelScope
    @NotNull
    public final TravelerSelectorFactory provideHotelTravelerSelectorFactory(@NotNull TravelerSelectorFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final HotelsSharedTrackingConstants provideHotelsTrackingConstants(@NotNull final PackagesSharedViewModel impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new HotelsSharedTrackingConstants(false, new Function0() { // from class: com.expedia.packages.hotels.results.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesHotelFragmentModule.provideHotelsTrackingConstants$lambda$1(impl);
            }
        });
    }

    @HotelScope
    @NotNull
    public final IHotelServices provideIHotelSearchServices(@NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient client, @BexInterceptor(BexInterceptors.GQL_INFO) @NotNull Interceptor interceptor, @NotNull UISPrimeMergeInterceptor uisPrimeMergeTraceIdInterceptor, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull HotelExposureInputs exposureInputUtil) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(uisPrimeMergeTraceIdInterceptor, "uisPrimeMergeTraceIdInterceptor");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(exposureInputUtil, "exposureInputUtil");
        return provideIHotelServices(endpointProvider, client, interceptor, uisPrimeMergeTraceIdInterceptor, contextInputProvider, exposureInputUtil);
    }

    @HotelScope
    @NotNull
    public final IHotelServices provideIHotelServices(@NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient client, @BexInterceptor(BexInterceptors.GQL_INFO) @NotNull Interceptor interceptor, @NotNull UISPrimeMergeInterceptor uisPrimeMergeTraceIdInterceptor, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull HotelExposureInputs exposureInputUtil) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(uisPrimeMergeTraceIdInterceptor, "uisPrimeMergeTraceIdInterceptor");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(exposureInputUtil, "exposureInputUtil");
        String graphQLEndpointUrl = endpointProvider.getGraphQLEndpointUrl();
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        List<ExposureInput> exposureInputs = exposureInputUtil.getExposureInputs();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(exposureInputs, 10));
        Iterator<T> it = exposureInputs.iterator();
        while (it.hasNext()) {
            arrayList.add(CommonGraphQLMapperKt.toMapped((ExposureInput) it.next()));
        }
        return new GraphQLHotelServices(graphQLEndpointUrl, client, interceptor, uisPrimeMergeTraceIdInterceptor, abstractC80857yM245982b, abstractC80857yM239500d, contextInputProvider.createContextInput(arrayList));
    }

    @HotelScope
    @NotNull
    public final LoyaltyUtil provideLoyaltyUtil(@NotNull PointOfSaleSource pointOfSaleSource, @NotNull ProductFlavourFeatureConfig productFeatureConfiguration) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(productFeatureConfiguration, "productFeatureConfiguration");
        return new LoyaltyUtilImpl(false, pointOfSaleSource, productFeatureConfiguration);
    }

    @HotelScope
    @NotNull
    /* renamed from: provideNavSource, reason: from getter */
    public final PackagesNavigationSource getNavSource() {
        return this.navSource;
    }

    @HotelScope
    @NotNull
    public final OneKeyDataSource provideOneKeyDataSource(@NotNull C43325c client, @NotNull Rx3ApolloSource apolloSource, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(apolloSource, "apolloSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        return new OneKeyDataSourceImpl(client, apolloSource, contextInputProvider);
    }

    @HotelScope
    @NotNull
    public final UISPrimeData.PageIdentity providePageIdentity(@NotNull PackagesPageIdentityProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl.getHSRPageIdentity();
    }

    @HotelScope
    @NotNull
    public final StepIndicatorTracking provideStepIndicatorTracking(@NotNull StepIndicatorTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final TravelerSelectorTracker provideTravelerSelectorTracker() {
        return new TravelerSelectorTrackerImpl() { // from class: com.expedia.packages.hotels.results.PackagesHotelFragmentModule.provideTravelerSelectorTracker.1
            @Override // com.expedia.analytics.tracking.TravelerSelectorTrackerImpl
            public String getRfrrId() {
                return "App.Packages";
            }
        };
    }

    @NotNull
    public final RecentActivitiesAnalyticsHandler recentActivitiesAnalyticsHandler(@NotNull RecentActivitiesAnalyticsHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
