package com.expedia.bookings.interceptors;

import com.expedia.bookings.androidcommon.ads.AdvertisingIdSource;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.http.ClientInfoInterceptor;
import com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator;
import com.expedia.cars.utils.Extensions;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseInformationInterceptor.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0004J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/BaseInformationInterceptor;", "Lokhttp3/Interceptor;", "apiInterceptorHeaderValueGenerator", "Lcom/expedia/bookings/platformfeatures/user/ApiInterceptorHeaderValueGenerator;", "serverXDebugTraceController", "Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "advertisingIdSource", "Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdSource;", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/ApiInterceptorHeaderValueGenerator;Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdSource;)V", "addExpediaSpecificHeaders", "", "requestBuilder", "Lokhttp3/Request$Builder;", "setupXDebugTrace", "captureXDebugTrace", ReqResponseLog.KEY_REQUEST, "Lokhttp3/Request;", ReqResponseLog.KEY_RESPONSE, "Lokhttp3/Response;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class BaseInformationInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final AdvertisingIdSource advertisingIdSource;

    @NotNull
    private final ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator;

    @NotNull
    private final AppTestingStateSource appTestingStateSource;

    @NotNull
    private final ServerXDebugTraceController serverXDebugTraceController;

    public BaseInformationInterceptor(@NotNull ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator, @NotNull ServerXDebugTraceController serverXDebugTraceController, @NotNull AppTestingStateSource appTestingStateSource, @NotNull AdvertisingIdSource advertisingIdSource) {
        Intrinsics.checkNotNullParameter(apiInterceptorHeaderValueGenerator, "apiInterceptorHeaderValueGenerator");
        Intrinsics.checkNotNullParameter(serverXDebugTraceController, "serverXDebugTraceController");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(advertisingIdSource, "advertisingIdSource");
        this.apiInterceptorHeaderValueGenerator = apiInterceptorHeaderValueGenerator;
        this.serverXDebugTraceController = serverXDebugTraceController;
        this.appTestingStateSource = appTestingStateSource;
        this.advertisingIdSource = advertisingIdSource;
    }

    public final void addExpediaSpecificHeaders(@NotNull Request.Builder requestBuilder) {
        Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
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
    }

    public final void captureXDebugTrace(@NotNull Request request, @NotNull Response response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.serverXDebugTraceController.isXDebugTracingAvailable()) {
            String url = request.url().getUrl();
            String strHeader$default = null;
            if (Response.header$default(response, Extensions.KEY_TRACE_ID, null, 2, null) != null) {
                strHeader$default = Response.header$default(response, Extensions.KEY_TRACE_ID, null, 2, null);
            } else if (Response.header$default(response, "activity-id", null, 2, null) != null) {
                strHeader$default = Response.header$default(response, "activity-id", null, 2, null);
            }
            if (strHeader$default != null) {
                this.serverXDebugTraceController.getXDebugTraceData().add(new Pair<>(url, strHeader$default));
            }
        }
    }

    public final void setupXDebugTrace(@NotNull Request.Builder requestBuilder) {
        String xDebugTokenAndRefreshIfNeeded;
        Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
        if (!this.serverXDebugTraceController.isXDebugTracingAvailable() || (xDebugTokenAndRefreshIfNeeded = this.serverXDebugTraceController.getXDebugTokenAndRefreshIfNeeded()) == null) {
            return;
        }
        requestBuilder.addHeader("x-debug-trace", xDebugTokenAndRefreshIfNeeded);
    }
}
