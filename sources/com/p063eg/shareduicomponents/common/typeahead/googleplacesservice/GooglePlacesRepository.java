package com.p063eg.shareduicomponents.common.typeahead.googleplacesservice;

import android.net.Uri;
import com.expedia.android.maps.api.Bounds;
import com.expedia.destination.navigation.ScreenKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import com.google.android.libraries.places.api.model.Place;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.Coordinates;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GooglePlacesRepository.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0013J6\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00072\u0006\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePlacesRepository;", "", "googlePlacesDataSource", "Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePlacesRemoteDataSource;", "<init>", "(Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePlacesRemoteDataSource;)V", "getGooglePlacesSuggestions", "", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "query", "", "visibleBounds", "Lcom/expedia/android/maps/api/Bounds;", "excludeLodging", "", "(Ljava/lang/String;Lcom/expedia/android/maps/api/Bounds;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAutocompleteLocation", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlaceDetails", "Lcom/google/android/libraries/places/api/model/Place;", "getPhotosUriFromPlace", "Landroid/net/Uri;", "place", "maxUrisToGenerate", "", LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, "maxHeight", "(Lcom/google/android/libraries/places/api/model/Place;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final class GooglePlacesRepository {
    public static final int $stable = 8;

    @NotNull
    private final GooglePlacesRemoteDataSource googlePlacesDataSource;

    public GooglePlacesRepository(@NotNull GooglePlacesRemoteDataSource googlePlacesDataSource) {
        Intrinsics.checkNotNullParameter(googlePlacesDataSource, "googlePlacesDataSource");
        this.googlePlacesDataSource = googlePlacesDataSource;
    }

    public static /* synthetic */ Object getGooglePlacesSuggestions$default(GooglePlacesRepository googlePlacesRepository, String str, Bounds bounds, boolean z14, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            bounds = null;
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return googlePlacesRepository.getGooglePlacesSuggestions(str, bounds, z14, continuation);
    }

    public static /* synthetic */ Object getPhotosUriFromPlace$default(GooglePlacesRepository googlePlacesRepository, Place place, int i14, int i15, int i16, Continuation continuation, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i14 = 5;
        }
        return googlePlacesRepository.getPhotosUriFromPlace(place, i14, i15, i16, continuation);
    }

    public final Object getAutocompleteLocation(@NotNull String str, @NotNull Continuation<? super Coordinates> continuation) {
        return this.googlePlacesDataSource.getAutocompleteLocation(str, continuation);
    }

    public final Object getGooglePlacesSuggestions(@NotNull String str, Bounds bounds, boolean z14, @NotNull Continuation<? super List<SuggestionV4>> continuation) {
        return this.googlePlacesDataSource.getGooglePlacesSuggestions(str, bounds, z14, continuation);
    }

    public final Object getPhotosUriFromPlace(@NotNull Place place, int i14, int i15, int i16, @NotNull Continuation<? super List<? extends Uri>> continuation) {
        return this.googlePlacesDataSource.getPhotosUriFromPlace(place, i14, i15, i16, continuation);
    }

    public final Object getPlaceDetails(@NotNull String str, @NotNull Continuation<? super Place> continuation) {
        return this.googlePlacesDataSource.getPlaceDetails(str, continuation);
    }
}
