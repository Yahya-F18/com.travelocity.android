package com.expedia.bookings.services.telemetry;

import com.expedia.bookings.utils.Constants;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* compiled from: TelemetryApi.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\b\u001a\u00020\tH'¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/services/telemetry/TelemetryApi;", "", "log", "Lretrofit2/Call;", "Lokhttp3/ResponseBody;", "requestBody", "Lcom/expedia/bookings/services/telemetry/DeprecatedTelemetrySystemEvent;", "reportBatchedSystemEvents", Key.EVENTS, "Lcom/expedia/bookings/services/telemetry/TelemetrySystemEvents;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TelemetryApi {
    @POST(Constants.TELEMETRY_SYSTEM_EVENT_ENDPOINT)
    @NotNull
    Call<ResponseBody> log(@Body @NotNull DeprecatedTelemetrySystemEvent requestBody);

    @POST(Constants.TELEMETRY_BATCHED_SYSTEM_EVENTS_ENDPOINT)
    @NotNull
    Call<ResponseBody> reportBatchedSystemEvents(@Body @NotNull TelemetrySystemEvents events);
}
