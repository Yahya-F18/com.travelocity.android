package com.expedia.bookings.services;

import com.expedia.bookings.data.flights.FlightCreateTripResponse;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import ws3.AbstractC80849q;

/* loaded from: classes5.dex */
public interface InsuranceApi {
    @FormUrlEncoded
    @POST("/m/api/insurance/add")
    AbstractC80849q<FlightCreateTripResponse> addInsuranceToTrip(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/m/api/insurance/remove")
    AbstractC80849q<FlightCreateTripResponse> removeInsuranceFromTrip(@FieldMap Map<String, Object> map);
}
