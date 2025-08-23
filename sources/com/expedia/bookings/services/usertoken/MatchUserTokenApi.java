package com.expedia.bookings.services.usertoken;

import com.expedia.bookings.data.usertoken.MatchUserTokenRequestParams;
import com.expedia.bookings.data.usertoken.MatchUserTokenResponse;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;
import ws3.AbstractC80849q;

/* compiled from: MatchUserTokenApi.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J7\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0016\b\u0001\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H'¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/services/usertoken/MatchUserTokenApi;", "", "Lcom/expedia/bookings/data/usertoken/MatchUserTokenRequestParams;", "matchUserTokenRequestParams", "", "", "deepLinkQueryParams", "Lws3/q;", "Lcom/expedia/bookings/data/usertoken/MatchUserTokenResponse;", "matchUserToken", "(Lcom/expedia/bookings/data/usertoken/MatchUserTokenRequestParams;Ljava/util/Map;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface MatchUserTokenApi {
    @POST("/api/tokenprocessor")
    @NotNull
    AbstractC80849q<MatchUserTokenResponse> matchUserToken(@Body @NotNull MatchUserTokenRequestParams matchUserTokenRequestParams, @QueryMap Map<String, String> deepLinkQueryParams);
}
