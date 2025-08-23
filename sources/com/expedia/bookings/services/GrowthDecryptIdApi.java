package com.expedia.bookings.services;

import com.expedia.bookings.data.DecryptIdResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* compiled from: GrowthDecryptIdService.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H§@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/services/GrowthDecryptIdApi;", "", "decryptTripId", "Lcom/expedia/bookings/data/DecryptIdResponse;", "requestBody", "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface GrowthDecryptIdApi {
    @POST("api/decryptId")
    Object decryptTripId(@Body @NotNull Map<String, String> map, @NotNull Continuation<? super DecryptIdResponse> continuation);
}
