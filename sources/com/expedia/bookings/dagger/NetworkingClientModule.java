package com.expedia.bookings.dagger;

import android.content.Context;
import bb.InterfaceC6282a;
import com.expedia.bookings.androidcommon.cookiemanagement.EGReadWriteCookieJar;
import com.expedia.bookings.http.CaptchaRedirectInterceptor;
import com.expedia.bookings.metrics.CombinedEventListenerFactory;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.universallogin.UniversalLoginCookieInterceptor;
import com.expedia.bookings.utils.OKHttpClientFactory;
import com.quantummetric.instrument.QuantumMetric;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import okhttp3.Cache;
import okhttp3.Interceptor;
import org.jetbrains.annotations.NotNull;
import p206eb.C24402d;

/* compiled from: NetworkingClientModule.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u00ad\u0001\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0013\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010\u0015\u001a\u00020\f2\b\b\u0001\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u0019\u001a\u00020\f2\b\b\u0001\u0010\u001a\u001a\u00020\f2\b\b\u0001\u0010\u001b\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u00ad\u0001\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\f2\b\b\u0001\u0010 \u001a\u00020\f2\b\b\u0001\u0010!\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010\u0015\u001a\u00020\f2\b\b\u0001\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u0019\u001a\u00020\f2\b\b\u0001\u0010\u001a\u001a\u00020\fH\u0007¢\u0006\u0004\b\"\u0010#J£\u0001\u0010$\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010 \u001a\u00020\f2\b\b\u0001\u0010!\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010\u0015\u001a\u00020\f2\b\b\u0001\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u0019\u001a\u00020\f2\b\b\u0001\u0010\u001a\u001a\u00020\fH\u0007¢\u0006\u0004\b$\u0010%JÍ\u0001\u00106\u001a\u0002052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010(\u001a\u00020'2\b\b\u0001\u0010)\u001a\u00020\f2\b\b\u0001\u0010*\u001a\u00020'2\b\b\u0001\u0010+\u001a\u00020\f2\b\b\u0001\u0010,\u001a\u00020\f2\b\b\u0001\u0010-\u001a\u00020'2\b\b\u0001\u0010\u0013\u001a\u00020\f2\b\b\u0001\u0010.\u001a\u00020'2\b\b\u0001\u0010/\u001a\u00020'2\b\b\u0001\u0010\u0015\u001a\u00020\f2\b\b\u0001\u0010\u0016\u001a\u00020\f2\b\b\u0001\u00100\u001a\u00020'2\u0006\u00102\u001a\u0002012\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u0019\u001a\u00020\f2\b\b\u0001\u00103\u001a\u00020'2\b\b\u0001\u00104\u001a\u00020'H\u0007¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\fH\u0007¢\u0006\u0004\b8\u00109¨\u0006:"}, m122960d2 = {"Lcom/expedia/bookings/dagger/NetworkingClientModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGReadWriteCookieJar;", "cookieJar", "Lokhttp3/Cache;", "cache", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lokhttp3/Interceptor;", "hmacInterceptor", "duaidInterceptor", "cookieMonitorInterceptor", "autoSignOutInterceptor", "Lcom/expedia/bookings/http/CaptchaRedirectInterceptor;", "captchaRedirectInterceptor", "networkCallLoggingInterceptor", "egSessionTokenInterceptor", "quantumInterceptor", "datadogInterceptor", "Lcom/expedia/bookings/metrics/CombinedEventListenerFactory;", "combinedEventListenerFactory", "okHttpExceptionHandlerInterceptor", "staleIfErrorInterceptor", "customHeadersInterceptor", "Lcom/expedia/bookings/utils/OKHttpClientFactory;", "provideOkHttpClientFactory", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGReadWriteCookieJar;Lokhttp3/Cache;Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lcom/expedia/bookings/http/CaptchaRedirectInterceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lcom/expedia/bookings/metrics/CombinedEventListenerFactory;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;)Lcom/expedia/bookings/utils/OKHttpClientFactory;", "xPageIdInterceptor", "clientInfoInterceptor", "userAgentInterceptor", "provideULOkHttpClientFactory", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGReadWriteCookieJar;Lokhttp3/Cache;Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lcom/expedia/bookings/http/CaptchaRedirectInterceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lcom/expedia/bookings/metrics/CombinedEventListenerFactory;Lokhttp3/Interceptor;Lokhttp3/Interceptor;)Lcom/expedia/bookings/utils/OKHttpClientFactory;", "provideAerofoilOkHttpClientFactory", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGReadWriteCookieJar;Lokhttp3/Cache;Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lcom/expedia/bookings/http/CaptchaRedirectInterceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lcom/expedia/bookings/metrics/CombinedEventListenerFactory;Lokhttp3/Interceptor;Lokhttp3/Interceptor;)Lcom/expedia/bookings/utils/OKHttpClientFactory;", "httpClientFactory", "Lbb/a;", "apollo4HeaderInterceptor", "interceptor", "performanceInterceptor", "uisPrimeMergeTraceIdInterceptor", "packagesMergeTraceIdInterceptorProvider", "performanceTrackerApolloInterceptor", "packageXPageIDInterceptor", "packagesNetworkCallLoggerInterceptor", "offlineRequestHeaderInterceptorGraphQL", "Lcom/expedia/bookings/universallogin/UniversalLoginCookieInterceptor;", "ulCookiesInterceptor", "apolloExceptionHandlerInterceptor", "checkoutHeaderInterceptor", "Lla/c;", "provideApolloClient", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/utils/OKHttpClientFactory;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGReadWriteCookieJar;Lbb/a;Lokhttp3/Interceptor;Lbb/a;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lbb/a;Lokhttp3/Interceptor;Lbb/a;Lbb/a;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lbb/a;Lcom/expedia/bookings/universallogin/UniversalLoginCookieInterceptor;Lcom/expedia/bookings/metrics/CombinedEventListenerFactory;Lokhttp3/Interceptor;Lbb/a;Lbb/a;)Lla/c;", "provideQuantumInterceptor", "()Lokhttp3/Interceptor;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NetworkingClientModule {
    public static final int $stable = 0;

    @NotNull
    public static final NetworkingClientModule INSTANCE = new NetworkingClientModule();

    private NetworkingClientModule() {
    }

    @NotNull
    public final OKHttpClientFactory provideAerofoilOkHttpClientFactory(@NotNull Context context, @NotNull EGReadWriteCookieJar cookieJar, @NotNull Cache cache, @NotNull EndpointProviderInterface endpointProvider, @BexInterceptor(BexInterceptors.DUA_ID) @NotNull Interceptor duaidInterceptor, @BexInterceptor(BexInterceptors.COOKIE_MONITOR) @NotNull Interceptor cookieMonitorInterceptor, @BexInterceptor(BexInterceptors.AUTO_SIGN_OUT) @NotNull Interceptor autoSignOutInterceptor, @NotNull CaptchaRedirectInterceptor captchaRedirectInterceptor, @BexInterceptor(BexInterceptors.CLIENT_INFO) @NotNull Interceptor clientInfoInterceptor, @BexInterceptor(BexInterceptors.USER_AGENT_ID) @NotNull Interceptor userAgentInterceptor, @BexInterceptor(BexInterceptors.EG_SESSIONTOKEN_DECODER) @NotNull Interceptor egSessionTokenInterceptor, @BexInterceptor(BexInterceptors.QUANTUM) @NotNull Interceptor quantumInterceptor, @BexInterceptor(BexInterceptors.DATADOG) @NotNull Interceptor datadogInterceptor, @NotNull CombinedEventListenerFactory combinedEventListenerFactory, @BexInterceptor(BexInterceptors.OKHTTP_EXCEPTION_HANDLER) @NotNull Interceptor okHttpExceptionHandlerInterceptor, @BexInterceptor(BexInterceptors.CACHE_CONTROL_STALE_IF_ERROR) @NotNull Interceptor staleIfErrorInterceptor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(duaidInterceptor, "duaidInterceptor");
        Intrinsics.checkNotNullParameter(cookieMonitorInterceptor, "cookieMonitorInterceptor");
        Intrinsics.checkNotNullParameter(autoSignOutInterceptor, "autoSignOutInterceptor");
        Intrinsics.checkNotNullParameter(captchaRedirectInterceptor, "captchaRedirectInterceptor");
        Intrinsics.checkNotNullParameter(clientInfoInterceptor, "clientInfoInterceptor");
        Intrinsics.checkNotNullParameter(userAgentInterceptor, "userAgentInterceptor");
        Intrinsics.checkNotNullParameter(egSessionTokenInterceptor, "egSessionTokenInterceptor");
        Intrinsics.checkNotNullParameter(quantumInterceptor, "quantumInterceptor");
        Intrinsics.checkNotNullParameter(datadogInterceptor, "datadogInterceptor");
        Intrinsics.checkNotNullParameter(combinedEventListenerFactory, "combinedEventListenerFactory");
        Intrinsics.checkNotNullParameter(okHttpExceptionHandlerInterceptor, "okHttpExceptionHandlerInterceptor");
        Intrinsics.checkNotNullParameter(staleIfErrorInterceptor, "staleIfErrorInterceptor");
        return new OKHttpClientFactory.Builder().context(context).cookieJar(cookieJar).cache(cache).captchaRedirectInterceptor(captchaRedirectInterceptor).endpointProvider(endpointProvider).addInterceptor(datadogInterceptor).addInterceptor(okHttpExceptionHandlerInterceptor).addInterceptor(staleIfErrorInterceptor).addInterceptor(duaidInterceptor).addInterceptor(autoSignOutInterceptor).addNetworkInterceptor(cookieMonitorInterceptor).addInterceptor(clientInfoInterceptor).addInterceptor(userAgentInterceptor).addNetworkInterceptor(egSessionTokenInterceptor).addInterceptor(quantumInterceptor).setEventListenerFactory(combinedEventListenerFactory).build();
    }

    @NotNull
    public final C43325c provideApolloClient(@NotNull EndpointProviderInterface endpointProvider, @NotNull OKHttpClientFactory httpClientFactory, @NotNull EGReadWriteCookieJar cookieJar, @BexInterceptor(BexInterceptors.APOLLO4_OPERATIONS) @NotNull InterfaceC6282a apollo4HeaderInterceptor, @BexInterceptor(BexInterceptors.GQL_INFO) @NotNull Interceptor interceptor, @BexInterceptor(BexInterceptors.FIREBASE_PERF) @NotNull InterfaceC6282a performanceInterceptor, @BexInterceptor(BexInterceptors.UIS_PRIME_MERGE) @NotNull Interceptor uisPrimeMergeTraceIdInterceptor, @BexInterceptor(BexInterceptors.PACKAGE_UIS_PRIME_MERGE) @NotNull Interceptor packagesMergeTraceIdInterceptorProvider, @BexInterceptor(BexInterceptors.PERF_TRACKER) @NotNull InterfaceC6282a performanceTrackerApolloInterceptor, @BexInterceptor(BexInterceptors.NETWORK_CALL_LOGGING) @NotNull Interceptor networkCallLoggingInterceptor, @BexInterceptor(BexInterceptors.PACKAGES_X_PAGE_ID) @NotNull InterfaceC6282a packageXPageIDInterceptor, @BexInterceptor(BexInterceptors.PACKAGE_NETWORK_CALL_LOGGER) @NotNull InterfaceC6282a packagesNetworkCallLoggerInterceptor, @BexInterceptor(BexInterceptors.QUANTUM) @NotNull Interceptor quantumInterceptor, @BexInterceptor(BexInterceptors.DATADOG) @NotNull Interceptor datadogInterceptor, @BexInterceptor(BexInterceptors.OFFLINE_REQUEST_HEADER_GRAPHQL) @NotNull InterfaceC6282a offlineRequestHeaderInterceptorGraphQL, @NotNull UniversalLoginCookieInterceptor ulCookiesInterceptor, @NotNull CombinedEventListenerFactory combinedEventListenerFactory, @BexInterceptor(BexInterceptors.OKHTTP_EXCEPTION_HANDLER) @NotNull Interceptor okHttpExceptionHandlerInterceptor, @BexInterceptor(BexInterceptors.APOLLO_EXCEPTION_HANDLER) @NotNull InterfaceC6282a apolloExceptionHandlerInterceptor, @BexInterceptor(BexInterceptors.MODERN_CHECKOUT_HEADER) @NotNull InterfaceC6282a checkoutHeaderInterceptor) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(httpClientFactory, "httpClientFactory");
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        Intrinsics.checkNotNullParameter(apollo4HeaderInterceptor, "apollo4HeaderInterceptor");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(performanceInterceptor, "performanceInterceptor");
        Intrinsics.checkNotNullParameter(uisPrimeMergeTraceIdInterceptor, "uisPrimeMergeTraceIdInterceptor");
        Intrinsics.checkNotNullParameter(packagesMergeTraceIdInterceptorProvider, "packagesMergeTraceIdInterceptorProvider");
        Intrinsics.checkNotNullParameter(performanceTrackerApolloInterceptor, "performanceTrackerApolloInterceptor");
        Intrinsics.checkNotNullParameter(networkCallLoggingInterceptor, "networkCallLoggingInterceptor");
        Intrinsics.checkNotNullParameter(packageXPageIDInterceptor, "packageXPageIDInterceptor");
        Intrinsics.checkNotNullParameter(packagesNetworkCallLoggerInterceptor, "packagesNetworkCallLoggerInterceptor");
        Intrinsics.checkNotNullParameter(quantumInterceptor, "quantumInterceptor");
        Intrinsics.checkNotNullParameter(datadogInterceptor, "datadogInterceptor");
        Intrinsics.checkNotNullParameter(offlineRequestHeaderInterceptorGraphQL, "offlineRequestHeaderInterceptorGraphQL");
        Intrinsics.checkNotNullParameter(ulCookiesInterceptor, "ulCookiesInterceptor");
        Intrinsics.checkNotNullParameter(combinedEventListenerFactory, "combinedEventListenerFactory");
        Intrinsics.checkNotNullParameter(okHttpExceptionHandlerInterceptor, "okHttpExceptionHandlerInterceptor");
        Intrinsics.checkNotNullParameter(apolloExceptionHandlerInterceptor, "apolloExceptionHandlerInterceptor");
        Intrinsics.checkNotNullParameter(checkoutHeaderInterceptor, "checkoutHeaderInterceptor");
        return C24402d.m72140d(new C43325c.a().m136696f0(endpointProvider.getGraphQLEndpointUrl()).m136693e(apollo4HeaderInterceptor).m136693e(performanceInterceptor).m136693e(performanceTrackerApolloInterceptor).m136693e(packageXPageIDInterceptor).m136693e(packagesNetworkCallLoggerInterceptor).m136693e(offlineRequestHeaderInterceptorGraphQL).m136693e(apolloExceptionHandlerInterceptor).m136693e(checkoutHeaderInterceptor), httpClientFactory.getOkHttpClient(cookieJar).newBuilder().addInterceptor(datadogInterceptor).addInterceptor(interceptor).addInterceptor(uisPrimeMergeTraceIdInterceptor).addInterceptor(packagesMergeTraceIdInterceptorProvider).addInterceptor(networkCallLoggingInterceptor).addInterceptor(ulCookiesInterceptor).addInterceptor(okHttpExceptionHandlerInterceptor).eventListenerFactory(combinedEventListenerFactory).build()).m136701j();
    }

    @NotNull
    public final OKHttpClientFactory provideOkHttpClientFactory(@NotNull Context context, @NotNull EGReadWriteCookieJar cookieJar, @NotNull Cache cache, @NotNull EndpointProviderInterface endpointProvider, @BexInterceptor(BexInterceptors.HMAC) @NotNull Interceptor hmacInterceptor, @BexInterceptor(BexInterceptors.DUA_ID) @NotNull Interceptor duaidInterceptor, @BexInterceptor(BexInterceptors.COOKIE_MONITOR) @NotNull Interceptor cookieMonitorInterceptor, @BexInterceptor(BexInterceptors.AUTO_SIGN_OUT) @NotNull Interceptor autoSignOutInterceptor, @NotNull CaptchaRedirectInterceptor captchaRedirectInterceptor, @BexInterceptor(BexInterceptors.NETWORK_CALL_LOGGING) @NotNull Interceptor networkCallLoggingInterceptor, @BexInterceptor(BexInterceptors.EG_SESSIONTOKEN_DECODER) @NotNull Interceptor egSessionTokenInterceptor, @BexInterceptor(BexInterceptors.QUANTUM) @NotNull Interceptor quantumInterceptor, @BexInterceptor(BexInterceptors.DATADOG) @NotNull Interceptor datadogInterceptor, @NotNull CombinedEventListenerFactory combinedEventListenerFactory, @BexInterceptor(BexInterceptors.OKHTTP_EXCEPTION_HANDLER) @NotNull Interceptor okHttpExceptionHandlerInterceptor, @BexInterceptor(BexInterceptors.CACHE_CONTROL_STALE_IF_ERROR) @NotNull Interceptor staleIfErrorInterceptor, @BexInterceptor(BexInterceptors.SHADOW_SPINNER) @NotNull Interceptor customHeadersInterceptor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(hmacInterceptor, "hmacInterceptor");
        Intrinsics.checkNotNullParameter(duaidInterceptor, "duaidInterceptor");
        Intrinsics.checkNotNullParameter(cookieMonitorInterceptor, "cookieMonitorInterceptor");
        Intrinsics.checkNotNullParameter(autoSignOutInterceptor, "autoSignOutInterceptor");
        Intrinsics.checkNotNullParameter(captchaRedirectInterceptor, "captchaRedirectInterceptor");
        Intrinsics.checkNotNullParameter(networkCallLoggingInterceptor, "networkCallLoggingInterceptor");
        Intrinsics.checkNotNullParameter(egSessionTokenInterceptor, "egSessionTokenInterceptor");
        Intrinsics.checkNotNullParameter(quantumInterceptor, "quantumInterceptor");
        Intrinsics.checkNotNullParameter(datadogInterceptor, "datadogInterceptor");
        Intrinsics.checkNotNullParameter(combinedEventListenerFactory, "combinedEventListenerFactory");
        Intrinsics.checkNotNullParameter(okHttpExceptionHandlerInterceptor, "okHttpExceptionHandlerInterceptor");
        Intrinsics.checkNotNullParameter(staleIfErrorInterceptor, "staleIfErrorInterceptor");
        Intrinsics.checkNotNullParameter(customHeadersInterceptor, "customHeadersInterceptor");
        return new OKHttpClientFactory.Builder().context(context).cookieJar(cookieJar).cache(cache).captchaRedirectInterceptor(captchaRedirectInterceptor).endpointProvider(endpointProvider).addInterceptor(datadogInterceptor).addInterceptor(okHttpExceptionHandlerInterceptor).addInterceptor(staleIfErrorInterceptor).addInterceptor(customHeadersInterceptor).addInterceptor(hmacInterceptor).addInterceptor(duaidInterceptor).addInterceptor(autoSignOutInterceptor).addNetworkInterceptor(cookieMonitorInterceptor).addInterceptor(networkCallLoggingInterceptor).addNetworkInterceptor(egSessionTokenInterceptor).setEventListenerFactory(combinedEventListenerFactory).build();
    }

    @BexInterceptor(BexInterceptors.QUANTUM)
    @NotNull
    public final Interceptor provideQuantumInterceptor() {
        Interceptor okHttp3Interceptor = QuantumMetric.getOkHttp3Interceptor();
        Intrinsics.checkNotNullExpressionValue(okHttp3Interceptor, "getOkHttp3Interceptor(...)");
        return okHttp3Interceptor;
    }

    @NotNull
    public final OKHttpClientFactory provideULOkHttpClientFactory(@NotNull Context context, @NotNull EGReadWriteCookieJar cookieJar, @NotNull Cache cache, @NotNull EndpointProviderInterface endpointProvider, @BexInterceptor(BexInterceptors.DUA_ID) @NotNull Interceptor duaidInterceptor, @BexInterceptor(BexInterceptors.COOKIE_MONITOR) @NotNull Interceptor cookieMonitorInterceptor, @BexInterceptor(BexInterceptors.AUTO_SIGN_OUT) @NotNull Interceptor autoSignOutInterceptor, @NotNull CaptchaRedirectInterceptor captchaRedirectInterceptor, @BexInterceptor(BexInterceptors.X_PAGE_ID) @NotNull Interceptor xPageIdInterceptor, @BexInterceptor(BexInterceptors.CLIENT_INFO) @NotNull Interceptor clientInfoInterceptor, @BexInterceptor(BexInterceptors.USER_AGENT_ID) @NotNull Interceptor userAgentInterceptor, @BexInterceptor(BexInterceptors.EG_SESSIONTOKEN_DECODER) @NotNull Interceptor egSessionTokenInterceptor, @BexInterceptor(BexInterceptors.QUANTUM) @NotNull Interceptor quantumInterceptor, @BexInterceptor(BexInterceptors.DATADOG) @NotNull Interceptor datadogInterceptor, @NotNull CombinedEventListenerFactory combinedEventListenerFactory, @BexInterceptor(BexInterceptors.OKHTTP_EXCEPTION_HANDLER) @NotNull Interceptor okHttpExceptionHandlerInterceptor, @BexInterceptor(BexInterceptors.CACHE_CONTROL_STALE_IF_ERROR) @NotNull Interceptor staleIfErrorInterceptor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(duaidInterceptor, "duaidInterceptor");
        Intrinsics.checkNotNullParameter(cookieMonitorInterceptor, "cookieMonitorInterceptor");
        Intrinsics.checkNotNullParameter(autoSignOutInterceptor, "autoSignOutInterceptor");
        Intrinsics.checkNotNullParameter(captchaRedirectInterceptor, "captchaRedirectInterceptor");
        Intrinsics.checkNotNullParameter(xPageIdInterceptor, "xPageIdInterceptor");
        Intrinsics.checkNotNullParameter(clientInfoInterceptor, "clientInfoInterceptor");
        Intrinsics.checkNotNullParameter(userAgentInterceptor, "userAgentInterceptor");
        Intrinsics.checkNotNullParameter(egSessionTokenInterceptor, "egSessionTokenInterceptor");
        Intrinsics.checkNotNullParameter(quantumInterceptor, "quantumInterceptor");
        Intrinsics.checkNotNullParameter(datadogInterceptor, "datadogInterceptor");
        Intrinsics.checkNotNullParameter(combinedEventListenerFactory, "combinedEventListenerFactory");
        Intrinsics.checkNotNullParameter(okHttpExceptionHandlerInterceptor, "okHttpExceptionHandlerInterceptor");
        Intrinsics.checkNotNullParameter(staleIfErrorInterceptor, "staleIfErrorInterceptor");
        return new OKHttpClientFactory.Builder().context(context).cookieJar(cookieJar).cache(cache).captchaRedirectInterceptor(captchaRedirectInterceptor).endpointProvider(endpointProvider).addInterceptor(datadogInterceptor).addInterceptor(okHttpExceptionHandlerInterceptor).addInterceptor(staleIfErrorInterceptor).addInterceptor(duaidInterceptor).addInterceptor(autoSignOutInterceptor).addNetworkInterceptor(cookieMonitorInterceptor).addInterceptor(xPageIdInterceptor).addInterceptor(clientInfoInterceptor).addInterceptor(userAgentInterceptor).addNetworkInterceptor(egSessionTokenInterceptor).addInterceptor(quantumInterceptor).setEventListenerFactory(combinedEventListenerFactory).build();
    }
}
