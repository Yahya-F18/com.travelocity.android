package com.expedia.bookings.shaketoreport.service;

import io.ably.lib.http.HttpConstants;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import ws3.AbstractC80858z;

/* compiled from: DirectWordApi.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J9\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/shaketoreport/service/DirectWordApi;", "", "Lcom/expedia/bookings/shaketoreport/service/DirectWordRequestBody;", "body", "", "contentType", "referer", "Lws3/z;", "Lretrofit2/Response;", "", "sendFeedback", "(Lcom/expedia/bookings/shaketoreport/service/DirectWordRequestBody;Ljava/lang/String;Ljava/lang/String;)Lws3/z;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface DirectWordApi {

    /* compiled from: DirectWordApi.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC80858z sendFeedback$default(DirectWordApi directWordApi, DirectWordRequestBody directWordRequestBody, String str, String str2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendFeedback");
            }
            if ((i14 & 2) != 0) {
                str = HttpConstants.ContentTypes.JSON;
            }
            if ((i14 & 4) != 0) {
                str2 = "https://www.directword.io/survey/domain=dogfood/locale=en-US";
            }
            return directWordApi.sendFeedback(directWordRequestBody, str, str2);
        }
    }

    @POST("survey/post")
    @NotNull
    AbstractC80858z<Response<Unit>> sendFeedback(@Body @NotNull DirectWordRequestBody body, @Header(HttpConstants.Headers.CONTENT_TYPE) @NotNull String contentType, @Header("referer") @NotNull String referer);
}
