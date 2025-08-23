package com.expedia.bookings.services;

import com.expedia.bookings.data.flights.BaggageInfoResponse;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.POST;
import ws3.AbstractC80849q;

/* compiled from: BaggageApi.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JA\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072*\b\u0001\u0010\u0006\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u00050\u0002H'¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/services/BaggageApi;", "", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "queryParams", "Lws3/q;", "Lcom/expedia/bookings/data/flights/BaggageInfoResponse;", "baggageInfo", "(Ljava/util/List;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface BaggageApi {
    @POST("/api/flight/baggagefees")
    @NotNull
    AbstractC80849q<BaggageInfoResponse> baggageInfo(@Body @NotNull List<HashMap<String, String>> queryParams);
}
