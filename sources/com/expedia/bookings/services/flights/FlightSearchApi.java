package com.expedia.bookings.services.flights;

import com.expedia.bookings.data.flights.FlightSearchResponse;
import com.expedia.bookings.data.flights.FlightsCacheHydrateRequest;
import com.expedia.bookings.utils.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import org.json.JSONObject;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;
import ws3.AbstractC80849q;

/* loaded from: classes5.dex */
public interface FlightSearchApi {
    @POST("api/flight/airportDropDown")
    AbstractC80849q<JSONObject> flightRoutesSearch();

    @FormUrlEncoded
    @POST("api/flight/search?lccAndMerchantFareCheckoutAllowed=true")
    AbstractC80849q<FlightSearchResponse> flightSearch(@FieldMap Map<String, Object> map, @Query("childTravelerAge") List<Integer> list, @Query("cabinClassPreference") String str, @Field("ul") Integer num, @Field("fl0") String str2, @Query("featureOverride") String str3, @Field("maxOfferCount") Integer num2);

    @Headers({"Content-Type: application/json"})
    @POST("m/api/flight/search/v1")
    AbstractC80849q<FlightSearchResponse> flightSearchMultiDestination(@Query("featureOverride") String str, @Query("maxOfferCount") Integer num, @Body Map<String, Object> map);

    @POST(Constants.FLIGHTS_CACHE_HYDRATION_REQUEST_NAME)
    AbstractC80849q<Unit> hydrateFlightSearchCache(@Body FlightsCacheHydrateRequest flightsCacheHydrateRequest, @Header("X-EXTRAS") String str);
}
