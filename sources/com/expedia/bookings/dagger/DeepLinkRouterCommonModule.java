package com.expedia.bookings.dagger;

import android.content.Context;
import android.content.res.AssetManager;
import com.expedia.bookings.androidcommon.utils.DeeplinkTraceIdProvider;
import com.expedia.bookings.androidcommon.utils.DeeplinkTraceIdProviderImpl;
import com.expedia.bookings.data.pos.PointOfSaleProvider;
import com.expedia.bookings.data.pos.SiteConfigProvider;
import com.expedia.bookings.deeplink.ActivityDeepLinkParser;
import com.expedia.bookings.deeplink.AffiliateShopDeeplinkHandler;
import com.expedia.bookings.deeplink.AffiliateShopDeeplinkHandlerImpl;
import com.expedia.bookings.deeplink.AffiliateShopDeeplinkParser;
import com.expedia.bookings.deeplink.AffiliateShopDeeplinkParserImpl;
import com.expedia.bookings.deeplink.CommunicationCenterDeepLinkParserHelper;
import com.expedia.bookings.deeplink.CustomDeepLinkParser;
import com.expedia.bookings.deeplink.DeepLinkIntentExtra;
import com.expedia.bookings.deeplink.DeepLinkIntentExtraImpl;
import com.expedia.bookings.deeplink.DeepLinkLogger;
import com.expedia.bookings.deeplink.DeepLinkLoggerImpl;
import com.expedia.bookings.deeplink.DeepLinkParser;
import com.expedia.bookings.deeplink.DeeplinkRedirectResolver;
import com.expedia.bookings.deeplink.FlightsMetaDeepLinkParser;
import com.expedia.bookings.deeplink.HomeDeepLinkParserHelper;
import com.expedia.bookings.deeplink.HomeDeepLinkParserHelperImpl;
import com.expedia.bookings.deeplink.LandingDeepLinkParserHelper;
import com.expedia.bookings.deeplink.LandingDeepLinkParserHelperImpl;
import com.expedia.bookings.deeplink.LegParser;
import com.expedia.bookings.deeplink.MarketingDeepLinkData;
import com.expedia.bookings.deeplink.MerchandisingCampaignDeepLinkParserHelper;
import com.expedia.bookings.deeplink.MerchandisingCampaignDeepLinkParserHelperImpl;
import com.expedia.bookings.deeplink.PointOfSaleDateFormatProvider;
import com.expedia.bookings.deeplink.PointOfSaleDateFormatSource;
import com.expedia.bookings.deeplink.ProductFlavorShortlyHostnameProvider;
import com.expedia.bookings.deeplink.RootDeepLinkParser;
import com.expedia.bookings.deeplink.RootDeepLinkParserImpl;
import com.expedia.bookings.deeplink.ShortlyHostnameSource;
import com.expedia.bookings.deeplink.TripsDeepLinkParserHelper;
import com.expedia.bookings.deeplink.UniversalDeepLinkParser;
import com.expedia.bookings.deeplink.VrboDeepLinkParserHelper;
import com.expedia.bookings.deeplink.VrboTripsDeepLinkParserHelperImpl;
import com.expedia.bookings.deeplink.helper.AppGrowthParserHelper;
import com.expedia.bookings.deeplink.hob.HobDeeplinkParser;
import com.expedia.bookings.deeplink.usertoken.MatchUserTokenManager;
import com.expedia.bookings.deeplink.usertoken.MatchUserTokenManagerImpl;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.featureconfig.ProductFlavorFeatureConfiguration;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.interceptors.DeepLinkInterceptor;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.sdui.deeplink.TripsDeepLinkFactory;
import com.expedia.bookings.sdui.deeplink.TripsDeepLinkFactoryImpl;
import com.expedia.bookings.sdui.deeplink.TripsDeepLinkParser;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.deeplinks.DeeplinkRedirectService;
import com.expedia.bookings.services.usertoken.MatchUserTokenApi;
import com.expedia.bookings.services.usertoken.MatchUserTokenService;
import com.expedia.bookings.services.usertoken.MatchUserTokenServiceImpl;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tnl.TnLProvider;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.google.gson.C19428f;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import ut3.C76443a;
import vs3.C78305b;
import ws3.AbstractC80857y;

