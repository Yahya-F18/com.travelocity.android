package com.expedia.analytics.tracking.uisPrime;

import kotlin.Metadata;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import ws3.AbstractC80849q;

/* compiled from: UISPrimeAPI.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J7\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\t\u0010\nJ1\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\u000f\u0010\n¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/UISPrimeAPI;", "", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimePayload;", "payload", "", "pageId", "viewId", "Lretrofit2/Call;", "Lokhttp3/ResponseBody;", "log", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimePayload;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", "Lws3/q;", "Lretrofit2/Response;", "logObservable", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimePayload;Ljava/lang/String;)Lws3/q;", "logOffline", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UISPrimeAPI {

    /* compiled from: UISPrimeAPI.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Call log$default(UISPrimeAPI uISPrimeAPI, UISPrimePayload uISPrimePayload, String str, String str2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
            }
            if ((i14 & 2) != 0) {
                str = null;
            }
            if ((i14 & 4) != 0) {
                str2 = null;
            }
            return uISPrimeAPI.log(uISPrimePayload, str, str2);
        }

        public static /* synthetic */ AbstractC80849q logObservable$default(UISPrimeAPI uISPrimeAPI, UISPrimePayload uISPrimePayload, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logObservable");
            }
            if ((i14 & 2) != 0) {
                str = null;
            }
            return uISPrimeAPI.logObservable(uISPrimePayload, str);
        }

        public static /* synthetic */ Call logOffline$default(UISPrimeAPI uISPrimeAPI, UISPrimePayload uISPrimePayload, String str, String str2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logOffline");
            }
            if ((i14 & 2) != 0) {
                str = null;
            }
            if ((i14 & 4) != 0) {
                str2 = null;
            }
            return uISPrimeAPI.logOffline(uISPrimePayload, str, str2);
        }
    }

    @POST(UisPrimeConstantsKt.UIS_PRIME_ENDPOINT)
    @NotNull
    Call<ResponseBody> log(@Body @NotNull UISPrimePayload payload, @Header("x-page-id") String pageId, @Header("ctx-view-id") String viewId);

    @POST(UisPrimeConstantsKt.UIS_PRIME_ENDPOINT)
    @NotNull
    AbstractC80849q<Response<Object>> logObservable(@Body @NotNull UISPrimePayload payload, @Header("ctx-view-id") String viewId);

    @Headers({"x-request-mode: offline"})
    @POST(UisPrimeConstantsKt.UIS_PRIME_ENDPOINT)
    @NotNull
    Call<ResponseBody> logOffline(@Body @NotNull UISPrimePayload payload, @Header("x-page-id") String pageId, @Header("ctx-view-id") String viewId);
}
