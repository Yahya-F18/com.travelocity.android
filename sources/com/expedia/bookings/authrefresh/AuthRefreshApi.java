package com.expedia.bookings.authrefresh;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;

/* compiled from: AuthRefreshApi.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/authrefresh/AuthRefreshApi;", "", "refresh", "Lretrofit2/Response;", "Lcom/expedia/bookings/authrefresh/AuthRefreshResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface AuthRefreshApi {
    @GET("api/user/sign-in/refresh")
    Object refresh(@NotNull Continuation<? super Response<AuthRefreshResponse>> continuation);
}
