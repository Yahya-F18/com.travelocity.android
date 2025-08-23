package com.expedia.bookings.androidcommon.typeahead.repository;

import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.GooglePlacesApiQueryParams;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.repo.GooglePlacesDataSource;
import com.expedia.bookings.data.GooglePlacesResponse;
import com.expedia.bookings.data.SuggestionV4Response;
import com.expedia.cars.utils.CarConstants;
import com.expedia.destination.navigation.ScreenKt;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: SearchSuggestionRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013Je\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\r0\f2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepositoryImpl;", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionDataSource;", "searchSuggestionDataSource", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/repo/GooglePlacesDataSource;", "googlePlacesDataSource", "<init>", "(Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionDataSource;Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/repo/GooglePlacesDataSource;)V", "", "query", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "queryParams", "Lws3/q;", "Lcom/expedia/bookings/androidcommon/repository/Result;", "Lcom/expedia/bookings/data/SuggestionV4Response;", "getGooglePlacesSuggestions", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;)Lws3/q;", "lob", "getHotelSearchSuggestions", "(Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "", "regionType", "", "isDestination", "typeaheadFeatures", CarConstants.KEY_LINE_OF_BUSINESS, "maxNumberOfResults", "packageType", "personalize", "getSearchSuggestions", "(Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Lws3/q;", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "fields", "apiKey", "Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;", "token", "Lcom/expedia/bookings/data/GooglePlacesResponse;", "placeDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;)Lws3/q;", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionDataSource;", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/repo/GooglePlacesDataSource;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SearchSuggestionRepositoryImpl implements SearchSuggestionRepository {
    public static final int $stable = 0;

    @NotNull
    private final GooglePlacesDataSource googlePlacesDataSource;

    @NotNull
    private final SearchSuggestionDataSource searchSuggestionDataSource;

    public SearchSuggestionRepositoryImpl(@NotNull SearchSuggestionDataSource searchSuggestionDataSource, @NotNull GooglePlacesDataSource googlePlacesDataSource) {
        Intrinsics.checkNotNullParameter(searchSuggestionDataSource, "searchSuggestionDataSource");
        Intrinsics.checkNotNullParameter(googlePlacesDataSource, "googlePlacesDataSource");
        this.searchSuggestionDataSource = searchSuggestionDataSource;
        this.googlePlacesDataSource = googlePlacesDataSource;
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository
    @NotNull
    public AbstractC80849q<Result<SuggestionV4Response>> getGooglePlacesSuggestions(@NotNull String query, @NotNull GooglePlacesApiQueryParams queryParams) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        return this.googlePlacesDataSource.getGooglePlacesSuggestions(query, queryParams);
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository
    @NotNull
    public AbstractC80849q<Result<SuggestionV4Response>> getHotelSearchSuggestions(@NotNull String query, @NotNull String lob) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(lob, "lob");
        AbstractC80849q<Result<SuggestionV4Response>> abstractC80849qStartWithItem = this.searchSuggestionDataSource.getHotelSearchSuggestions(query, lob).startWithItem(Result.Loading.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem, "startWithItem(...)");
        return abstractC80849qStartWithItem;
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository
    @NotNull
    public AbstractC80849q<Result<SuggestionV4Response>> getSearchSuggestions(@NotNull String query, int regionType, boolean isDestination, String typeaheadFeatures, String lineOfBusiness, Integer maxNumberOfResults, String packageType, Boolean personalize) {
        Intrinsics.checkNotNullParameter(query, "query");
        return this.searchSuggestionDataSource.getSearchSuggestions(query, regionType, isDestination, typeaheadFeatures, lineOfBusiness, maxNumberOfResults, packageType, personalize);
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository
    @NotNull
    public AbstractC80849q<Result<GooglePlacesResponse>> placeDetail(@NotNull String placeId, @NotNull String fields, @NotNull String apiKey, @NotNull AutocompleteSessionToken token) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(token, "token");
        return this.googlePlacesDataSource.placeDetail(placeId, fields, apiKey, token);
    }
}
