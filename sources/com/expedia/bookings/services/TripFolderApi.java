package com.expedia.bookings.services;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import ws3.AbstractC80849q;

/* compiled from: TripFolderApi.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001JI\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0006H'¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\r\u001a\u00020\nH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\u0010\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/services/TripFolderApi;", "", "", "tripId", "authKey", "pageId", "", "useCache", "useConnectedTrips", "Lws3/q;", "Lorg/json/JSONObject;", "getTripFolderDetailsWithTripId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)Lws3/q;", "requestBody", "addGuestBookedItinerary", "(Lorg/json/JSONObject;)Lws3/q;", "shareToken", "addSharedItineraryProducts", "(Ljava/lang/String;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TripFolderApi {
    @POST("m/api/trips/tripfolders/addGuestBookedItinerary")
    @NotNull
    AbstractC80849q<JSONObject> addGuestBookedItinerary(@Body @NotNull JSONObject requestBody);

    @GET("m/api/trips/tripfolders/addSharedItineraryProducts/{shareToken}")
    @NotNull
    AbstractC80849q<JSONObject> addSharedItineraryProducts(@Path("shareToken") @NotNull String shareToken);

    @GET("/m/api/trips/tripfolders/tripId/{tripFolderId}")
    @NotNull
    AbstractC80849q<JSONObject> getTripFolderDetailsWithTripId(@Path("tripFolderId") @NotNull String tripId, @Header("clientTripsKey") @NotNull String authKey, @Header("x-page-id") @NotNull String pageId, @Query("useCache") boolean useCache, @Query("useConnectedTrips") Boolean useConnectedTrips);
}
