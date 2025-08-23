package com.expedia.bookings.interceptors;

import com.expedia.bookings.androidcommon.ads.AdvertisingIdSource;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.http.ClientInfoInterceptor;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ServicesUtil;
import io.ably.lib.http.HttpConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeInterceptor.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/UISPrimeInterceptor;", "Lokhttp3/Interceptor;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "apiInterceptorHeaderValueGenerator", "Lcom/expedia/bookings/platformfeatures/user/ApiInterceptorHeaderValueGenerator;", "advertisingIdSource", "Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdSource;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "serverXDebugTraceController", "Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/platformfeatures/user/ApiInterceptorHeaderValueGenerator;Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdSource;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;)V", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "addUserAgentHeader", "", "requestBuilder", "Lokhttp3/Request$Builder;", "setupXDebugTrace", "addClientInfoHeader", "addExpediaSpecificHeaders", "addHeaderToEnableEGSessionTokenForAnonymousUsers", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UISPrimeInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final AdvertisingIdSource advertisingIdSource;

    @NotNull
    private final ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator;

    @NotNull
    private final AppTestingStateSource appTestingStateSource;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final ServerXDebugTraceController serverXDebugTraceController;

    public UISPrimeInterceptor(@NotNull AppTestingStateSource appTestingStateSource, @NotNull ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator, @NotNull AdvertisingIdSource advertisingIdSource, @NotNull BuildConfigProvider buildConfigProvider, @NotNull ServerXDebugTraceController serverXDebugTraceController) {
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(apiInterceptorHeaderValueGenerator, "apiInterceptorHeaderValueGenerator");
        Intrinsics.checkNotNullParameter(advertisingIdSource, "advertisingIdSource");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(serverXDebugTraceController, "serverXDebugTraceController");
        this.appTestingStateSource = appTestingStateSource;
        this.apiInterceptorHeaderValueGenerator = apiInterceptorHeaderValueGenerator;
        this.advertisingIdSource = advertisingIdSource;
        this.buildConfigProvider = buildConfigProvider;
        this.serverXDebugTraceController = serverXDebugTraceController;
    }

    private final void addClientInfoHeader(Request.Builder requestBuilder) {
        requestBuilder.addHeader("Client-Info", "android.com.travelocity.android,2025.31.0,external");
    }

    private final void addExpediaSpecificHeaders(Request.Builder requestBuilder) {
        if (!this.appTestingStateSource.isAutomation()) {
            requestBuilder.addHeader("x-eb-client", this.apiInterceptorHeaderValueGenerator.generateXEbClientString());
        }
        String idfa = this.advertisingIdSource.getIDFA();
        if (idfa != null && !StringsKt.m130339n0(idfa)) {
            requestBuilder.addHeader("x-mobvisid", idfa);
        }
        String strGenerateXDevLocationString = this.apiInterceptorHeaderValueGenerator.generateXDevLocationString();
        if (strGenerateXDevLocationString != null && !StringsKt.m130339n0(strGenerateXDevLocationString)) {
            requestBuilder.addHeader("x-dev-loc", strGenerateXDevLocationString);
        }
        ClientInfoInterceptor.INSTANCE.addHeader(requestBuilder);
        addHeaderToEnableEGSessionTokenForAnonymousUsers(requestBuilder);
    }

    private final void addHeaderToEnableEGSessionTokenForAnonymousUsers(Request.Builder requestBuilder) {
        if (this.buildConfigProvider.getIsDebug()) {
            requestBuilder.addHeader("eg-pjwt-test", "bex");
        }
    }

    private final void setupXDebugTrace(Request.Builder requestBuilder) {
        String xDebugTokenAndRefreshIfNeeded;
        if (!this.serverXDebugTraceController.isXDebugTracingAvailable() || (xDebugTokenAndRefreshIfNeeded = this.serverXDebugTraceController.getXDebugTokenAndRefreshIfNeeded()) == null) {
            return;
        }
        requestBuilder.addHeader("x-debug-trace", xDebugTokenAndRefreshIfNeeded);
    }

    public final void addUserAgentHeader(@NotNull Request.Builder requestBuilder) {
        Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
        String strGenerateUserAgentStringWithHTTPAgent = ServicesUtil.generateUserAgentStringWithHTTPAgent();
        Intrinsics.checkNotNullExpressionValue(strGenerateUserAgentStringWithHTTPAgent, "generateUserAgentStringWithHTTPAgent(...)");
        requestBuilder.header("User-Agent", strGenerateUserAgentStringWithHTTPAgent);
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        builderNewBuilder.addHeader(HttpConstants.Headers.ACCEPT, HttpConstants.ContentTypes.JSON);
        addUserAgentHeader(builderNewBuilder);
        addExpediaSpecificHeaders(builderNewBuilder);
        addClientInfoHeader(builderNewBuilder);
        setupXDebugTrace(builderNewBuilder);
        return chain.proceed(builderNewBuilder.build());
    }
}
