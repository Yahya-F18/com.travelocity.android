package com.expedia.bookings.interceptors;

import com.expedia.bookings.androidcommon.ads.AdvertisingIdSource;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import io.ably.lib.http.HttpConstants;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalInformationInterceptor.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/AdditionalInformationInterceptor;", "Lcom/expedia/bookings/interceptors/BaseInformationInterceptor;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "apiInterceptorHeaderValueGenerator", "Lcom/expedia/bookings/platformfeatures/user/ApiInterceptorHeaderValueGenerator;", "serverXDebugTraceController", "Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "advertisingIdSource", "Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdSource;", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/platformfeatures/user/ApiInterceptorHeaderValueGenerator;Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdSource;)V", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "addUserAgentHeader", "", "requestBuilder", "Lokhttp3/Request$Builder;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public class AdditionalInformationInterceptor extends BaseInformationInterceptor {
    public static final int $stable = 8;

    @NotNull
    private final ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdditionalInformationInterceptor(@NotNull EndpointProviderInterface endpointProvider, @NotNull ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator, @NotNull ServerXDebugTraceController serverXDebugTraceController, @NotNull AppTestingStateSource appTestingStateSource, @NotNull AdvertisingIdSource advertisingIdSource) {
        super(apiInterceptorHeaderValueGenerator, serverXDebugTraceController, appTestingStateSource, advertisingIdSource);
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(apiInterceptorHeaderValueGenerator, "apiInterceptorHeaderValueGenerator");
        Intrinsics.checkNotNullParameter(serverXDebugTraceController, "serverXDebugTraceController");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(advertisingIdSource, "advertisingIdSource");
        this.endpointProvider = endpointProvider;
        this.apiInterceptorHeaderValueGenerator = apiInterceptorHeaderValueGenerator;
    }

    public void addUserAgentHeader(@NotNull Request.Builder requestBuilder) {
        Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
        requestBuilder.header("User-Agent", this.apiInterceptorHeaderValueGenerator.generateUserAgentString());
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        HttpUrl.Builder builderNewBuilder = chain.request().url().newBuilder();
        Request.Builder builderNewBuilder2 = chain.request().newBuilder();
        addUserAgentHeader(builderNewBuilder2);
        builderNewBuilder.addEncodedQueryParameter("clientid", this.apiInterceptorHeaderValueGenerator.generateClientId());
        builderNewBuilder.addEncodedQueryParameter("sourceType", this.apiInterceptorHeaderValueGenerator.generateSourceType());
        String strGenerateLangId = this.apiInterceptorHeaderValueGenerator.generateLangId();
        if (!StringsKt.m130339n0(strGenerateLangId)) {
            builderNewBuilder.addEncodedQueryParameter(CarSearchUrlQueryParams.PARAM_LANGID, strGenerateLangId);
        }
        if (this.endpointProvider.requestRequiresSiteId()) {
            builderNewBuilder.addEncodedQueryParameter("siteid", this.apiInterceptorHeaderValueGenerator.generateSiteId());
        }
        builderNewBuilder2.addHeader(HttpConstants.Headers.ACCEPT, HttpConstants.ContentTypes.JSON);
        addExpediaSpecificHeaders(builderNewBuilder2);
        setupXDebugTrace(builderNewBuilder2);
        builderNewBuilder2.url(builderNewBuilder.build());
        Request requestBuild = builderNewBuilder2.build();
        Response responseProceed = chain.proceed(requestBuild);
        captureXDebugTrace(requestBuild, responseProceed);
        return responseProceed;
    }
}
