package com.expedia.bookings.services.onekey;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* compiled from: OneKeyUserApi.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/services/onekey/OneKeyUserApi;", "", "fetchOneKeyUserData", "Lretrofit2/Response;", "Lcom/expedia/bookings/services/onekey/OneKeyUserApiResponse;", "siteid", "", "tuid", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface OneKeyUserApi {
    @GET("m/api/config/isuseronekey")
    Object fetchOneKeyUserData(@Query("siteid") int i14, @Query("tuid") int i15, @NotNull Continuation<? super Response<OneKeyUserApiResponse>> continuation);
}
