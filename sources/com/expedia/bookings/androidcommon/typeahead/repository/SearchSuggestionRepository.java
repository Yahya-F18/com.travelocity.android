package com.expedia.bookings.androidcommon.typeahead.repository;

import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.GooglePlacesApiQueryParams;
import com.expedia.bookings.data.GooglePlacesResponse;
import com.expedia.bookings.data.SuggestionV4Response;
import com.expedia.cars.utils.CarConstants;
import com.expedia.destination.navigation.ScreenKt;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: SearchSuggestionRepository.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJe\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00060\u00052\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "", "", "query", "lob", "Lws3/q;", "Lcom/expedia/bookings/androidcommon/repository/Result;", "Lcom/expedia/bookings/data/SuggestionV4Response;", "getHotelSearchSuggestions", "(Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "", "regionType", "", "isDestination", "typeaheadFeatures", CarConstants.KEY_LINE_OF_BUSINESS, "maxNumberOfResults", "packageType", "personalize", "getSearchSuggestions", "(Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Lws3/q;", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "queryParams", "getGooglePlacesSuggestions", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;)Lws3/q;", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "fields", "apiKey", "Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;", "token", "Lcom/expedia/bookings/data/GooglePlacesResponse;", "placeDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;)Lws3/q;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface SearchSuggestionRepository {
    @NotNull
    AbstractC80849q<Result<SuggestionV4Response>> getGooglePlacesSuggestions(@NotNull String query, @NotNull GooglePlacesApiQueryParams queryParams);

    @NotNull
    AbstractC80849q<Result<SuggestionV4Response>> getHotelSearchSuggestions(@NotNull String query, @NotNull String lob);

    @NotNull
    AbstractC80849q<Result<SuggestionV4Response>> getSearchSuggestions(@NotNull String query, int regionType, boolean isDestination, String typeaheadFeatures, String lineOfBusiness, Integer maxNumberOfResults, String packageType, Boolean personalize);

    @NotNull
    AbstractC80849q<Result<GooglePlacesResponse>> placeDetail(@NotNull String placeId, @NotNull String fields, @NotNull String apiKey, @NotNull AutocompleteSessionToken token);
}
