package com.expedia.bookings.dagger;

import android.content.Context;
import android.location.Location;
import com.expedia.analytics.legacy.AdTrackingApi;
import com.expedia.analytics.tracking.uisPrime.UISPrimeAPI;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.aerofoil.AerofoilApi;
import com.expedia.bookings.androidcommon.cookiemanagement.EGReadOnlyCookieJar;
import com.expedia.bookings.androidcommon.location.CurrentLocationObservable;
import com.expedia.bookings.androidcommon.location.CurrentLocationSuggestionProvider;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventApi;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.repo.GooglePlacesDataSource;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionDataSource;
import com.expedia.bookings.authrefresh.AuthRefreshApi;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.datasource.PropertySearchRemoteDataSource;
import com.expedia.bookings.datasource.PropertySearchRemoteDataSourceImpl;
import com.expedia.bookings.growth.utils.GrowthAppContextImpl;
import com.expedia.bookings.interceptors.AdditionalInformationInterceptor;
import com.expedia.bookings.interceptors.OfflineRequestHeaderInterceptor;
import com.expedia.bookings.merchandising.GraphQLMerchandisingCampaignService;
import com.expedia.bookings.merchandising.MerchandisingCampaignServices;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.AcceptOrderService;
import com.expedia.bookings.services.AcceptOrderServiceImpl;
import com.expedia.bookings.services.GrowthDecryptIdApi;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.services.NewGrowthShareApi;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.TripFolderService;
import com.expedia.bookings.services.TripFolderServiceImpl;
import com.expedia.bookings.services.flights.FlightServicesProvider;
import com.expedia.bookings.services.flights.FlightServicesSource;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tripplanning.searchhistory.SearchHistoryRemoteDataSource;
import com.expedia.bookings.tripplanning.searchhistory.SearchHistoryRemoteDataSourceImpl;
import com.expedia.bookings.user.CookielessUserLogoutApi;
import com.expedia.bookings.utils.GrowthAppContext;
import com.expedia.bookings.utils.OKHttpClientFactory;
import com.expedia.bookings.utils.SecureOKHttpClientFactory;
import com.expedia.p125lx.common.LXRemoteDataSource;
import com.expedia.p125lx.common.LXRemoteDataSourceImpl;
import com.expedia.shopping.repository.suggestions.datasource.network.GooglePlacesNetworkDataSource;
import com.expedia.shopping.repository.suggestions.datasource.network.GooglePlacesService;
import com.expedia.shopping.repository.suggestions.datasource.network.SearchSuggestionNetworkDataSource;
import com.expedia.shopping.repository.suggestions.datasource.network.SuggestionService;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.salesforce.marketingcloud.config.C20116a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import okhttp3.CookieJar;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import tz2.InterfaceC74584p;
import ut3.C76443a;
import vs3.C78305b;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;

