package com.expedia.bookings.interceptors;

import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.bookings.androidcommon.utils.DeeplinkTraceIdProvider;
import com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ServicesUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkInterceptor.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/DeepLinkInterceptor;", "Lokhttp3/Interceptor;", "apiInterceptorHeaderValueGenerator", "Lcom/expedia/bookings/platformfeatures/user/ApiInterceptorHeaderValueGenerator;", "deeplinkTraceIdProvider", "Lcom/expedia/bookings/androidcommon/utils/DeeplinkTraceIdProvider;", "platformEntryDataCollector", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/ApiInterceptorHeaderValueGenerator;Lcom/expedia/bookings/androidcommon/utils/DeeplinkTraceIdProvider;Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;)V", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DeepLinkInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator;

    @NotNull
    private final DeeplinkTraceIdProvider deeplinkTraceIdProvider;

    @NotNull
    private final PlatformEntryDataCollector platformEntryDataCollector;

    public DeepLinkInterceptor(@NotNull ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator, @NotNull DeeplinkTraceIdProvider deeplinkTraceIdProvider, @NotNull PlatformEntryDataCollector platformEntryDataCollector) {
        Intrinsics.checkNotNullParameter(apiInterceptorHeaderValueGenerator, "apiInterceptorHeaderValueGenerator");
        Intrinsics.checkNotNullParameter(deeplinkTraceIdProvider, "deeplinkTraceIdProvider");
        Intrinsics.checkNotNullParameter(platformEntryDataCollector, "platformEntryDataCollector");
        this.apiInterceptorHeaderValueGenerator = apiInterceptorHeaderValueGenerator;
        this.deeplinkTraceIdProvider = deeplinkTraceIdProvider;
        this.platformEntryDataCollector = platformEntryDataCollector;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws Exception {
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.platformEntryDataCollector.redirectStarted();
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        String strGenerateUserAgentStringWithHTTPAgent = ServicesUtil.generateUserAgentStringWithHTTPAgent();
        Intrinsics.checkNotNullExpressionValue(strGenerateUserAgentStringWithHTTPAgent, "generateUserAgentStringWithHTTPAgent(...)");
        builderNewBuilder.addHeader("User-Agent", strGenerateUserAgentStringWithHTTPAgent);
        builderNewBuilder.addHeader("x-eb-client", this.apiInterceptorHeaderValueGenerator.generateXEbClientString());
        builderNewBuilder.addHeader("client-info", this.apiInterceptorHeaderValueGenerator.generateClientInfo());
        try {
            Response responseProceed = chain.proceed(builderNewBuilder.build());
            this.platformEntryDataCollector.redirectFinished(responseProceed.request().url().getUrl());
            this.deeplinkTraceIdProvider.putFISTraceId(responseProceed);
            return responseProceed;
        } catch (Exception e14) {
            PlatformEntryDataCollector.redirectFinished$default(this.platformEntryDataCollector, null, 1, null);
            throw e14;
        }
    }
}
