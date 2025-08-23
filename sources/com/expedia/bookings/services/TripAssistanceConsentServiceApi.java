package com.expedia.bookings.services;

import com.expedia.bookings.data.EmptyResponse;
import com.expedia.bookings.data.TripAssistanceConsentBody;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import ws3.AbstractC80858z;

/* compiled from: TripAssistanceConsentServiceApi.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0003H'¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/services/TripAssistanceConsentServiceApi;", "", "Lws3/z;", "Lcom/expedia/bookings/data/TripAssistanceConsentBody;", "getConsent", "()Lws3/z;", "body", "Lcom/expedia/bookings/data/EmptyResponse;", "postConsent", "(Lcom/expedia/bookings/data/TripAssistanceConsentBody;)Lws3/z;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TripAssistanceConsentServiceApi {
    @GET("connected-trips/user-consent")
    @NotNull
    AbstractC80858z<TripAssistanceConsentBody> getConsent();

    @POST("connected-trips/user-consent")
    @NotNull
    AbstractC80858z<EmptyResponse> postConsent(@Body @NotNull TripAssistanceConsentBody body);
}
