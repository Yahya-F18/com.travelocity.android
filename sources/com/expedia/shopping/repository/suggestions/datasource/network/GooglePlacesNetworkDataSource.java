package com.expedia.shopping.repository.suggestions.datasource.network;

import com.expedia.bookings.androidcommon.extensions.GoogleMapExtensionsKt;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.GooglePlacesApiQueryParams;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.repo.GooglePlacesDataSource;
import com.expedia.bookings.data.GooglePlacesResponse;
import com.expedia.bookings.data.SuggestionV4Response;
import com.expedia.destination.navigation.ScreenKt;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.PlacesClient;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.InterfaceC80851s;
import ws3.InterfaceC80852t;

/* compiled from: GooglePlacesNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00100\u000f2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/shopping/repository/suggestions/datasource/network/GooglePlacesNetworkDataSource;", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/repo/GooglePlacesDataSource;", "Lcom/google/android/libraries/places/api/net/PlacesClient;", "placesClient", "<init>", "(Lcom/google/android/libraries/places/api/net/PlacesClient;)V", "Lcom/expedia/bookings/data/GooglePlacesResponse;", "placesResponse", "", "isPlacesResponseInValid", "(Lcom/expedia/bookings/data/GooglePlacesResponse;)Z", "", "query", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "queryParams", "Lws3/q;", "Lcom/expedia/bookings/androidcommon/repository/Result;", "Lcom/expedia/bookings/data/SuggestionV4Response;", "getGooglePlacesSuggestions", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;)Lws3/q;", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "fields", "apiKey", "Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;", "token", "placeDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;)Lws3/q;", "Lcom/google/android/libraries/places/api/net/PlacesClient;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class GooglePlacesNetworkDataSource implements GooglePlacesDataSource {
    public static final int $stable = 8;

    @NotNull
    private final PlacesClient placesClient;

    public GooglePlacesNetworkDataSource(@NotNull PlacesClient placesClient) {
        Intrinsics.checkNotNullParameter(placesClient, "placesClient");
        this.placesClient = placesClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getGooglePlacesSuggestions$lambda$3(GooglePlacesApiQueryParams googlePlacesApiQueryParams, String str, GooglePlacesNetworkDataSource googlePlacesNetworkDataSource, final InterfaceC80851s emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        FindAutocompletePredictionsRequest.Builder query = FindAutocompletePredictionsRequest.builder().setSessionToken(googlePlacesApiQueryParams.getToken()).setQuery(str);
        if (googlePlacesApiQueryParams.getOrigin() != null) {
            query.setOrigin(googlePlacesApiQueryParams.getOrigin());
        }
        Task<FindAutocompletePredictionsResponse> taskFindAutocompletePredictions = googlePlacesNetworkDataSource.placesClient.findAutocompletePredictions(query.build());
        final Function1 function1 = new Function1() { // from class: com.expedia.shopping.repository.suggestions.datasource.network.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GooglePlacesNetworkDataSource.getGooglePlacesSuggestions$lambda$3$lambda$0(emitter, (FindAutocompletePredictionsResponse) obj);
            }
        };
        taskFindAutocompletePredictions.addOnSuccessListener(new OnSuccessListener() { // from class: com.expedia.shopping.repository.suggestions.datasource.network.b
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.expedia.shopping.repository.suggestions.datasource.network.c
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                GooglePlacesNetworkDataSource.getGooglePlacesSuggestions$lambda$3$lambda$2(emitter, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getGooglePlacesSuggestions$lambda$3$lambda$0(InterfaceC80851s interfaceC80851s, FindAutocompletePredictionsResponse findAutocompletePredictionsResponse) {
        Intrinsics.m123812g(findAutocompletePredictionsResponse);
        interfaceC80851s.onNext(new Result.Success(GoogleMapExtensionsKt.toSuggestionV4(findAutocompletePredictionsResponse)));
        interfaceC80851s.onComplete();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getGooglePlacesSuggestions$lambda$3$lambda$2(InterfaceC80851s interfaceC80851s, Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC80851s.onNext(new Result.Error("GOOGLE.SUGGEST." + it.getClass().getSimpleName(), it, null, 4, null));
        interfaceC80851s.onComplete();
    }

    private final boolean isPlacesResponseInValid(GooglePlacesResponse placesResponse) {
        if (placesResponse.getResult().getAddress().length() == 0 || placesResponse.getResult().getPlaceId().length() == 0) {
            return true;
        }
        return placesResponse.getResult().getGeometry().getLocation().getLat() == MapConstants.DEFAULT_COORDINATE && placesResponse.getResult().getGeometry().getLocation().getLat() == MapConstants.DEFAULT_COORDINATE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void placeDetail$lambda$7(String str, AutocompleteSessionToken autocompleteSessionToken, final GooglePlacesNetworkDataSource googlePlacesNetworkDataSource, final InterfaceC80851s emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Task<FetchPlaceResponse> taskFetchPlace = googlePlacesNetworkDataSource.placesClient.fetchPlace(FetchPlaceRequest.builder(str, Arrays.asList(Place.Field.ID, Place.Field.ADDRESS, Place.Field.LAT_LNG, Place.Field.RATING)).setSessionToken(autocompleteSessionToken).build());
        final Function1 function1 = new Function1() { // from class: com.expedia.shopping.repository.suggestions.datasource.network.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GooglePlacesNetworkDataSource.placeDetail$lambda$7$lambda$4(this.f55051d, emitter, (FetchPlaceResponse) obj);
            }
        };
        taskFetchPlace.addOnSuccessListener(new OnSuccessListener() { // from class: com.expedia.shopping.repository.suggestions.datasource.network.e
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.expedia.shopping.repository.suggestions.datasource.network.f
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                GooglePlacesNetworkDataSource.placeDetail$lambda$7$lambda$6(emitter, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit placeDetail$lambda$7$lambda$4(GooglePlacesNetworkDataSource googlePlacesNetworkDataSource, InterfaceC80851s interfaceC80851s, FetchPlaceResponse fetchPlaceResponse) {
        Intrinsics.m123812g(fetchPlaceResponse);
        if (googlePlacesNetworkDataSource.isPlacesResponseInValid(GoogleMapExtensionsKt.toGooglePlacesResponse(fetchPlaceResponse))) {
            interfaceC80851s.onNext(new Result.Error("GOOGLE.DETAIL.NOT_COMPLETE", new Throwable(), null, 4, null));
        } else {
            interfaceC80851s.onNext(new Result.Success(GoogleMapExtensionsKt.toGooglePlacesResponse(fetchPlaceResponse)));
        }
        interfaceC80851s.onComplete();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void placeDetail$lambda$7$lambda$6(InterfaceC80851s interfaceC80851s, Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC80851s.onNext(new Result.Error("GOOGLE.DETAIL." + it.getClass().getSimpleName(), it, null, 4, null));
        interfaceC80851s.onComplete();
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.googlesuggestions.repo.GooglePlacesDataSource
    @NotNull
    public AbstractC80849q<Result<SuggestionV4Response>> getGooglePlacesSuggestions(@NotNull final String query, @NotNull final GooglePlacesApiQueryParams queryParams) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        AbstractC80849q<Result<SuggestionV4Response>> abstractC80849qCreate = AbstractC80849q.create(new InterfaceC80852t() { // from class: com.expedia.shopping.repository.suggestions.datasource.network.g
            @Override // ws3.InterfaceC80852t
            /* renamed from: a */
            public final void mo40269a(InterfaceC80851s interfaceC80851s) {
                GooglePlacesNetworkDataSource.getGooglePlacesSuggestions$lambda$3(queryParams, query, this, interfaceC80851s);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCreate, "create(...)");
        return abstractC80849qCreate;
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.googlesuggestions.repo.GooglePlacesDataSource
    @NotNull
    public AbstractC80849q<Result<GooglePlacesResponse>> placeDetail(@NotNull final String placeId, @NotNull String fields, @NotNull String apiKey, @NotNull final AutocompleteSessionToken token) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(token, "token");
        AbstractC80849q<Result<GooglePlacesResponse>> abstractC80849qCreate = AbstractC80849q.create(new InterfaceC80852t() { // from class: com.expedia.shopping.repository.suggestions.datasource.network.h
            @Override // ws3.InterfaceC80852t
            /* renamed from: a */
            public final void mo40269a(InterfaceC80851s interfaceC80851s) {
                GooglePlacesNetworkDataSource.placeDetail$lambda$7(placeId, token, this, interfaceC80851s);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCreate, "create(...)");
        return abstractC80849qCreate;
    }
}
