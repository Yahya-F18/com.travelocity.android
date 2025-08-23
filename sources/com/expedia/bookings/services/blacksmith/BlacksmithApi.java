package com.expedia.bookings.services.blacksmith;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;
import ws3.AbstractC80849q;

/* compiled from: BlacksmithApi.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J3\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/services/blacksmith/BlacksmithApi;", "", "", "urlPath", "siteId", C20314k.a.f69542n, "Lws3/q;", "Lcom/expedia/bookings/services/blacksmith/BlacksmithResponse;", "resolveUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface BlacksmithApi {
    @POST("/resolveUrl")
    @NotNull
    AbstractC80849q<BlacksmithResponse> resolveUrl(@Body @NotNull String urlPath, @NotNull @Query("siteId") String siteId, @NotNull @Query(C20314k.a.f69542n) String locale);
}