/* compiled from: DeepLinkRouterCommonModule.kt */
@Metadata(m122959d1 = {"\u0000ò\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J°\u0001\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u000e\b\u0001\u00104\u001a\b\u0012\u0004\u0012\u000206052\u0006\u00107\u001a\u0002082\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0007J\u0015\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020AH\u0001¢\u0006\u0002\bBJ\u0010\u0010C\u001a\u00020\u00132\u0006\u0010D\u001a\u00020EH\u0007J\u0010\u0010F\u001a\u0002082\u0006\u0010G\u001a\u00020HH\u0007J\u0010\u0010I\u001a\u00020\u00072\u0006\u0010G\u001a\u00020+H\u0007J\u0018\u0010J\u001a\b\u0012\u0004\u0012\u000206052\b\b\u0001\u0010K\u001a\u00020LH\u0007J\b\u0010M\u001a\u00020NH\u0007J\u0010\u0010O\u001a\u00020\u001d2\u0006\u0010P\u001a\u00020QH\u0007J\u0010\u0010R\u001a\u00020%2\u0006\u0010G\u001a\u00020SH\u0007J\u0010\u0010T\u001a\u00020-2\u0006\u0010G\u001a\u00020UH\u0007J\u0010\u0010V\u001a\u00020/2\u0006\u0010G\u001a\u00020WH\u0007J\u0010\u0010X\u001a\u0002032\u0006\u0010G\u001a\u00020YH\u0007J\u0010\u0010Z\u001a\u00020Q2\u0006\u0010K\u001a\u00020LH\u0007J/\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020`2\b\b\u0001\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020dH\u0001¢\u0006\u0002\beJ\u0010\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u00020iH\u0007J\u0010\u0010j\u001a\u00020b2\u0006\u0010a\u001a\u00020kH\u0007J\u0010\u0010l\u001a\u00020m2\u0006\u0010G\u001a\u00020nH\u0007J\u0010\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u00020rH\u0007J*\u0010s\u001a\u00020r2\u0006\u0010t\u001a\u00020^2\b\b\u0001\u0010a\u001a\u00020b2\u0006\u0010u\u001a\u00020v2\u0006\u0010_\u001a\u00020`H\u0007J\u0010\u0010w\u001a\u00020>2\u0006\u0010G\u001a\u00020xH\u0007J\u0018\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020~H\u0007J\u0011\u0010\u007f\u001a\u00030\u0080\u00012\u0006\u0010G\u001a\u00020zH\u0007¨\u0006\u0081\u0001"}, m122960d2 = {"Lcom/expedia/bookings/dagger/DeepLinkRouterCommonModule;", "", "<init>", "()V", "provideRootDeepLinkParser", "Lcom/expedia/bookings/deeplink/RootDeepLinkParser;", "customDeepLinkParser", "Lcom/expedia/bookings/deeplink/DeepLinkParser;", "universalDeepLinkParser", "Lcom/expedia/bookings/deeplink/UniversalDeepLinkParser;", "deeplinkRedirectResolver", "Lcom/expedia/bookings/deeplink/DeeplinkRedirectResolver;", "deepLinkLogger", "Lcom/expedia/bookings/deeplink/DeepLinkLogger;", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "matchUserTokenManager", "Lcom/expedia/bookings/deeplink/usertoken/MatchUserTokenManager;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "hobDeeplinkParser", "Lcom/expedia/bookings/deeplink/hob/HobDeeplinkParser;", "provideCustomDeepLinkParser", "customParser", "Lcom/expedia/bookings/deeplink/CustomDeepLinkParser;", "provideUniversalDeepLinkParser", "pointOfSaleDateFormatSource", "Lcom/expedia/bookings/deeplink/PointOfSaleDateFormatSource;", "tripsDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/TripsDeepLinkParserHelper;", "appGrowthParserHelper", "Lcom/expedia/bookings/deeplink/helper/AppGrowthParserHelper;", "legParser", "Lcom/expedia/bookings/deeplink/LegParser;", "homeDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/HomeDeepLinkParserHelper;", "activityDeepLinkParser", "Lcom/expedia/bookings/deeplink/ActivityDeepLinkParser;", "flightsMetaDeepLinkParser", "Lcom/expedia/bookings/deeplink/FlightsMetaDeepLinkParser;", "tripsDeepLinkParser", "Lcom/expedia/bookings/sdui/deeplink/TripsDeepLinkParser;", "merchandisingCampaignDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/MerchandisingCampaignDeepLinkParserHelper;", "landingDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/LandingDeepLinkParserHelper;", "pointOfSaleProvider", "Lcom/expedia/bookings/data/pos/PointOfSaleProvider;", "deepLinkIntentExtra", "Lcom/expedia/bookings/deeplink/DeepLinkIntentExtra;", "domainSet", "", "", "vrboDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/VrboDeepLinkParserHelper;", "couponDeepLinkData", "Lcom/expedia/bookings/deeplink/MarketingDeepLinkData;", "communicationCenterDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLinkParserHelper;", "affiliateShopDeeplinkParser", "Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkParser;", "provideDeepLinkLogger", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "provideDeepLinkLogger$project_travelocityRelease", "provideMatchUserTokenManager", "matchUserTokenManagerImpl", "Lcom/expedia/bookings/deeplink/usertoken/MatchUserTokenManagerImpl;", "provideVrboDeepLinkParserHelper", "impl", "Lcom/expedia/bookings/deeplink/VrboTripsDeepLinkParserHelperImpl;", "providesTripsDeepLinkParser", "provideSiteConfigProvider", "context", "Landroid/content/Context;", "providesTripsDeepLinkFactory", "Lcom/expedia/bookings/sdui/deeplink/TripsDeepLinkFactory;", "providePointOfSaleDateFormatSource", "assetManager", "Landroid/content/res/AssetManager;", "provedHomeDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/HomeDeepLinkParserHelperImpl;", "provideMerchandisingCampaignDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/MerchandisingCampaignDeepLinkParserHelperImpl;", "provideLandingDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/LandingDeepLinkParserHelperImpl;", "provideDeepLinkIntentExtra", "Lcom/expedia/bookings/deeplink/DeepLinkIntentExtraImpl;", "provideAssetManager", "provideDeeplinkRedirectService", "Lcom/expedia/bookings/services/deeplinks/DeeplinkRedirectService;", "client", "Lokhttp3/OkHttpClient;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "interceptor", "Lokhttp3/Interceptor;", "tnLProvider", "Lcom/expedia/bookings/tnl/TnLProvider;", "provideDeeplinkRedirectService$project_travelocityRelease", "provideShortlyHostnameSource", "Lcom/expedia/bookings/deeplink/ShortlyHostnameSource;", "config", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "provideDeepLinkInterceptor", "Lcom/expedia/bookings/interceptors/DeepLinkInterceptor;", "provideDeepLinkTraceId", "Lcom/expedia/bookings/androidcommon/utils/DeeplinkTraceIdProvider;", "Lcom/expedia/bookings/androidcommon/utils/DeeplinkTraceIdProviderImpl;", "provideMatchUserTokenService", "Lcom/expedia/bookings/services/usertoken/MatchUserTokenService;", "matchUserTokenApi", "Lcom/expedia/bookings/services/usertoken/MatchUserTokenApi;", "provideMatchUserTokenAPI", "okHttpClient", "retrofitBuilder", "Lretrofit2/Retrofit$Builder;", "provideAffiliateShopDeeplinkParser", "Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkParserImpl;", "provideAffiliateShopDeeplinkHandlerImpl", "Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkHandlerImpl;", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "provideAffiliateShopDeeplinkHandler", "Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkHandler;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule {
    public static final int $stable = 0;

    @NotNull
    public final HomeDeepLinkParserHelper provedHomeDeepLinkParserHelper(@NotNull HomeDeepLinkParserHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final AffiliateShopDeeplinkHandler provideAffiliateShopDeeplinkHandler(@NotNull AffiliateShopDeeplinkHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final AffiliateShopDeeplinkHandlerImpl provideAffiliateShopDeeplinkHandlerImpl(@NotNull NavUtilsWrapper navUtilsWrapper, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        return new AffiliateShopDeeplinkHandlerImpl(tnLEvaluator, navUtilsWrapper);
    }

    @NotNull
    public final AffiliateShopDeeplinkParser provideAffiliateShopDeeplinkParser(@NotNull AffiliateShopDeeplinkParserImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final AssetManager provideAssetManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AssetManager assets = context.getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        return assets;
    }

    @NotNull
    public final DeepLinkParser provideCustomDeepLinkParser(@NotNull CustomDeepLinkParser customParser) {
        Intrinsics.checkNotNullParameter(customParser, "customParser");
        return customParser;
    }

    @NotNull
    public final DeepLinkIntentExtra provideDeepLinkIntentExtra(@NotNull DeepLinkIntentExtraImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final Interceptor provideDeepLinkInterceptor(@NotNull DeepLinkInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        return interceptor;
    }

    @NotNull
    public final DeepLinkLogger provideDeepLinkLogger$project_travelocityRelease(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        return new DeepLinkLoggerImpl(systemEventLogger);
    }

    @NotNull
    public final DeeplinkTraceIdProvider provideDeepLinkTraceId(@NotNull DeeplinkTraceIdProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final DeeplinkRedirectService provideDeeplinkRedirectService$project_travelocityRelease(@NotNull OkHttpClient client, @NotNull EndpointProviderInterface endpointProvider, @NotNull Interceptor interceptor, @NotNull TnLProvider tnLProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(tnLProvider, "tnLProvider");
        String e3EndpointUrl = endpointProvider.getE3EndpointUrl();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new DeeplinkRedirectService(client, e3EndpointUrl, abstractC80857yM239500d, tnLProvider, interceptor);
    }

    @NotNull
    public final LandingDeepLinkParserHelper provideLandingDeepLinkParserHelper(@NotNull LandingDeepLinkParserHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MatchUserTokenApi provideMatchUserTokenAPI(@NotNull OkHttpClient okHttpClient, @NotNull Interceptor interceptor, @NotNull Retrofit.Builder retrofitBuilder, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(retrofitBuilder, "retrofitBuilder");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Object objCreate = retrofitBuilder.baseUrl(endpointProvider.getE3EndpointUrl()).addConverterFactory(GsonConverterFactory.create(new C19428f().m53935c())).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(okHttpClient.newBuilder().addInterceptor(interceptor).build()).build().create(MatchUserTokenApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (MatchUserTokenApi) objCreate;
    }

    @NotNull
    public final MatchUserTokenManager provideMatchUserTokenManager(@NotNull MatchUserTokenManagerImpl matchUserTokenManagerImpl) {
        Intrinsics.checkNotNullParameter(matchUserTokenManagerImpl, "matchUserTokenManagerImpl");
        return matchUserTokenManagerImpl;
    }

    @NotNull
    public final MatchUserTokenService provideMatchUserTokenService(@NotNull MatchUserTokenApi matchUserTokenApi) {
        Intrinsics.checkNotNullParameter(matchUserTokenApi, "matchUserTokenApi");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new MatchUserTokenServiceImpl(matchUserTokenApi, abstractC80857yM245982b, abstractC80857yM239500d);
    }

    @NotNull
    public final MerchandisingCampaignDeepLinkParserHelper provideMerchandisingCampaignDeepLinkParserHelper(@NotNull MerchandisingCampaignDeepLinkParserHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final PointOfSaleDateFormatSource providePointOfSaleDateFormatSource(@NotNull AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        return new PointOfSaleDateFormatProvider(assetManager);
    }

    @NotNull
    public final RootDeepLinkParser provideRootDeepLinkParser(@NotNull DeepLinkParser customDeepLinkParser, @NotNull UniversalDeepLinkParser universalDeepLinkParser, @NotNull DeeplinkRedirectResolver deeplinkRedirectResolver, @NotNull DeepLinkLogger deepLinkLogger, @NotNull UserState userState, @NotNull BuildConfigProvider buildConfigProvider, @NotNull MatchUserTokenManager matchUserTokenManager, @NotNull FeatureSource featureSource, @NotNull HobDeeplinkParser hobDeeplinkParser) {
        Intrinsics.checkNotNullParameter(customDeepLinkParser, "customDeepLinkParser");
        Intrinsics.checkNotNullParameter(universalDeepLinkParser, "universalDeepLinkParser");
        Intrinsics.checkNotNullParameter(deeplinkRedirectResolver, "deeplinkRedirectResolver");
        Intrinsics.checkNotNullParameter(deepLinkLogger, "deepLinkLogger");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(matchUserTokenManager, "matchUserTokenManager");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(hobDeeplinkParser, "hobDeeplinkParser");
        return new RootDeepLinkParserImpl(customDeepLinkParser, universalDeepLinkParser, deeplinkRedirectResolver, deepLinkLogger, userState, matchUserTokenManager, featureSource, buildConfigProvider, hobDeeplinkParser);
    }

    @NotNull
    public final ShortlyHostnameSource provideShortlyHostnameSource(@NotNull BaseFeatureConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new ProductFlavorShortlyHostnameProvider(config);
    }

    @NotNull
    public final Set<String> provideSiteConfigProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AssetManager assets = context.getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        String siteConfigurationPath = ProductFlavorFeatureConfiguration.getInstance().getSiteConfigurationPath();
        Intrinsics.checkNotNullExpressionValue(siteConfigurationPath, "getSiteConfigurationPath(...)");
        return new SiteConfigProvider(assets, siteConfigurationPath).getDomains();
    }

    @NotNull
    public final UniversalDeepLinkParser provideUniversalDeepLinkParser(@NotNull PointOfSaleDateFormatSource pointOfSaleDateFormatSource, @NotNull TripsDeepLinkParserHelper tripsDeepLinkParserHelper, @NotNull AppGrowthParserHelper appGrowthParserHelper, @NotNull LegParser legParser, @NotNull FeatureSource featureSource, @NotNull HomeDeepLinkParserHelper homeDeepLinkParserHelper, @NotNull ActivityDeepLinkParser activityDeepLinkParser, @NotNull FlightsMetaDeepLinkParser flightsMetaDeepLinkParser, @NotNull TripsDeepLinkParser tripsDeepLinkParser, @NotNull MerchandisingCampaignDeepLinkParserHelper merchandisingCampaignDeepLinkParserHelper, @NotNull LandingDeepLinkParserHelper landingDeepLinkParserHelper, @NotNull PointOfSaleProvider pointOfSaleProvider, @NotNull DeepLinkIntentExtra deepLinkIntentExtra, @NotNull Set<String> domainSet, @NotNull VrboDeepLinkParserHelper vrboDeepLinkParserHelper, @NotNull DeepLinkLogger deepLinkLogger, @NotNull BuildConfigProvider buildConfigProvider, @NotNull MarketingDeepLinkData couponDeepLinkData, @NotNull CommunicationCenterDeepLinkParserHelper communicationCenterDeepLinkParserHelper, @NotNull AffiliateShopDeeplinkParser affiliateShopDeeplinkParser) {
        Intrinsics.checkNotNullParameter(pointOfSaleDateFormatSource, "pointOfSaleDateFormatSource");
        Intrinsics.checkNotNullParameter(tripsDeepLinkParserHelper, "tripsDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(appGrowthParserHelper, "appGrowthParserHelper");
        Intrinsics.checkNotNullParameter(legParser, "legParser");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(homeDeepLinkParserHelper, "homeDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(activityDeepLinkParser, "activityDeepLinkParser");
        Intrinsics.checkNotNullParameter(flightsMetaDeepLinkParser, "flightsMetaDeepLinkParser");
        Intrinsics.checkNotNullParameter(tripsDeepLinkParser, "tripsDeepLinkParser");
        Intrinsics.checkNotNullParameter(merchandisingCampaignDeepLinkParserHelper, "merchandisingCampaignDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(landingDeepLinkParserHelper, "landingDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(pointOfSaleProvider, "pointOfSaleProvider");
        Intrinsics.checkNotNullParameter(deepLinkIntentExtra, "deepLinkIntentExtra");
        Intrinsics.checkNotNullParameter(domainSet, "domainSet");
        Intrinsics.checkNotNullParameter(vrboDeepLinkParserHelper, "vrboDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(deepLinkLogger, "deepLinkLogger");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(couponDeepLinkData, "couponDeepLinkData");
        Intrinsics.checkNotNullParameter(communicationCenterDeepLinkParserHelper, "communicationCenterDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(affiliateShopDeeplinkParser, "affiliateShopDeeplinkParser");
        String url = pointOfSaleProvider.getPointOfSale().getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        return new UniversalDeepLinkParser(pointOfSaleDateFormatSource, featureSource, tripsDeepLinkParserHelper, appGrowthParserHelper, legParser, homeDeepLinkParserHelper, activityDeepLinkParser, landingDeepLinkParserHelper, flightsMetaDeepLinkParser, tripsDeepLinkParser, merchandisingCampaignDeepLinkParserHelper, url, domainSet, deepLinkIntentExtra, vrboDeepLinkParserHelper, deepLinkLogger, buildConfigProvider, couponDeepLinkData, communicationCenterDeepLinkParserHelper, affiliateShopDeeplinkParser);
    }

    @NotNull
    public final VrboDeepLinkParserHelper provideVrboDeepLinkParserHelper(@NotNull VrboTripsDeepLinkParserHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TripsDeepLinkFactory providesTripsDeepLinkFactory() {
        return TripsDeepLinkFactoryImpl.INSTANCE;
    }

    @NotNull
    public final DeepLinkParser providesTripsDeepLinkParser(@NotNull TripsDeepLinkParser impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
