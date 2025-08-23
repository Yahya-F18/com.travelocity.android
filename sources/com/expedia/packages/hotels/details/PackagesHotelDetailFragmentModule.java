package com.expedia.packages.hotels.details;

import android.os.Build;
import com.expedia.analytics.legacy.UISPrimeMergeInterceptor;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTrackingImpl;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.apollographql.type.ExposureInput;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.GraphQLHotelServices;
import com.expedia.bookings.services.IHotelServices;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.utils.LoyaltyUtil;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTracking;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTrackingImpl;
import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import com.expedia.hotels.dagger.HotelScope;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepository;
import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepositoryImpl;
import com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel;
import com.expedia.hotels.infosite.details.map.HotelMapViewModel;
import com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.hotels.search.suggestion.HotelMapSuggestionAdapterViewModel;
import com.expedia.hotels.searchresults.widget.HotelMapSuggestionAdapter;
import com.expedia.hotels.tracking.HotelErrorTracking;
import com.expedia.hotels.tracking.HotelErrorTrackingImpl;
import com.expedia.hotels.utils.HotelExposureInputs;
import com.expedia.hotels.utils.HotelInfoManager;
import com.expedia.hotels.utils.LoyaltyUtilImpl;
import com.expedia.packages.hotels.PackagesHotelInfoSiteWidgetManager;
import com.expedia.packages.hotels.details.sponsoredcontent.PackageHotelDetailsSponsoredContentMapper;
import com.expedia.packages.hotels.details.sponsoredcontent.PackageHotelDetailsSponsoredContentMapperImpl;
import com.expedia.packages.hotels.tracking.PackagesHotelDetailsExtensionProviderImpl;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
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
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import uz2.C76871l;
import uz2.C76874o;
import uz2.InterfaceC76870k;
import uz2.InterfaceC76873n;
import vj0.InterfaceC77835d;
import vs3.C78305b;
import wb2.C79137q;
import wb2.InterfaceC79132l;
import ws3.AbstractC80857y;

