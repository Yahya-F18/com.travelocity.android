package com.expedia.bookings.services;

import com.expedia.bookings.data.CardFeeResponse;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Query;
import ws3.AbstractC80849q;

/* loaded from: classes5.dex */
public interface CardFeeApi {
    @FormUrlEncoded
    @POST("api/flight/trip/cardFee")
    AbstractC80849q<CardFeeResponse> cardFee(@Field("tripId") String str, @Field("creditCardId") String str2, @Query("featureOverride") String str3);
}
