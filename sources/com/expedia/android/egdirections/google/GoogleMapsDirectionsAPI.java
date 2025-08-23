package com.expedia.android.egdirections.google;

import com.expedia.android.maps.BuildConfig;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* compiled from: GoogleMapsDirectionsAPI.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u0006H'¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/egdirections/google/GoogleMapsDirectionsAPI;", "", "getRoute", "Lretrofit2/Call;", "Lcom/expedia/android/egdirections/google/GoogleMapsDirectionsAPIResponse;", "travelMode", "", "originLatLng", "destinationLatLng", "accessKey", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface GoogleMapsDirectionsAPI {
    @GET("/maps/api/directions/json")
    @NotNull
    Call<GoogleMapsDirectionsAPIResponse> getRoute(@NotNull @Query("mode") String travelMode, @NotNull @Query("origin") String originLatLng, @NotNull @Query("destination") String destinationLatLng, @NotNull @Query(Element.JSON_PROPERTY_KEY) String accessKey);
}