/* compiled from: PackagesHotelDetailFragmentModule.kt */
@Metadata(m122959d1 = {"\u0000¨\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJA\u0010&\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\b\b\u0001\u0010#\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b)\u0010*J\u001f\u00100\u001a\u00020/2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0007¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0002H\u0007¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u0002082\u0006\u0010\f\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020<2\u0006\u0010\f\u001a\u00020;H\u0007¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020@2\u0006\u0010\f\u001a\u00020?H\u0007¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020D2\u0006\u0010\f\u001a\u00020CH\u0007¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020H2\u0006\u0010\f\u001a\u00020GH\u0007¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020L2\u0006\u0010\f\u001a\u00020KH\u0007¢\u0006\u0004\bM\u0010NJ/\u0010V\u001a\u00020U2\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020G2\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020DH\u0007¢\u0006\u0004\bV\u0010WJ\u0017\u0010Z\u001a\u00020Y2\u0006\u0010\f\u001a\u00020XH\u0007¢\u0006\u0004\bZ\u0010[J'\u0010a\u001a\u00020`2\u0006\u0010]\u001a\u00020\\2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010_\u001a\u00020^H\u0007¢\u0006\u0004\ba\u0010bJ\u0017\u0010e\u001a\u00020\\2\u0006\u0010d\u001a\u00020cH\u0007¢\u0006\u0004\be\u0010fJ\u0017\u0010j\u001a\u00020i2\u0006\u0010h\u001a\u00020gH\u0007¢\u0006\u0004\bj\u0010kR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010l\u001a\u0004\bm\u00106¨\u0006n"}, m122960d2 = {"Lcom/expedia/packages/hotels/details/PackagesHotelDetailFragmentModule;", "", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "navigationSource", "<init>", "(Lcom/expedia/packages/shared/PackagesNavigationSource;)V", "Lcom/expedia/hotels/search/suggestion/HotelMapSuggestionAdapterViewModel;", "vm", "Lcom/expedia/hotels/searchresults/widget/HotelMapSuggestionAdapter;", "provideMapSuggestionAdapterViewModel", "(Lcom/expedia/hotels/search/suggestion/HotelMapSuggestionAdapterViewModel;)Lcom/expedia/hotels/searchresults/widget/HotelMapSuggestionAdapter;", "Lcom/expedia/hotels/infosite/details/viewModel/HotelDetailViewModel;", "impl", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "provideHotelDetailViewModel", "(Lcom/expedia/hotels/infosite/details/viewModel/HotelDetailViewModel;)Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "Lcom/expedia/packages/hotels/PackagesHotelInfoSiteWidgetManager;", "infoSiteWidgetManager", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "provideInfoSiteWidgetManager", "(Lcom/expedia/packages/hotels/PackagesHotelInfoSiteWidgetManager;)Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "Lcom/expedia/bookings/services/IHotelServices;", "hotelServices", "Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;", "uisPrimeMergeTraceIdInterceptor", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/hotels/utils/HotelInfoManager;", "provideHotelInfoManager", "(Lcom/expedia/bookings/services/IHotelServices;Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/hotels/utils/HotelInfoManager;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/Interceptor;", "interceptor", "Lcom/expedia/hotels/utils/HotelExposureInputs;", "exposureInputUtil", "provideIHotelServices", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/hotels/utils/HotelExposureInputs;)Lcom/expedia/bookings/services/IHotelServices;", "Lcom/expedia/hotels/tracking/HotelErrorTracking;", "provideErrorTracking", "()Lcom/expedia/hotels/tracking/HotelErrorTracking;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFeatureConfiguration", "Lcom/expedia/bookings/utils/LoyaltyUtil;", "provideLoyaltyUtil", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)Lcom/expedia/bookings/utils/LoyaltyUtil;", "", "provideDeviceIdString", "()Ljava/lang/String;", "packagesNavigationSource", "()Lcom/expedia/packages/shared/PackagesNavigationSource;", "Lcom/expedia/hotels/infosite/details/map/HotelMapViewModel;", "Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "provideHotelMapViewModel", "(Lcom/expedia/hotels/infosite/details/map/HotelMapViewModel;)Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;", "provideHotelsTrackingConstants", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;)Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTrackingImpl;", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "provideStepIndicatorTracking", "(Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTrackingImpl;)Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "Lcom/expedia/packages/hotels/tracking/PackagesHotelDetailsExtensionProviderImpl;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "provideExtensionProvider", "(Lcom/expedia/packages/hotels/tracking/PackagesHotelDetailsExtensionProviderImpl;)Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "providePageIdentity", "(Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;)Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepositoryImpl;", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;", "provideFullScreenGalleryRepository", "(Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepositoryImpl;)Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "packagesPageIdentityProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "extensionProvider", "Lcom/expedia/flights/results/sponsoredContent/tracking/InterstitialAdTracking;", "provideInterstitialAdTracking", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)Lcom/expedia/flights/results/sponsoredContent/tracking/InterstitialAdTracking;", "Lcom/expedia/packages/hotels/details/sponsoredcontent/PackageHotelDetailsSponsoredContentMapperImpl;", "Lcom/expedia/packages/hotels/details/sponsoredcontent/PackageHotelDetailsSponsoredContentMapper;", "providePackageHotelDetailsSponsoredContentContextMapper", "(Lcom/expedia/packages/hotels/details/sponsoredcontent/PackageHotelDetailsSponsoredContentMapperImpl;)Lcom/expedia/packages/hotels/details/sponsoredcontent/PackageHotelDetailsSponsoredContentMapper;", "Luz2/n;", "sharedUIRepo", "Lvj0/d;", "signalProvider", "Lwb2/l;", "provideLodgingPriceAlertsViewModel", "(Luz2/n;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lvj0/d;)Lwb2/l;", "Luz2/o;", "repo", "provideSharedUIRepo", "(Luz2/o;)Luz2/n;", "Luz2/l;", "dataSource", "Luz2/k;", "provideSharedUIRemoteDataSource", "(Luz2/l;)Luz2/k;", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "getNavigationSource", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesHotelDetailFragmentModule {
    public static final int $stable = 8;

    @NotNull
    private final PackagesNavigationSource navigationSource;

    public PackagesHotelDetailFragmentModule(@NotNull PackagesNavigationSource navigationSource) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        this.navigationSource = navigationSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String provideHotelsTrackingConstants$lambda$1(PackagesSharedViewModel packagesSharedViewModel) {
        PackageSearchParams.PackageType packageType = PackagesSearchUtilsKt.toPackageType(packagesSharedViewModel.getPackageType());
        if (packageType != null) {
            return packageType.getPackageIdentifier();
        }
        return null;
    }

    @NotNull
    public final PackagesNavigationSource getNavigationSource() {
        return this.navigationSource;
    }

    @HotelScope
    @NotNull
    public final PackagesNavigationSource packagesNavigationSource() {
        return this.navigationSource;
    }

    @HotelScope
    @NotNull
    public final String provideDeviceIdString() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        return MODEL;
    }

    @HotelScope
    @NotNull
    public final HotelErrorTracking provideErrorTracking() {
        return new HotelErrorTrackingImpl();
    }

    @HotelScope
    @NotNull
    public final ExtensionProvider provideExtensionProvider(@NotNull PackagesHotelDetailsExtensionProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final FullScreenGalleryRepository provideFullScreenGalleryRepository(@NotNull FullScreenGalleryRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final BaseHotelDetailViewModel provideHotelDetailViewModel(@NotNull HotelDetailViewModel impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final HotelInfoManager provideHotelInfoManager(@NotNull IHotelServices hotelServices, @NotNull UISPrimeMergeInterceptor uisPrimeMergeTraceIdInterceptor, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(hotelServices, "hotelServices");
        Intrinsics.checkNotNullParameter(uisPrimeMergeTraceIdInterceptor, "uisPrimeMergeTraceIdInterceptor");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        return new HotelInfoManager(hotelServices, uisPrimeMergeTraceIdInterceptor, contextInputProvider);
    }

    @HotelScope
    @NotNull
    public final BaseHotelMapViewModel provideHotelMapViewModel(@NotNull HotelMapViewModel impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final HotelsSharedTrackingConstants provideHotelsTrackingConstants(@NotNull final PackagesSharedViewModel impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new HotelsSharedTrackingConstants(false, new Function0() { // from class: com.expedia.packages.hotels.details.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesHotelDetailFragmentModule.provideHotelsTrackingConstants$lambda$1(impl);
            }
        });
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
    public final InfoSiteWidgetManager provideInfoSiteWidgetManager(@NotNull PackagesHotelInfoSiteWidgetManager infoSiteWidgetManager) {
        Intrinsics.checkNotNullParameter(infoSiteWidgetManager, "infoSiteWidgetManager");
        return infoSiteWidgetManager;
    }

    @HotelScope
    @NotNull
    public final InterstitialAdTracking provideInterstitialAdTracking(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull PackagesPageIdentityProvider packagesPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(packagesPageIdentityProvider, "packagesPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        return new InterstitialAdTrackingImpl(uisPrimeTracking, packagesPageIdentityProvider, parentViewProvider, extensionProvider);
    }

    @NotNull
    public final InterfaceC79132l provideLodgingPriceAlertsViewModel(@NotNull InterfaceC76873n sharedUIRepo, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull InterfaceC77835d signalProvider) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        return new C79137q(sharedUIRepo, contextInputProvider.getContextInput(), signalProvider, null, 8, null);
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
    public final HotelMapSuggestionAdapter provideMapSuggestionAdapterViewModel(@NotNull HotelMapSuggestionAdapterViewModel vm4) {
        Intrinsics.checkNotNullParameter(vm4, "vm");
        return new HotelMapSuggestionAdapter(vm4);
    }

    @HotelScope
    @NotNull
    public final PackageHotelDetailsSponsoredContentMapper providePackageHotelDetailsSponsoredContentContextMapper(@NotNull PackageHotelDetailsSponsoredContentMapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final UISPrimeData.PageIdentity providePageIdentity(@NotNull PackagesPageIdentityProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl.getHISPageIdentity();
    }

    @NotNull
    public final InterfaceC76870k provideSharedUIRemoteDataSource(@NotNull C76871l dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        return dataSource;
    }

    @NotNull
    public final InterfaceC76873n provideSharedUIRepo(@NotNull C76874o repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return repo;
    }

    @HotelScope
    @NotNull
    public final StepIndicatorTracking provideStepIndicatorTracking(@NotNull StepIndicatorTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
