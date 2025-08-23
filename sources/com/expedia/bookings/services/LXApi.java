package com.expedia.bookings.services;

import com.expedia.bookings.data.p075lx.LXCreateTripRequestParams;
import com.expedia.bookings.data.p075lx.LXCreateTripResponse;
import com.expedia.bookings.data.p075lx.LXReviewsResponse;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.google.gson.C19435m;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;
import ws3.AbstractC80849q;

/* loaded from: classes5.dex */
public interface LXApi {
    @Headers({"Cache-Control: no-cache"})
    @GET("/lx/api/activityComments?orderByLatest=true")
    AbstractC80849q<LXReviewsResponse> activityComments(@Query("activityId") String str, @Query(UrlParamsAndKeys.originKey) int i14, @Query(UrlParamsAndKeys.destinationKey) int i15);

    @Headers({"Content-Type: application/json"})
    @POST("/LXCreateTrip")
    AbstractC80849q<LXCreateTripResponse> createTrip(@Body LXCreateTripRequestParams lXCreateTripRequestParams);

    @Headers({"Content-Type: application/json"})
    @POST("/LXCreateTrip")
    AbstractC80849q<LXCreateTripResponse> createTripV1(@Body C19435m c19435m);
}
