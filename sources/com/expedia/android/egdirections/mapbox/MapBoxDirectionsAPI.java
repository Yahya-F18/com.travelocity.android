package com.expedia.android.egdirections.mapbox;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* compiled from: MapBoxDirectionsAPI.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001JJ\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0006H'¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/egdirections/mapbox/MapBoxDirectionsAPI;", "", "getRoute", "Lretrofit2/Call;", "Lcom/expedia/android/egdirections/mapbox/MapBoxDirectionsAPIResponse;", "travelMode", "", "originLat", "originLng", "destLat", "destLng", "accessToken", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface MapBoxDirectionsAPI {
    @GET("/directions/v5/mapbox/{mode}/{originLat},{originLng};{destLat},{destLng}/?geometries=geojson")
    @NotNull
    Call<MapBoxDirectionsAPIResponse> getRoute(@Path("mode") @NotNull String travelMode, @Path("originLat") @NotNull String originLat, @Path("originLng") @NotNull String originLng, @Path("destLat") @NotNull String destLat, @Path("destLng") @NotNull String destLng, @NotNull @Query("access_token") String accessToken);
}
