package com.expedia.bookings.services;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import retrofit2.Response;
import retrofit2.http.POST;
import retrofit2.http.Query;
import ws3.AbstractC80849q;

/* compiled from: AccountSignInApi.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J9\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/services/AccountSignInApi;", "", "", "profileOnly", "inclueFullPaymentProfile", "", "profileTypes", "Lws3/q;", "Lretrofit2/Response;", "Lorg/json/JSONObject;", "signInWithCookies", "(ZZLjava/lang/String;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface AccountSignInApi {

    /* compiled from: AccountSignInApi.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC80849q signInWithCookies$default(AccountSignInApi accountSignInApi, boolean z14, boolean z15, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: signInWithCookies");
            }
            if ((i14 & 1) != 0) {
                z14 = true;
            }
            if ((i14 & 2) != 0) {
                z15 = true;
            }
            if ((i14 & 4) != 0) {
                str = "HOTEL,FLIGHT";
            }
            return accountSignInApi.signInWithCookies(z14, z15, str);
        }
    }

    @POST("api/user/sign-in")
    @NotNull
    AbstractC80849q<Response<JSONObject>> signInWithCookies(@Query("profileOnly") boolean profileOnly, @Query("includeFullPaymentProfile") boolean inclueFullPaymentProfile, @NotNull @Query("profileTypes") String profileTypes);
}
