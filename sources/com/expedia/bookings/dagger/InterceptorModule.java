package com.expedia.bookings.dagger;

import android.content.Context;
import android.content.res.Resources;
import bb.InterfaceC6282a;
import com.expedia.analytics.legacy.UISPrimeMergeInterceptor;
import com.expedia.bookings.Apollo4MigrationInterceptorHelperKt;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.data.pos.PointOfSale;
import com.expedia.bookings.hmac.HMACInterceptor;
import com.expedia.bookings.hmac.NTPDateTimeSource;
import com.expedia.bookings.hmac.NTPUDPClientFactory;
import com.expedia.bookings.hmac.SaltSourceImpl;
import com.expedia.bookings.hmac.SelectingDateTimeSource;
import com.expedia.bookings.hmac.ServerDateClient;
import com.expedia.bookings.hmac.ServerDateTimeSource;
import com.expedia.bookings.http.ClientInfoInterceptor;
import com.expedia.bookings.http.DeviceUserAgentIdInterceptor;
import com.expedia.bookings.http.SessionCookieControllerImpl;
import com.expedia.bookings.http.TravelGraphRequestInterceptor;
import com.expedia.bookings.http.XPageIdInterceptor;
import com.expedia.bookings.interceptors.AdditionalInformationInterceptor;
import com.expedia.bookings.interceptors.Apollo4OperationHeaderInterceptor;
import com.expedia.bookings.interceptors.AutoSignOutInterceptor;
import com.expedia.bookings.interceptors.CacheControlStaleIfErrorInterceptor;
import com.expedia.bookings.interceptors.CacheHeaderInterceptor;
import com.expedia.bookings.interceptors.FirebasePerformanceInterceptor;
import com.expedia.bookings.interceptors.GraphQLInformationInterceptor;
import com.expedia.bookings.interceptors.OfflineRequestHeaderApolloInterceptor;
import com.expedia.bookings.interceptors.OfflineRequestHeaderInterceptor;
import com.expedia.bookings.interceptors.PerformanceTrackerApolloInterceptor;
import com.expedia.bookings.interceptors.UISPrimeInterceptor;
import com.expedia.bookings.interceptors.UISPrimeMergeTraceIdInterceptor;
import com.expedia.bookings.interceptors.customheader.CustomHeaderInterceptor;
import com.expedia.bookings.merchandising.MerchandisingCampaignRequestHeadersInterceptor;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.utils.SessionCookieController;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.universallogin.EGSessionTokenDecodeInterceptor;
import com.expedia.bookings.utils.AppEvent;
import com.expedia.bookings.utils.CookieMonitorInterceptor;
import com.expedia.bookings.utils.CookieParser;
import com.expedia.bookings.utils.CurrentDomainSource;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.DateTimeSourceImpl;
import com.expedia.bookings.utils.ServicesUtil;
import com.expedia.bookings.utils.exceptions.ApolloExceptionHandlerInterceptor;
import com.expedia.bookings.utils.exceptions.OkHttpExceptionHandlerInterceptor;
import com.expedia.bookings.utils.networklogging.NetworkCallLoggingInterceptor;
import com.expedia.interceptors.ShoppingLobInterceptor;
import com.expedia.packages.psr.common.interceptors.PackagesNetworkLoggingInterceptor;
import com.expedia.packages.psr.common.interceptors.PackagesUISPrimeMergeTraceIdInterceptor;
import com.expedia.packages.udp.PackageXPageIDInterceptor;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import ok0.C57832a;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import sg0.C68666b;
import vt3.AbstractC78335e;
import zg0.InterfaceC87229h;

