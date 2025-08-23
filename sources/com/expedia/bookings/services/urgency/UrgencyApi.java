package com.expedia.bookings.services.urgency;

import com.expedia.bookings.data.urgency.UrgencyResponse;
import io.ably.lib.realtime.Presence;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.GET;
import retrofit2.http.Query;
import ws3.AbstractC80849q;

/* compiled from: UrgencyApi.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JK\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/services/urgency/UrgencyApi;", "", "", "ids", "checkinDate", "checkoutDate", Presence.GET_CLIENTID, "type", "Lws3/q;", "Lcom/expedia/bookings/data/urgency/UrgencyResponse;", "compression", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface UrgencyApi {

    /* compiled from: UrgencyApi.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC80849q compression$default(UrgencyApi urgencyApi, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: compression");
            }
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            if ((i14 & 4) != 0) {
                str3 = null;
            }
            if ((i14 & 16) != 0) {
                str5 = "compression";
            }
            return urgencyApi.compression(str, str2, str3, str4, str5);
        }
    }

    @GET("ticker/region?")
    @NotNull
    AbstractC80849q<UrgencyResponse> compression(@NotNull @Query("ids") String ids, @Query("checkinDate") String checkinDate, @Query("checkoutDate") String checkoutDate, @NotNull @Query(Presence.GET_CLIENTID) String clientId, @NotNull @Query("type") String type);
}
