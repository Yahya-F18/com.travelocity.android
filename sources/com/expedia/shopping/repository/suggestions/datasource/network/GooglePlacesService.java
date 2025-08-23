package com.expedia.shopping.repository.suggestions.datasource.network;

import com.expedia.bookings.data.GooglePlacesResponse;
import com.expedia.bookings.data.GoogleSuggestionResponse;
import com.expedia.destination.navigation.ScreenKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.GET;
import retrofit2.http.Query;
import ws3.AbstractC80849q;

/* compiled from: GooglePlacesService.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JK\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\b\b\u0001\u0010\f\u001a\u00020\u00022\b\b\u0001\u0010\r\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/shopping/repository/suggestions/datasource/network/GooglePlacesService;", "", "", "query", "apiKey", "token", "origin", "radius", "Lws3/q;", "Lcom/expedia/bookings/data/GoogleSuggestionResponse;", "googleLocationSuggestion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lws3/q;", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "fields", "Lcom/expedia/bookings/data/GooglePlacesResponse;", "placesDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface GooglePlacesService {
    @GET("maps/api/place/autocomplete/json")
    @NotNull
    AbstractC80849q<GoogleSuggestionResponse> googleLocationSuggestion(@NotNull @Query("input") String query, @NotNull @Query(Element.JSON_PROPERTY_KEY) String apiKey, @NotNull @Query("sessiontoken") String token, @Query("origin") String origin, @Query("radius") String radius);

    @GET("maps/api/place/details/json")
    @NotNull
    AbstractC80849q<GooglePlacesResponse> placesDetail(@NotNull @Query("place_id") String placeId, @NotNull @Query("fields") String fields, @NotNull @Query(Element.JSON_PROPERTY_KEY) String apiKey, @NotNull @Query("sessiontoken") String token);
}
