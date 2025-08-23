package com.expedia.bookings.services;

import com.expedia.bookings.data.trips.ItinCancellationResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.GET;
import retrofit2.http.Url;
import ws3.AbstractC80858z;

/* compiled from: ItinCancellationAPI.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/services/ItinCancellationAPI;", "", "", "url", "Lws3/z;", "Lcom/expedia/bookings/data/trips/ItinCancellationResponse;", "cancelBooking", "(Ljava/lang/String;)Lws3/z;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ItinCancellationAPI {
    @GET
    @NotNull
    AbstractC80858z<ItinCancellationResponse> cancelBooking(@Url @NotNull String url);
}