/* compiled from: NetworkDataSourceModule.kt */
@Metadata(m122959d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0013\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010 \u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b \u0010!J9\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010#\u001a\u00020\fH\u0007¢\u0006\u0004\b%\u0010&J'\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b(\u0010)J'\u00100\u001a\u00020/2\u0006\u0010*\u001a\u00020$2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b0\u00101J\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b5\u00106J)\u0010;\u001a\u00020:2\b\b\u0001\u00108\u001a\u0002072\u0006\u0010\r\u001a\u00020\f2\u0006\u00109\u001a\u00020\u0018H\u0007¢\u0006\u0004\b;\u0010<J)\u0010>\u001a\u00020=2\b\b\u0001\u00108\u001a\u0002072\u0006\u0010\r\u001a\u00020\f2\u0006\u00109\u001a\u00020\u0018H\u0007¢\u0006\u0004\b>\u0010?J\u0017\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u00020@H\u0007¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020E2\u0006\u0010C\u001a\u00020BH\u0007¢\u0006\u0004\bF\u0010GJ1\u0010K\u001a\u00020J2\u0006\u0010H\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010I\u001a\u00020\fH\u0007¢\u0006\u0004\bK\u0010LJ-\u0010S\u001a\b\u0012\u0004\u0012\u00020R0Q2\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020O2\u0006\u0010A\u001a\u00020@H\u0007¢\u0006\u0004\bS\u0010TJ;\u0010Z\u001a\u00020Y2\u0006\u0010H\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010U\u001a\u00020\f2\b\b\u0001\u0010V\u001a\u00020\f2\u0006\u0010X\u001a\u00020WH\u0007¢\u0006\u0004\bZ\u0010[J\u001f\u0010a\u001a\u00020`2\u0006\u0010]\u001a\u00020\\2\u0006\u0010_\u001a\u00020^H\u0007¢\u0006\u0004\ba\u0010bJ\u0017\u0010e\u001a\u00020d2\u0006\u00103\u001a\u00020cH\u0007¢\u0006\u0004\be\u0010fJ\u001f\u0010h\u001a\u00020g2\u0006\u0010]\u001a\u00020\\2\u0006\u0010_\u001a\u00020^H\u0007¢\u0006\u0004\bh\u0010iJA\u0010l\u001a\u00020k2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010j\u001a\u00020\f2\u0006\u0010,\u001a\u00020+2\u0006\u0010A\u001a\u00020@H\u0007¢\u0006\u0004\bl\u0010mJ1\u0010o\u001a\u00020n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010j\u001a\u00020\fH\u0007¢\u0006\u0004\bo\u0010pJ\u001f\u0010t\u001a\u00020s2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010r\u001a\u00020qH\u0007¢\u0006\u0004\bt\u0010uJ!\u0010w\u001a\u00020v2\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\bw\u0010x¨\u0006y"}, m122960d2 = {"Lcom/expedia/bookings/dagger/NetworkDataSourceModule;", "", "<init>", "()V", "Lretrofit2/Retrofit$Builder;", "retrofitBuilder", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lcom/expedia/bookings/utils/OKHttpClientFactory;", "okHttpClientFactory", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGReadOnlyCookieJar;", "cookieJar", "Lokhttp3/Interceptor;", "interceptor", "Lcom/expedia/bookings/interceptors/OfflineRequestHeaderInterceptor;", "headerInterceptor", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeAPI;", "provideUISPrimeApi", "(Lretrofit2/Retrofit$Builder;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/utils/OKHttpClientFactory;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGReadOnlyCookieJar;Lokhttp3/Interceptor;Lcom/expedia/bookings/interceptors/OfflineRequestHeaderInterceptor;)Lcom/expedia/analytics/tracking/uisPrime/UISPrimeAPI;", "clientInfoInterceptor", "userAgentInterceptor", "Lcom/expedia/bookings/user/CookielessUserLogoutApi;", "provideCookielessUserLogoutApi", "(Lretrofit2/Retrofit$Builder;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/utils/OKHttpClientFactory;Lokhttp3/Interceptor;Lokhttp3/Interceptor;)Lcom/expedia/bookings/user/CookielessUserLogoutApi;", "Lokhttp3/OkHttpClient;", "client", "Lcom/expedia/bookings/interceptors/AdditionalInformationInterceptor;", "informationInterceptor", "Lcom/expedia/analytics/legacy/AdTrackingApi;", "provideAdTrackingApi", "(Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lcom/expedia/bookings/interceptors/AdditionalInformationInterceptor;Lretrofit2/Retrofit$Builder;Lcom/expedia/bookings/server/EndpointProviderInterface;)Lcom/expedia/analytics/legacy/AdTrackingApi;", "Lcom/expedia/bookings/authrefresh/AuthRefreshApi;", "provideRefreshApi", "(Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lretrofit2/Retrofit$Builder;Lcom/expedia/bookings/server/EndpointProviderInterface;)Lcom/expedia/bookings/authrefresh/AuthRefreshApi;", "builder", "essRequestInterceptor", "Lcom/expedia/shopping/repository/suggestions/datasource/network/SuggestionService;", "provideSuggestionService", "(Lretrofit2/Retrofit$Builder;Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lokhttp3/Interceptor;)Lcom/expedia/shopping/repository/suggestions/datasource/network/SuggestionService;", "Lcom/expedia/shopping/repository/suggestions/datasource/network/GooglePlacesService;", "provideGooglePlacesService", "(Lretrofit2/Retrofit$Builder;Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/OkHttpClient;)Lcom/expedia/shopping/repository/suggestions/datasource/network/GooglePlacesService;", "suggestionService", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionDataSource;", "provideSearchSuggestionDataSource", "(Lcom/expedia/shopping/repository/suggestions/datasource/network/SuggestionService;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/tnl/TnLEvaluator;)Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionDataSource;", "Lcom/expedia/bookings/growth/utils/GrowthAppContextImpl;", "impl", "Lcom/expedia/bookings/utils/GrowthAppContext;", "provideGrowthAppContext", "(Lcom/expedia/bookings/growth/utils/GrowthAppContextImpl;)Lcom/expedia/bookings/utils/GrowthAppContext;", "", C20116a.f68531i, "okHttpClient", "Lcom/expedia/bookings/services/NewGrowthShareApi;", "growthApi", "(Ljava/lang/String;Lokhttp3/Interceptor;Lokhttp3/OkHttpClient;)Lcom/expedia/bookings/services/NewGrowthShareApi;", "Lcom/expedia/bookings/services/GrowthDecryptIdApi;", "growthDecryptTripIdApi", "(Ljava/lang/String;Lokhttp3/Interceptor;Lokhttp3/OkHttpClient;)Lcom/expedia/bookings/services/GrowthDecryptIdApi;", "Landroid/content/Context;", "context", "Lcom/google/android/libraries/places/api/net/PlacesClient;", "placesClient", "(Landroid/content/Context;)Lcom/google/android/libraries/places/api/net/PlacesClient;", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/repo/GooglePlacesDataSource;", "provideGooglePlacesDataSource", "(Lcom/google/android/libraries/places/api/net/PlacesClient;)Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/repo/GooglePlacesDataSource;", "endpointProviderInterface", "uisPrimeMergeTraceIdInterceptor", "Lcom/expedia/bookings/services/flights/FlightServicesSource;", "provideFlightServices", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lokhttp3/Interceptor;)Lcom/expedia/bookings/services/flights/FlightServicesSource;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionServices", "Lws3/q;", "Lcom/expedia/bookings/data/SuggestionV4;", "provideCurrentLocationSuggestionObservable", "(Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/services/ISuggestionV4Services;Landroid/content/Context;)Lws3/q;", "baseInterceptor", "merchInterceptor", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/merchandising/MerchandisingCampaignServices;", "provideGraphQlCampaignService", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lcom/expedia/bookings/services/graphql/IContextInputProvider;)Lcom/expedia/bookings/merchandising/MerchandisingCampaignServices;", "Lla/c;", "apolloClient", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lcom/expedia/lx/common/LXRemoteDataSource;", "provideLXRemoteDataSource", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;)Lcom/expedia/lx/common/LXRemoteDataSource;", "Lcom/expedia/bookings/tripplanning/searchhistory/SearchHistoryRemoteDataSourceImpl;", "Lcom/expedia/bookings/tripplanning/searchhistory/SearchHistoryRemoteDataSource;", "provideSearchHistoryRemoteDataSource", "(Lcom/expedia/bookings/tripplanning/searchhistory/SearchHistoryRemoteDataSourceImpl;)Lcom/expedia/bookings/tripplanning/searchhistory/SearchHistoryRemoteDataSource;", "Lcom/expedia/bookings/datasource/PropertySearchRemoteDataSource;", "providePropertySearchRemoteDateSource", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;)Lcom/expedia/bookings/datasource/PropertySearchRemoteDataSource;", "satelliteInterceptor", "Lcom/expedia/bookings/services/TripFolderService;", "provideTripFolderService", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Landroid/content/Context;)Lcom/expedia/bookings/services/TripFolderService;", "Lcom/expedia/bookings/services/AcceptOrderService;", "provideAcceptOrderService", "(Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/Interceptor;)Lcom/expedia/bookings/services/AcceptOrderService;", "Ltz2/p;", "httpClientProvider", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventApi;", "provideMesoEventApi", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Ltz2/p;)Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventApi;", "Lcom/expedia/bookings/aerofoil/AerofoilApi;", "provideAerofoilApi", "(Lcom/expedia/bookings/utils/OKHttpClientFactory;Lcom/expedia/bookings/server/EndpointProviderInterface;)Lcom/expedia/bookings/aerofoil/AerofoilApi;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NetworkDataSourceModule {
    public static final int $stable = 0;

    @NotNull
    public static final NetworkDataSourceModule INSTANCE = new NetworkDataSourceModule();

    private NetworkDataSourceModule() {
    }

    @NotNull
    public final NewGrowthShareApi growthApi(@BexUrl(url = BexUrls.GROWTH) @NotNull String endpoint, @NotNull Interceptor interceptor, @NotNull OkHttpClient okHttpClient) throws SecurityException {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Object objCreate = new Retrofit.Builder().baseUrl(endpoint).addConverterFactory(GsonConverterFactory.create(new C19428f().m53935c())).client(okHttpClient.newBuilder().addInterceptor(interceptor).build()).build().create(NewGrowthShareApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (NewGrowthShareApi) objCreate;
    }

    @NotNull
    public final GrowthDecryptIdApi growthDecryptTripIdApi(@BexUrl(url = BexUrls.GROWTH) @NotNull String endpoint, @NotNull Interceptor interceptor, @NotNull OkHttpClient okHttpClient) throws SecurityException {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Object objCreate = new Retrofit.Builder().baseUrl(endpoint).addConverterFactory(GsonConverterFactory.create(new C19428f().m53935c())).client(okHttpClient.newBuilder().addInterceptor(interceptor).build()).build().create(GrowthDecryptIdApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (GrowthDecryptIdApi) objCreate;
    }

    @NotNull
    public final PlacesClient placesClient(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Places.initialize(context, context.getString(context.getResources().getIdentifier("mapsv2_key", "string", context.getPackageName())));
        PlacesClient placesClientCreateClient = Places.createClient(context);
        Intrinsics.checkNotNullExpressionValue(placesClientCreateClient, "createClient(...)");
        return placesClientCreateClient;
    }

    @NotNull
    public final AcceptOrderService provideAcceptOrderService(@NotNull OkHttpClient client, @NotNull Interceptor interceptor, @NotNull EndpointProviderInterface endpointProvider, @BexInterceptor(BexInterceptors.SATELLITE) @NotNull Interceptor satelliteInterceptor) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(satelliteInterceptor, "satelliteInterceptor");
        AbstractC80857y abstractC80857yM239501e = C76443a.m239501e();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239501e, "single(...)");
        return new AcceptOrderServiceImpl(client, interceptor, satelliteInterceptor, endpointProvider.getE3EndpointUrl(), abstractC80857yM239501e);
    }

    @NotNull
    public final AdTrackingApi provideAdTrackingApi(@NotNull OkHttpClient client, @NotNull Interceptor interceptor, @NotNull AdditionalInformationInterceptor informationInterceptor, @NotNull Retrofit.Builder retrofitBuilder, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(informationInterceptor, "informationInterceptor");
        Intrinsics.checkNotNullParameter(retrofitBuilder, "retrofitBuilder");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        OkHttpClient.Builder builderNewBuilder = client.newBuilder();
        builderNewBuilder.addInterceptor(interceptor);
        builderNewBuilder.addInterceptor(informationInterceptor);
        Object objCreate = retrofitBuilder.baseUrl(endpointProvider.getE3EndpointUrl()).client(builderNewBuilder.build()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).build().create(AdTrackingApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (AdTrackingApi) objCreate;
    }

    @NotNull
    public final AerofoilApi provideAerofoilApi(@NotNull OKHttpClientFactory okHttpClientFactory, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(okHttpClientFactory, "okHttpClientFactory");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Object objCreate = new Retrofit.Builder().client(SecureOKHttpClientFactory.getOkHttpClient$default(okHttpClientFactory, null, 1, null).newBuilder().callTimeout(10L, TimeUnit.SECONDS).build()).baseUrl(endpointProvider.getE3EndpointUrl()).addConverterFactory(GsonConverterFactory.create()).build().create(AerofoilApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (AerofoilApi) objCreate;
    }

    @NotNull
    public final CookielessUserLogoutApi provideCookielessUserLogoutApi(@NotNull Retrofit.Builder retrofitBuilder, @NotNull EndpointProviderInterface endpointProvider, @NotNull OKHttpClientFactory okHttpClientFactory, @BexInterceptor(BexInterceptors.CLIENT_INFO) @NotNull Interceptor clientInfoInterceptor, @BexInterceptor(BexInterceptors.USER_AGENT_ID) @NotNull Interceptor userAgentInterceptor) throws SecurityException {
        Intrinsics.checkNotNullParameter(retrofitBuilder, "retrofitBuilder");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(okHttpClientFactory, "okHttpClientFactory");
        Intrinsics.checkNotNullParameter(clientInfoInterceptor, "clientInfoInterceptor");
        Intrinsics.checkNotNullParameter(userAgentInterceptor, "userAgentInterceptor");
        Object objCreate = retrofitBuilder.baseUrl(endpointProvider.getE3EndpointUrl()).addConverterFactory(GsonConverterFactory.create()).client(okHttpClientFactory.getOkHttpClient(CookieJar.NO_COOKIES).newBuilder().addInterceptor(clientInfoInterceptor).addInterceptor(userAgentInterceptor).build()).build().create(CookielessUserLogoutApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (CookielessUserLogoutApi) objCreate;
    }

    @NotNull
    public final AbstractC80849q<SuggestionV4> provideCurrentLocationSuggestionObservable(@NotNull IPOSInfoProvider posInfoProvider, @NotNull ISuggestionV4Services suggestionServices, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(suggestionServices, "suggestionServices");
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC80849q<Location> abstractC80849qCreate = CurrentLocationObservable.create(context);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCreate, "create(...)");
        return CurrentLocationSuggestionProvider.currentLocationSuggestion$default(new CurrentLocationSuggestionProvider(posInfoProvider, suggestionServices, abstractC80849qCreate), null, 1, null);
    }

    @NotNull
    public final FlightServicesSource provideFlightServices(@NotNull EndpointProviderInterface endpointProviderInterface, @NotNull OkHttpClient client, @NotNull Interceptor interceptor, @BexInterceptor(BexInterceptors.UIS_PRIME_MERGE) @NotNull Interceptor uisPrimeMergeTraceIdInterceptor) {
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(uisPrimeMergeTraceIdInterceptor, "uisPrimeMergeTraceIdInterceptor");
        String e3EndpointUrl = endpointProviderInterface.getE3EndpointUrl();
        List listM123530q = C41063f.m123530q(interceptor, uisPrimeMergeTraceIdInterceptor);
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new FlightServicesProvider(e3EndpointUrl, client, listM123530q, abstractC80857yM245982b, abstractC80857yM239500d);
    }

    @NotNull
    public final GooglePlacesDataSource provideGooglePlacesDataSource(@NotNull PlacesClient placesClient) {
        Intrinsics.checkNotNullParameter(placesClient, "placesClient");
        return new GooglePlacesNetworkDataSource(placesClient);
    }

    @NotNull
    public final GooglePlacesService provideGooglePlacesService(@NotNull Retrofit.Builder builder, @NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient client) throws SecurityException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Object objCreate = builder.baseUrl(endpointProvider.getGooglePlacesEndPointUrl()).addConverterFactory(GsonConverterFactory.create(new C19427e())).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(client.newBuilder().build()).build().create(GooglePlacesService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (GooglePlacesService) objCreate;
    }

    @NotNull
    public final MerchandisingCampaignServices provideGraphQlCampaignService(@NotNull EndpointProviderInterface endpointProviderInterface, @NotNull OkHttpClient client, @BexInterceptor(BexInterceptors.GQL_INFO) @NotNull Interceptor baseInterceptor, @BexInterceptor(BexInterceptors.MERCH) @NotNull Interceptor merchInterceptor, @NotNull IContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(baseInterceptor, "baseInterceptor");
        Intrinsics.checkNotNullParameter(merchInterceptor, "merchInterceptor");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        String graphQLEndpointUrl = endpointProviderInterface.getGraphQLEndpointUrl();
        ArrayList arrayList = new ArrayList();
        arrayList.add(baseInterceptor);
        arrayList.add(merchInterceptor);
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new GraphQLMerchandisingCampaignService(graphQLEndpointUrl, client, arrayList, abstractC80857yM245982b, abstractC80857yM239500d, contextInputProvider);
    }

    @NotNull
    public final GrowthAppContext provideGrowthAppContext(@NotNull GrowthAppContextImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final LXRemoteDataSource provideLXRemoteDataSource(@NotNull C43325c apolloClient, @NotNull Rx3ApolloSource rx3ApolloSource) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        return new LXRemoteDataSourceImpl(apolloClient, rx3ApolloSource);
    }

    @NotNull
    public final MesoEventApi provideMesoEventApi(@NotNull EndpointProviderInterface endpointProvider, @NotNull InterfaceC74584p httpClientProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(httpClientProvider, "httpClientProvider");
        Object objCreate = new Retrofit.Builder().client(InterfaceC74584p.a.m234658a(httpClientProvider, null, 1, null).newBuilder().build()).baseUrl(endpointProvider.getE3EndpointUrl()).build().create(MesoEventApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (MesoEventApi) objCreate;
    }

    @NotNull
    public final PropertySearchRemoteDataSource providePropertySearchRemoteDateSource(@NotNull C43325c apolloClient, @NotNull Rx3ApolloSource rx3ApolloSource) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        return new PropertySearchRemoteDataSourceImpl(apolloClient, rx3ApolloSource);
    }

    @NotNull
    public final AuthRefreshApi provideRefreshApi(@NotNull OkHttpClient client, @NotNull Interceptor interceptor, @NotNull Retrofit.Builder retrofitBuilder, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(retrofitBuilder, "retrofitBuilder");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        OkHttpClient.Builder builderNewBuilder = client.newBuilder();
        builderNewBuilder.addInterceptor(interceptor);
        Object objCreate = retrofitBuilder.baseUrl(endpointProvider.getE3EndpointUrl()).client(builderNewBuilder.build()).addConverterFactory(GsonConverterFactory.create()).build().create(AuthRefreshApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (AuthRefreshApi) objCreate;
    }

    @NotNull
    public final SearchHistoryRemoteDataSource provideSearchHistoryRemoteDataSource(@NotNull SearchHistoryRemoteDataSourceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final SearchSuggestionDataSource provideSearchSuggestionDataSource(@NotNull SuggestionService suggestionService, @NotNull ABTestEvaluator abTestEvaluator, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(suggestionService, "suggestionService");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new SearchSuggestionNetworkDataSource(suggestionService, abstractC80857yM245982b, abstractC80857yM239500d, abTestEvaluator, tnLEvaluator);
    }

    @NotNull
    public final SuggestionService provideSuggestionService(@NotNull Retrofit.Builder builder, @NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient client, @NotNull Interceptor interceptor, @BexInterceptor(BexInterceptors.ESS) @NotNull Interceptor essRequestInterceptor) throws SecurityException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(essRequestInterceptor, "essRequestInterceptor");
        Object objCreate = builder.baseUrl(endpointProvider.getEssEndpointUrl()).addConverterFactory(GsonConverterFactory.create(new C19427e())).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(client.newBuilder().addInterceptor(interceptor).addInterceptor(essRequestInterceptor).build()).build().create(SuggestionService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (SuggestionService) objCreate;
    }

    @NotNull
    public final TripFolderService provideTripFolderService(@NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient client, @NotNull Interceptor interceptor, @BexInterceptor(BexInterceptors.SATELLITE) @NotNull Interceptor satelliteInterceptor, @NotNull ABTestEvaluator abTestEvaluator, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(satelliteInterceptor, "satelliteInterceptor");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(C9869R.string.trip_details_client_key);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String e3EndpointUrl = endpointProvider.getE3EndpointUrl();
        AbstractC80857y abstractC80857yM239501e = C76443a.m239501e();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239501e, "single(...)");
        return new TripFolderServiceImpl(e3EndpointUrl, client, interceptor, satelliteInterceptor, abTestEvaluator, string, abstractC80857yM239501e);
    }

    @NotNull
    public final UISPrimeAPI provideUISPrimeApi(@NotNull Retrofit.Builder retrofitBuilder, @NotNull EndpointProviderInterface endpointProvider, @NotNull OKHttpClientFactory okHttpClientFactory, @NotNull EGReadOnlyCookieJar cookieJar, @BexInterceptor(BexInterceptors.UIS_PRIME) @NotNull Interceptor interceptor, @BexInterceptor(BexInterceptors.OFFLINE_REQUEST_HEADER) @NotNull OfflineRequestHeaderInterceptor headerInterceptor) throws SecurityException {
        Intrinsics.checkNotNullParameter(retrofitBuilder, "retrofitBuilder");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(okHttpClientFactory, "okHttpClientFactory");
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(headerInterceptor, "headerInterceptor");
        Object objCreate = retrofitBuilder.baseUrl(endpointProvider.getE3EndpointUrl()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(okHttpClientFactory.getOkHttpClient(cookieJar).newBuilder().addInterceptor(interceptor).addInterceptor(headerInterceptor).build()).build().create(UISPrimeAPI.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (UISPrimeAPI) objCreate;
    }
}
