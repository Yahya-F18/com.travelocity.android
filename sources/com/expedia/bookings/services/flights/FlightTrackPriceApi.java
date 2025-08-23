package com.expedia.bookings.services.flights;

import com.expedia.bookings.data.flights.FlightTrackPriceSubscriptionResponse;
import com.expedia.bookings.data.flights.FlightTrackPricesStatusResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmSuppressWildcards;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import ws3.AbstractC80849q;

/* compiled from: FlightTrackPriceApi.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002H'¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/services/flights/FlightTrackPriceApi;", "", "", "", "postParams", "Lws3/q;", "Lcom/expedia/bookings/data/flights/FlightTrackPriceSubscriptionResponse;", "subscribe", "(Ljava/util/Map;)Lws3/q;", "Lcom/expedia/bookings/data/flights/FlightTrackPricesStatusResponse;", "status", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmSuppressWildcards
/* loaded from: classes5.dex */
public interface FlightTrackPriceApi {
    @Headers({"Content-Type: application/json"})
    @POST("flights/pricealerts/status")
    @NotNull
    AbstractC80849q<FlightTrackPricesStatusResponse> status(@Body @NotNull Map<String, Object> postParams);

    @Headers({"Content-Type: application/json"})
    @POST("flights/pricealerts/subscribe")
    @NotNull
    AbstractC80849q<FlightTrackPriceSubscriptionResponse> subscribe(@Body @NotNull Map<String, Object> postParams);
}
