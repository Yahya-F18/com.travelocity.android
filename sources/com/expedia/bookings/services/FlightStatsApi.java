package com.expedia.bookings.services;

import com.expedia.bookings.data.trips.FlightStats;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;
import ws3.AbstractC80858z;

/* compiled from: FlightStatsApi.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001Jy\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\b\b\u0003\u0010\u000b\u001a\u00020\u00022\b\b\u0003\u0010\f\u001a\u00020\u0002H'¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/services/FlightStatsApi;", "", "", "carrierCode", "flightNumber", "year", "month", "day", "appId", "appKey", "airportCode", "codeType", "extendedOptions", "Lws3/z;", "Lcom/expedia/bookings/data/trips/FlightStats;", "getFlightStats", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lws3/z;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightStatsApi {

    /* compiled from: FlightStatsApi.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC80858z getFlightStats$default(FlightStatsApi flightStatsApi, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i14, Object obj) {
            if (obj == null) {
                return flightStatsApi.getFlightStats(str, str2, str3, str4, str5, str6, str7, str8, (i14 & 256) != 0 ? "FS" : str9, (i14 & 512) != 0 ? "useHTTPErrors+useInlinedReferences" : str10);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFlightStats");
        }
    }

    @GET("flightstatus/rest/v2/json/flight/status/{carrierCode}/{flightNumber}/dep/{year}/{month}/{day}?")
    @NotNull
    AbstractC80858z<FlightStats> getFlightStats(@Path("carrierCode") @NotNull String carrierCode, @Path("flightNumber") @NotNull String flightNumber, @Path("year") @NotNull String year, @Path("month") @NotNull String month, @Path("day") @NotNull String day, @NotNull @Query("appId") String appId, @NotNull @Query("appKey") String appKey, @NotNull @Query(PlaceTypes.AIRPORT) String airportCode, @NotNull @Query("codeType") String codeType, @NotNull @Query("extendedOptions") String extendedOptions);
}
