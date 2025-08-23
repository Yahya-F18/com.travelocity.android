package com.expedia.bookings.services.flights;

import com.expedia.bookings.data.flights.RichContentRequest;
import com.expedia.bookings.data.flights.RichContentResponse;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import ws3.AbstractC80849q;

/* compiled from: FlightRichContentApi.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/services/flights/FlightRichContentApi;", "", "Lcom/expedia/bookings/data/flights/RichContentRequest;", ReqResponseLog.KEY_REQUEST, "Lws3/q;", "Lcom/expedia/bookings/data/flights/RichContentResponse;", "richContent", "(Lcom/expedia/bookings/data/flights/RichContentRequest;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightRichContentApi {
    @Headers({"Content-Type: application/json"})
    @POST("/m/api/flight/getRichContent")
    @NotNull
    AbstractC80849q<RichContentResponse> richContent(@Body @NotNull RichContentRequest request);
}
