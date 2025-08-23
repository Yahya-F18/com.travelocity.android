package com.expedia.bookings.services.referral;

import com.expedia.bookings.data.referral.ReferralCodeParams;
import com.expedia.bookings.data.referral.ReferralCodeResponse;
import com.expedia.bookings.data.referral.ReferralConfigResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import ws3.AbstractC80849q;

/* compiled from: ReferralApi.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/services/referral/ReferralApi;", "", "Lcom/expedia/bookings/data/referral/ReferralCodeParams;", "referralCodeParams", "Lws3/q;", "Lcom/expedia/bookings/data/referral/ReferralCodeResponse;", "getReferralCode", "(Lcom/expedia/bookings/data/referral/ReferralCodeParams;)Lws3/q;", "", "siteId", "Lcom/expedia/bookings/data/referral/ReferralConfigResponse;", "getReferralConfigurationApi", "(Ljava/lang/String;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ReferralApi {
    @POST("/api/referral/v1/referralCode")
    @NotNull
    AbstractC80849q<ReferralCodeResponse> getReferralCode(@Body @NotNull ReferralCodeParams referralCodeParams);

    @GET("/api/referral/v1/configuration/{siteId}")
    @NotNull
    AbstractC80849q<ReferralConfigResponse> getReferralConfigurationApi(@Path("siteId") @NotNull String siteId);
}
