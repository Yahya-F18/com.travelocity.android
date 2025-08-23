package com.expedia.analytics.legacy;

import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.Url;
import ws3.AbstractC80858z;

/* compiled from: AdTrackingApi.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/analytics/legacy/AdTrackingApi;", "", "", "link", "tripId", "Lws3/z;", "Lretrofit2/Response;", "", "trackTravelAd", "(Ljava/lang/String;Ljava/lang/String;)Lws3/z;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AdTrackingApi {
    @GET
    @NotNull
    AbstractC80858z<Response<Unit>> trackTravelAd(@Url @NotNull String link, @Query("tripId") String tripId);
}
