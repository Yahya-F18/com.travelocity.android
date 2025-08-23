package com.expedia.bookings.services;

import com.expedia.bookings.data.GaiaSuggestion;
import com.expedia.bookings.utils.Constants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import retrofit2.http.GET;
import retrofit2.http.Query;
import ws3.AbstractC80849q;

/* loaded from: classes5.dex */
public interface GaiaSuggestApi {
    @GET("v1/features")
    AbstractC80849q<List<GaiaSuggestion>> gaiaNearBy(@Query("lat") Double d14, @Query("lng") Double d15, @Query("limit") Integer num, @Query("lob") String str, @Query(Constants.HOTEL_RECENT_REVIEWS_SORT_KEY) String str2, @Query(C20314k.a.f69542n) String str3, @Query("site") Integer num2, @Query("geoVersion") String str4);
}
