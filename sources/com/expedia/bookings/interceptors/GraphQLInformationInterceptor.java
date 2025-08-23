package com.expedia.bookings.interceptors;

import com.expedia.bookings.androidcommon.ads.AdvertisingIdSource;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator;
import com.expedia.bookings.utils.Constants;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphQLInformationInterceptor.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/GraphQLInformationInterceptor;", "Lcom/expedia/bookings/interceptors/BaseInformationInterceptor;", "apiInterceptorHeaderValueGenerator", "Lcom/expedia/bookings/platformfeatures/user/ApiInterceptorHeaderValueGenerator;", "serverXDebugTraceController", "Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "advertisingIdSource", "Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdSource;", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/ApiInterceptorHeaderValueGenerator;Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdSource;)V", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GraphQLInformationInterceptor extends BaseInformationInterceptor {
    public static final int $stable = 8;

    @NotNull
    private final ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraphQLInformationInterceptor(@NotNull ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator, @NotNull ServerXDebugTraceController serverXDebugTraceController, @NotNull AppTestingStateSource appTestingStateSource, @NotNull AdvertisingIdSource advertisingIdSource) {
        super(apiInterceptorHeaderValueGenerator, serverXDebugTraceController, appTestingStateSource, advertisingIdSource);
        Intrinsics.checkNotNullParameter(apiInterceptorHeaderValueGenerator, "apiInterceptorHeaderValueGenerator");
        Intrinsics.checkNotNullParameter(serverXDebugTraceController, "serverXDebugTraceController");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(advertisingIdSource, "advertisingIdSource");
        this.apiInterceptorHeaderValueGenerator = apiInterceptorHeaderValueGenerator;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        builderNewBuilder.header("User-Agent", this.apiInterceptorHeaderValueGenerator.generateUserAgentString());
        addExpediaSpecificHeaders(builderNewBuilder);
        setupXDebugTrace(builderNewBuilder);
        Request requestBuild = builderNewBuilder.build();
        Response responseProceed = chain.proceed(requestBuild);
        captureXDebugTrace(requestBuild, responseProceed);
        return responseProceed;
    }
}
