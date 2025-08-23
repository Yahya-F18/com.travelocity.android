package com.expedia.bookings.egTrueValue;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* compiled from: EGTrueValueApi.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/egTrueValue/EGTrueValueApi;", "", "getEstimatedGrossProfit", "Lcom/expedia/bookings/egTrueValue/EGTrueValueResponse;", "body", "Lcom/expedia/bookings/egTrueValue/EGTrueValueRequest;", "(Lcom/expedia/bookings/egTrueValue/EGTrueValueRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface EGTrueValueApi {
    @POST("egtv/trips/")
    Object getEstimatedGrossProfit(@Body @NotNull EGTrueValueRequest eGTrueValueRequest, @NotNull Continuation<? super EGTrueValueResponse> continuation);
}
