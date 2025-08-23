package com.expedia.bookings.user;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* compiled from: CookielessUserLogoutApi.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/user/CookielessUserLogoutApi;", "", "logOut", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "cookie", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logOutVrbo", "site", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CookielessUserLogoutApi {
    @GET("user/logout")
    Object logOut(@Header("Cookie") @NotNull String str, @NotNull Continuation<? super Response<ResponseBody>> continuation);

    @GET("/auth/ui/logout")
    Object logOutVrbo(@Header("Cookie") @NotNull String str, @NotNull @Query("site") String str2, @NotNull Continuation<? super Response<ResponseBody>> continuation);
}