/* compiled from: InterceptorModule.kt */
@Metadata(m122959d1 = {"\u0000Â\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0007¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b-\u0010\u001eJ-\u00103\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020.2\f\u00102\u001a\b\u0012\u0004\u0012\u00020100H\u0007¢\u0006\u0004\b3\u00104J\u0017\u00108\u001a\u00020\u00062\u0006\u0010(\u001a\u000205H\u0001¢\u0006\u0004\b6\u00107J\u000f\u0010<\u001a\u000209H\u0001¢\u0006\u0004\b:\u0010;J5\u0010E\u001a\u00020\u00062\f\u0010?\u001a\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u000209H\u0007¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020\u00062\u0006\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\u00062\u0006\u0010L\u001a\u00020KH\u0007¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u00062\u0006\u0010P\u001a\u00020OH\u0007¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\u00062\u0006\u0010(\u001a\u00020UH\u0007¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\u00062\u0006\u0010(\u001a\u00020XH\u0007¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020\u00062\u0006\u0010(\u001a\u00020[H\u0007¢\u0006\u0004\b\\\u0010]J\u0017\u0010_\u001a\u00020^2\u0006\u0010(\u001a\u00020XH\u0007¢\u0006\u0004\b_\u0010`J\u0017\u0010b\u001a\u00020\u00182\u0006\u0010(\u001a\u00020aH\u0007¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u00182\u0006\u0010(\u001a\u00020dH\u0007¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020\u00062\u0006\u0010(\u001a\u00020gH\u0007¢\u0006\u0004\bh\u0010iJ\u0017\u0010k\u001a\u00020\u00062\u0006\u0010(\u001a\u00020jH\u0007¢\u0006\u0004\bk\u0010lJ\u0017\u0010n\u001a\u00020\u00062\u0006\u0010(\u001a\u00020mH\u0007¢\u0006\u0004\bn\u0010oJ\u0017\u0010q\u001a\u00020\u00182\u0006\u0010(\u001a\u00020pH\u0007¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u00020\u00182\u0006\u0010(\u001a\u00020sH\u0007¢\u0006\u0004\bt\u0010uJ\u0017\u0010w\u001a\u00020\u00182\u0006\u0010(\u001a\u00020vH\u0007¢\u0006\u0004\bw\u0010xJ\u0017\u0010z\u001a\u00020\u00062\u0006\u0010(\u001a\u00020yH\u0007¢\u0006\u0004\bz\u0010{J\u0017\u0010}\u001a\u00020\u00062\u0006\u0010(\u001a\u00020|H\u0007¢\u0006\u0004\b}\u0010~J\u001a\u0010\u0080\u0001\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u007fH\u0007¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001b\u0010\u0083\u0001\u001a\u00020\u00062\u0007\u0010(\u001a\u00030\u0082\u0001H\u0007¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001b\u0010\u0086\u0001\u001a\u00020\u00182\u0007\u0010(\u001a\u00030\u0085\u0001H\u0007¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001b\u0010\u0089\u0001\u001a\u00020\u00182\u0007\u0010(\u001a\u00030\u0088\u0001H\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008b\u0001"}, m122960d2 = {"Lcom/expedia/bookings/dagger/InterceptorModule;", "", "<init>", "()V", "Lcom/expedia/bookings/interceptors/AdditionalInformationInterceptor;", "additionalInformationInterceptor", "Lokhttp3/Interceptor;", "provideRequestInterceptor", "(Lcom/expedia/bookings/interceptors/AdditionalInformationInterceptor;)Lokhttp3/Interceptor;", "provideTemplateDeviceInformationInterceptor", "Lcom/expedia/bookings/interceptors/UISPrimeInterceptor;", "uisPrimeInterceptor", "provideUisPrimeRequestInterceptor", "(Lcom/expedia/bookings/interceptors/UISPrimeInterceptor;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/interceptors/CacheHeaderInterceptor;", "cacheHeaderInterceptor", "provideCacheHeaderInterceptor", "(Lcom/expedia/bookings/interceptors/CacheHeaderInterceptor;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/interceptors/OfflineRequestHeaderInterceptor;", "offlineRequestHeaderInterceptor", "provideOfflineRequestHeaderInterceptor", "(Lcom/expedia/bookings/interceptors/OfflineRequestHeaderInterceptor;)Lcom/expedia/bookings/interceptors/OfflineRequestHeaderInterceptor;", "Lcom/expedia/bookings/interceptors/OfflineRequestHeaderApolloInterceptor;", "offlineRequestHeaderApolloInterceptor", "Lbb/a;", "provideOfflineRequestHeaderInterceptorGraphQL", "(Lcom/expedia/bookings/interceptors/OfflineRequestHeaderApolloInterceptor;)Lbb/a;", "Landroid/content/Context;", "context", "provideGaiaRequestInterceptor", "(Landroid/content/Context;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "duaIdProvider", "provideESSInterceptor", "(Landroid/content/Context;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "provideTravelGraphInterceptor", "(Landroid/content/Context;Lcom/expedia/bookings/server/EndpointProviderInterface;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/interceptors/GraphQLInformationInterceptor;", "impl", "provideGraphQlInfoInterceptor", "(Lcom/expedia/bookings/interceptors/GraphQLInformationInterceptor;)Lokhttp3/Interceptor;", "provideNoOpInterceptor", "()Lokhttp3/Interceptor;", "provideSatelliteRequestInterceptor", "Lcom/expedia/bookings/utils/CurrentDomainSource;", "currentDomainSource", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "eventLogger", "provideHmacInterceptor", "(Landroid/content/Context;Lcom/expedia/bookings/utils/CurrentDomainSource;Lmr3/a;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/dagger/UserAgentInterceptor;", "provideUserAgentInterceptor$project_travelocityRelease", "(Lcom/expedia/bookings/dagger/UserAgentInterceptor;)Lokhttp3/Interceptor;", "provideUserAgentInterceptor", "Lcom/expedia/bookings/platformfeatures/utils/SessionCookieController;", "provideCookieMonitorController$project_travelocityRelease", "()Lcom/expedia/bookings/platformfeatures/utils/SessionCookieController;", "provideCookieMonitorController", "Lvt3/e;", "Lcom/expedia/bookings/utils/AppEvent;", "loggerSubject", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/utils/CookieParser;", "cookieParser", "sessionCookieController", "provideCookieMonitorInterceptor", "(Lvt3/e;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/utils/CookieParser;Lcom/expedia/bookings/platformfeatures/utils/SessionCookieController;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/interceptors/AutoSignOutInterceptor;", "autoSignOutInterceptor", "provideAutoSignOutInterceptor", "(Lcom/expedia/bookings/interceptors/AutoSignOutInterceptor;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/http/DeviceUserAgentIdInterceptor;", "duaidProvider", "provideDuaId", "(Lcom/expedia/bookings/http/DeviceUserAgentIdInterceptor;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/http/XPageIdInterceptor;", "xPageIdInterceptor", "provideXPageIdInterceptor", "(Lcom/expedia/bookings/http/XPageIdInterceptor;)Lokhttp3/Interceptor;", "provideDataDogInterceptor", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/http/ClientInfoInterceptor;", "provideClientInfoInterceptor", "(Lcom/expedia/bookings/http/ClientInfoInterceptor;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/interceptors/UISPrimeMergeTraceIdInterceptor;", "provideUISPrimeMergeInterceptor", "(Lcom/expedia/bookings/interceptors/UISPrimeMergeTraceIdInterceptor;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/interceptors/customheader/CustomHeaderInterceptor;", "provideCustomHeaderInterceptor", "(Lcom/expedia/bookings/interceptors/customheader/CustomHeaderInterceptor;)Lokhttp3/Interceptor;", "Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;", "provideUISPrimeMergeTraceIdInterceptor", "(Lcom/expedia/bookings/interceptors/UISPrimeMergeTraceIdInterceptor;)Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;", "Lcom/expedia/bookings/interceptors/FirebasePerformanceInterceptor;", "provideFirebasePerfInterceptor", "(Lcom/expedia/bookings/interceptors/FirebasePerformanceInterceptor;)Lbb/a;", "Lcom/expedia/bookings/interceptors/Apollo4OperationHeaderInterceptor;", "provideApollo4OperationHeaderInterceptor", "(Lcom/expedia/bookings/interceptors/Apollo4OperationHeaderInterceptor;)Lbb/a;", "Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingInterceptor;", "provideNetworkCallLoggingInterceptor", "(Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingInterceptor;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/merchandising/MerchandisingCampaignRequestHeadersInterceptor;", "provideMerchIntereptor", "(Lcom/expedia/bookings/merchandising/MerchandisingCampaignRequestHeadersInterceptor;)Lokhttp3/Interceptor;", "Lcom/expedia/packages/psr/common/interceptors/PackagesUISPrimeMergeTraceIdInterceptor;", "providePackagesUISPrimeMergeInterceptor", "(Lcom/expedia/packages/psr/common/interceptors/PackagesUISPrimeMergeTraceIdInterceptor;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/interceptors/PerformanceTrackerApolloInterceptor;", "providePerformanceTrackerApolloInterceptor", "(Lcom/expedia/bookings/interceptors/PerformanceTrackerApolloInterceptor;)Lbb/a;", "Lcom/expedia/packages/udp/PackageXPageIDInterceptor;", "providePackageXPageIDInterceptor", "(Lcom/expedia/packages/udp/PackageXPageIDInterceptor;)Lbb/a;", "Lcom/expedia/packages/psr/common/interceptors/PackagesNetworkLoggingInterceptor;", "providePackagesNetworkCallLoggerInterceptor", "(Lcom/expedia/packages/psr/common/interceptors/PackagesNetworkLoggingInterceptor;)Lbb/a;", "Lcom/expedia/bookings/universallogin/EGSessionTokenDecodeInterceptor;", "provideEGSessionTokenDecoderInterceptor", "(Lcom/expedia/bookings/universallogin/EGSessionTokenDecodeInterceptor;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/utils/exceptions/OkHttpExceptionHandlerInterceptor;", "provideOkHttpExceptionHandlerInterceptor", "(Lcom/expedia/bookings/utils/exceptions/OkHttpExceptionHandlerInterceptor;)Lokhttp3/Interceptor;", "Lcom/expedia/bookings/utils/exceptions/ApolloExceptionHandlerInterceptor;", "provideApolloExceptionHandlerInterceptor", "(Lcom/expedia/bookings/utils/exceptions/ApolloExceptionHandlerInterceptor;)Lbb/a;", "Lcom/expedia/bookings/interceptors/CacheControlStaleIfErrorInterceptor;", "provideCacheControlStaleIfErrorInterceptor", "(Lcom/expedia/bookings/interceptors/CacheControlStaleIfErrorInterceptor;)Lokhttp3/Interceptor;", "Lcom/expedia/interceptors/ShoppingLobInterceptor;", "provideShoppingLobInterceptor", "(Lcom/expedia/interceptors/ShoppingLobInterceptor;)Lbb/a;", "Lok0/a;", "provideCheckoutInterceptor", "(Lok0/a;)Lbb/a;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class InterceptorModule {
    public static final int $stable = 0;

    @NotNull
    public static final InterceptorModule INSTANCE = new InterceptorModule();

    private InterceptorModule() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Response provideNoOpInterceptor$lambda$0(Interceptor.Chain it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.proceed(it.request());
    }

    @BexInterceptor(BexInterceptors.APOLLO4_OPERATIONS)
    @NotNull
    public final InterfaceC6282a provideApollo4OperationHeaderInterceptor(@NotNull Apollo4OperationHeaderInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.APOLLO_EXCEPTION_HANDLER)
    @NotNull
    public final InterfaceC6282a provideApolloExceptionHandlerInterceptor(@NotNull ApolloExceptionHandlerInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.AUTO_SIGN_OUT)
    @NotNull
    public final Interceptor provideAutoSignOutInterceptor(@NotNull AutoSignOutInterceptor autoSignOutInterceptor) {
        Intrinsics.checkNotNullParameter(autoSignOutInterceptor, "autoSignOutInterceptor");
        return autoSignOutInterceptor;
    }

    @BexInterceptor(BexInterceptors.CACHE_CONTROL_STALE_IF_ERROR)
    @NotNull
    public final Interceptor provideCacheControlStaleIfErrorInterceptor(@NotNull CacheControlStaleIfErrorInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.CACHE_HEADER)
    @NotNull
    public final Interceptor provideCacheHeaderInterceptor(@NotNull CacheHeaderInterceptor cacheHeaderInterceptor) {
        Intrinsics.checkNotNullParameter(cacheHeaderInterceptor, "cacheHeaderInterceptor");
        return cacheHeaderInterceptor;
    }

    @BexInterceptor(BexInterceptors.MODERN_CHECKOUT_HEADER)
    @NotNull
    public final InterfaceC6282a provideCheckoutInterceptor(@NotNull C57832a impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.CLIENT_INFO)
    @NotNull
    public final Interceptor provideClientInfoInterceptor(@NotNull ClientInfoInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final SessionCookieController provideCookieMonitorController$project_travelocityRelease() {
        return SessionCookieControllerImpl.INSTANCE;
    }

    @BexInterceptor(BexInterceptors.COOKIE_MONITOR)
    @NotNull
    public final Interceptor provideCookieMonitorInterceptor(@NotNull AbstractC78335e<AppEvent> loggerSubject, @NotNull DateTimeSource dateTimeSource, @NotNull CookieParser cookieParser, @NotNull SessionCookieController sessionCookieController) {
        Intrinsics.checkNotNullParameter(loggerSubject, "loggerSubject");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(cookieParser, "cookieParser");
        Intrinsics.checkNotNullParameter(sessionCookieController, "sessionCookieController");
        return new CookieMonitorInterceptor(loggerSubject, dateTimeSource, cookieParser, sessionCookieController);
    }

    @BexInterceptor(BexInterceptors.SHADOW_SPINNER)
    @NotNull
    public final Interceptor provideCustomHeaderInterceptor(@NotNull CustomHeaderInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.DATADOG)
    @NotNull
    public final Interceptor provideDataDogInterceptor(@NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        return new C68666b.a((List<String>) C41062e.m123518e(endpointProvider.getDomainUrl())).m214662i(new InterfaceC87229h() { // from class: com.expedia.bookings.dagger.InterceptorModule.provideDataDogInterceptor.1
            @Override // zg0.InterfaceC87229h
            public Map<String, Object> onProvideAttributes(Request request, Response response, Throwable throwable) {
                Intrinsics.checkNotNullParameter(request, "request");
                String operationNameOrThrow = Apollo4MigrationInterceptorHelperKt.getOperationNameOrThrow(request);
                return operationNameOrThrow.length() == 0 ? C41077t.m123590j() : C41076s.m123584f(TuplesKt.m122991a("apollo_operation_name", operationNameOrThrow));
            }
        }).m214661h();
    }

    @BexInterceptor(BexInterceptors.DUA_ID)
    @NotNull
    public final Interceptor provideDuaId(@NotNull DeviceUserAgentIdInterceptor duaidProvider) {
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        return duaidProvider;
    }

    @BexInterceptor(BexInterceptors.EG_SESSIONTOKEN_DECODER)
    @NotNull
    public final Interceptor provideEGSessionTokenDecoderInterceptor(@NotNull EGSessionTokenDecodeInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.ESS)
    @NotNull
    public final Interceptor provideESSInterceptor(@NotNull final Context context, @NotNull final DeviceUserAgentIdProvider duaIdProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(duaIdProvider, "duaIdProvider");
        return new Interceptor() { // from class: com.expedia.bookings.dagger.InterceptorModule.provideESSInterceptor.1
            @Override // okhttp3.Interceptor
            public Response intercept(Interceptor.Chain chain) throws IOException {
                Intrinsics.checkNotNullParameter(chain, "chain");
                HttpUrl.Builder builderNewBuilder = chain.request().url().newBuilder();
                Request.Builder builderNewBuilder2 = chain.request().newBuilder();
                builderNewBuilder.setEncodedQueryParameter("device", ServicesUtil.getDeviceType(context).getEssDeviceString());
                builderNewBuilder.setEncodedQueryParameter(C20314k.a.f69542n, PointOfSale.getSuggestLocaleIdentifier());
                builderNewBuilder.setEncodedQueryParameter("siteid", ServicesUtil.generateSiteId(context));
                builderNewBuilder.setEncodedQueryParameter("client", ServicesUtil.generateClient());
                builderNewBuilder.setEncodedQueryParameter("guid", duaIdProvider.getGuid());
                builderNewBuilder2.url(builderNewBuilder.build());
                return chain.proceed(builderNewBuilder2.build());
            }
        };
    }

    @BexInterceptor(BexInterceptors.FIREBASE_PERF)
    @NotNull
    public final InterfaceC6282a provideFirebasePerfInterceptor(@NotNull FirebasePerformanceInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.GAIA)
    @NotNull
    public final Interceptor provideGaiaRequestInterceptor(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Interceptor() { // from class: com.expedia.bookings.dagger.InterceptorModule.provideGaiaRequestInterceptor.1
            @Override // okhttp3.Interceptor
            public Response intercept(Interceptor.Chain chain) throws IOException {
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request.Builder builderNewBuilder = chain.request().newBuilder();
                String gaiaApiKey = ServicesUtil.getGaiaApiKey(context);
                Intrinsics.checkNotNullExpressionValue(gaiaApiKey, "getGaiaApiKey(...)");
                builderNewBuilder.addHeader(Element.JSON_PROPERTY_KEY, gaiaApiKey);
                return chain.proceed(builderNewBuilder.build());
            }
        };
    }

    @BexInterceptor(BexInterceptors.GQL_INFO)
    @NotNull
    public final Interceptor provideGraphQlInfoInterceptor(@NotNull GraphQLInformationInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.HMAC)
    @NotNull
    public final Interceptor provideHmacInterceptor(@NotNull Context context, @NotNull CurrentDomainSource currentDomainSource, @NotNull InterfaceC53109a<SystemEventLogger> eventLogger) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentDomainSource, "currentDomainSource");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        DateTimeSourceImpl dateTimeSourceImpl = new DateTimeSourceImpl();
        SelectingDateTimeSource selectingDateTimeSource = new SelectingDateTimeSource(new NTPDateTimeSource(new NTPUDPClientFactory(), dateTimeSourceImpl, eventLogger), new ServerDateTimeSource(new ServerDateClient(currentDomainSource.currentDomain()), dateTimeSourceImpl, eventLogger), eventLogger);
        String string = context.getResources().getString(C9869R.string.exp_u);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getResources().getString(C9869R.string.exp_k);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new HMACInterceptor(string, string2, selectingDateTimeSource, new SaltSourceImpl(), currentDomainSource, eventLogger);
    }

    @BexInterceptor(BexInterceptors.MERCH)
    @NotNull
    public final Interceptor provideMerchIntereptor(@NotNull MerchandisingCampaignRequestHeadersInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.NETWORK_CALL_LOGGING)
    @NotNull
    public final Interceptor provideNetworkCallLoggingInterceptor(@NotNull NetworkCallLoggingInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.NO_OP)
    @NotNull
    public final Interceptor provideNoOpInterceptor() {
        return new Interceptor() { // from class: com.expedia.bookings.dagger.e
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return InterceptorModule.provideNoOpInterceptor$lambda$0(chain);
            }
        };
    }

    @BexInterceptor(BexInterceptors.OFFLINE_REQUEST_HEADER)
    @NotNull
    public final OfflineRequestHeaderInterceptor provideOfflineRequestHeaderInterceptor(@NotNull OfflineRequestHeaderInterceptor offlineRequestHeaderInterceptor) {
        Intrinsics.checkNotNullParameter(offlineRequestHeaderInterceptor, "offlineRequestHeaderInterceptor");
        return offlineRequestHeaderInterceptor;
    }

    @BexInterceptor(BexInterceptors.OFFLINE_REQUEST_HEADER_GRAPHQL)
    @NotNull
    public final InterfaceC6282a provideOfflineRequestHeaderInterceptorGraphQL(@NotNull OfflineRequestHeaderApolloInterceptor offlineRequestHeaderApolloInterceptor) {
        Intrinsics.checkNotNullParameter(offlineRequestHeaderApolloInterceptor, "offlineRequestHeaderApolloInterceptor");
        return offlineRequestHeaderApolloInterceptor;
    }

    @BexInterceptor(BexInterceptors.OKHTTP_EXCEPTION_HANDLER)
    @NotNull
    public final Interceptor provideOkHttpExceptionHandlerInterceptor(@NotNull OkHttpExceptionHandlerInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.PACKAGES_X_PAGE_ID)
    @NotNull
    public final InterfaceC6282a providePackageXPageIDInterceptor(@NotNull PackageXPageIDInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.PACKAGE_NETWORK_CALL_LOGGER)
    @NotNull
    public final InterfaceC6282a providePackagesNetworkCallLoggerInterceptor(@NotNull PackagesNetworkLoggingInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.PACKAGE_UIS_PRIME_MERGE)
    @NotNull
    public final Interceptor providePackagesUISPrimeMergeInterceptor(@NotNull PackagesUISPrimeMergeTraceIdInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.PERF_TRACKER)
    @NotNull
    public final InterfaceC6282a providePerformanceTrackerApolloInterceptor(@NotNull PerformanceTrackerApolloInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final Interceptor provideRequestInterceptor(@NotNull AdditionalInformationInterceptor additionalInformationInterceptor) {
        Intrinsics.checkNotNullParameter(additionalInformationInterceptor, "additionalInformationInterceptor");
        return additionalInformationInterceptor;
    }

    @BexInterceptor(BexInterceptors.SATELLITE)
    @NotNull
    public final Interceptor provideSatelliteRequestInterceptor(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Interceptor() { // from class: com.expedia.bookings.dagger.InterceptorModule.provideSatelliteRequestInterceptor.1
            @Override // okhttp3.Interceptor
            public Response intercept(Interceptor.Chain chain) throws IOException {
                Intrinsics.checkNotNullParameter(chain, "chain");
                HttpUrl.Builder builderNewBuilder = chain.request().url().newBuilder();
                Request.Builder builderNewBuilder2 = chain.request().newBuilder();
                builderNewBuilder.setEncodedQueryParameter("siteid", ServicesUtil.generateSiteId(context));
                builderNewBuilder2.url(builderNewBuilder.build());
                return chain.proceed(builderNewBuilder2.build());
            }
        };
    }

    @BexInterceptor(BexInterceptors.SHOPPING_LOB_HEADER)
    @NotNull
    public final InterfaceC6282a provideShoppingLobInterceptor(@NotNull ShoppingLobInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final Interceptor provideTemplateDeviceInformationInterceptor(@NotNull AdditionalInformationInterceptor additionalInformationInterceptor) {
        Intrinsics.checkNotNullParameter(additionalInformationInterceptor, "additionalInformationInterceptor");
        return additionalInformationInterceptor;
    }

    @BexInterceptor(BexInterceptors.TRAVEL_GRAPH)
    @NotNull
    public final Interceptor provideTravelGraphInterceptor(@NotNull Context context, @NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        return new TravelGraphRequestInterceptor(context, endpointProvider);
    }

    @BexInterceptor(BexInterceptors.UIS_PRIME_MERGE)
    @NotNull
    public final Interceptor provideUISPrimeMergeInterceptor(@NotNull UISPrimeMergeTraceIdInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final UISPrimeMergeInterceptor provideUISPrimeMergeTraceIdInterceptor(@NotNull UISPrimeMergeTraceIdInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.UIS_PRIME)
    @NotNull
    public final Interceptor provideUisPrimeRequestInterceptor(@NotNull UISPrimeInterceptor uisPrimeInterceptor) {
        Intrinsics.checkNotNullParameter(uisPrimeInterceptor, "uisPrimeInterceptor");
        return uisPrimeInterceptor;
    }

    @BexInterceptor(BexInterceptors.USER_AGENT_ID)
    @NotNull
    public final Interceptor provideUserAgentInterceptor$project_travelocityRelease(@NotNull UserAgentInterceptor impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @BexInterceptor(BexInterceptors.X_PAGE_ID)
    @NotNull
    public final Interceptor provideXPageIdInterceptor(@NotNull XPageIdInterceptor xPageIdInterceptor) {
        Intrinsics.checkNotNullParameter(xPageIdInterceptor, "xPageIdInterceptor");
        return xPageIdInterceptor;
    }
}
