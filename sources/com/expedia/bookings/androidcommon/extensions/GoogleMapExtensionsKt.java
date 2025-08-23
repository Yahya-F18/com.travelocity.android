package com.expedia.bookings.androidcommon.extensions;

import com.expedia.bookings.data.GooglePlacesResponse;
import com.expedia.bookings.data.GooglePrediction;
import com.expedia.bookings.data.PlaceGeometry;
import com.expedia.bookings.data.PlaceLocation;
import com.expedia.bookings.data.PlaceResult;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.SuggestionV4Response;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;

/* compiled from: GoogleMapExtensions.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/google/android/gms/maps/GoogleMap;", "Lws3/x;", "", "observer", "subscribeOnClick", "(Lcom/google/android/gms/maps/GoogleMap;Lws3/x;)V", "Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsResponse;", "Lcom/expedia/bookings/data/SuggestionV4Response;", "toSuggestionV4", "(Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsResponse;)Lcom/expedia/bookings/data/SuggestionV4Response;", "Lcom/google/android/libraries/places/api/model/AutocompletePrediction;", "Lcom/expedia/bookings/data/GooglePrediction;", "toGooglePrediction", "(Lcom/google/android/libraries/places/api/model/AutocompletePrediction;)Lcom/expedia/bookings/data/GooglePrediction;", "Lcom/google/android/libraries/places/api/net/FetchPlaceResponse;", "Lcom/expedia/bookings/data/GooglePlacesResponse;", "toGooglePlacesResponse", "(Lcom/google/android/libraries/places/api/net/FetchPlaceResponse;)Lcom/expedia/bookings/data/GooglePlacesResponse;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class GoogleMapExtensionsKt {
    public static final void subscribeOnClick(@NotNull GoogleMap googleMap, @NotNull final InterfaceC80856x<Unit> observer) {
        Intrinsics.checkNotNullParameter(googleMap, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        googleMap.setOnMapClickListener(new GoogleMap.OnMapClickListener() { // from class: com.expedia.bookings.androidcommon.extensions.e
            @Override // com.google.android.gms.maps.GoogleMap.OnMapClickListener
            public final void onMapClick(LatLng latLng) {
                GoogleMapExtensionsKt.subscribeOnClick$lambda$0(observer, latLng);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeOnClick$lambda$0(InterfaceC80856x interfaceC80856x, LatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC80856x.onNext(Unit.f159932a);
    }

    @NotNull
    public static final GooglePlacesResponse toGooglePlacesResponse(@NotNull FetchPlaceResponse fetchPlaceResponse) {
        Intrinsics.checkNotNullParameter(fetchPlaceResponse, "<this>");
        LatLng latLng = fetchPlaceResponse.getPlace().getLatLng();
        double d14 = MapConstants.DEFAULT_COORDINATE;
        double d15 = latLng != null ? latLng.latitude : 0.0d;
        LatLng latLng2 = fetchPlaceResponse.getPlace().getLatLng();
        if (latLng2 != null) {
            d14 = latLng2.longitude;
        }
        PlaceGeometry placeGeometry = new PlaceGeometry(new PlaceLocation(d15, d14));
        String address = fetchPlaceResponse.getPlace().getAddress();
        if (address == null) {
            address = "";
        }
        String id4 = fetchPlaceResponse.getPlace().getId();
        String str = id4 != null ? id4 : "";
        Double rating = fetchPlaceResponse.getPlace().getRating();
        return new GooglePlacesResponse("OK", new PlaceResult(address, str, rating != null ? (float) rating.doubleValue() : 0.0f, placeGeometry));
    }

    @NotNull
    public static final GooglePrediction toGooglePrediction(@NotNull AutocompletePrediction autocompletePrediction) {
        Intrinsics.checkNotNullParameter(autocompletePrediction, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<Place.Type> it = autocompletePrediction.getPlaceTypes().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().name());
        }
        String string = autocompletePrediction.getPrimaryText(null).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Integer distanceMeters = autocompletePrediction.getDistanceMeters();
        int iIntValue = distanceMeters != null ? distanceMeters.intValue() : 0;
        String placeId = autocompletePrediction.getPlaceId();
        Intrinsics.checkNotNullExpressionValue(placeId, "getPlaceId(...)");
        String placeId2 = autocompletePrediction.getPlaceId();
        Intrinsics.checkNotNullExpressionValue(placeId2, "getPlaceId(...)");
        return new GooglePrediction(string, iIntValue, placeId, placeId2, arrayList);
    }

    @NotNull
    public static final SuggestionV4Response toSuggestionV4(@NotNull FindAutocompletePredictionsResponse findAutocompletePredictionsResponse) {
        Intrinsics.checkNotNullParameter(findAutocompletePredictionsResponse, "<this>");
        ArrayList arrayList = new ArrayList();
        List<AutocompletePrediction> autocompletePredictions = findAutocompletePredictionsResponse.getAutocompletePredictions();
        if (autocompletePredictions == null || autocompletePredictions.isEmpty()) {
            SuggestionV4Response suggestionV4Response = new SuggestionV4Response();
            suggestionV4Response.suggestions = arrayList;
            return suggestionV4Response;
        }
        for (AutocompletePrediction autocompletePrediction : findAutocompletePredictionsResponse.getAutocompletePredictions()) {
            SuggestionV4 suggestionV4 = new SuggestionV4();
            SuggestionV4.RegionNames regionNames = new SuggestionV4.RegionNames();
            regionNames.displayName = autocompletePrediction.getFullText(null).toString();
            regionNames.fullName = autocompletePrediction.getFullText(null).toString();
            regionNames.shortName = autocompletePrediction.getPrimaryText(null).toString();
            regionNames.primaryDisplayName = autocompletePrediction.getPrimaryText(null).toString();
            regionNames.secondaryDisplayName = autocompletePrediction.getSecondaryText(null).toString();
            suggestionV4.regionNames = regionNames;
            Intrinsics.m123812g(autocompletePrediction);
            suggestionV4.googlePrediction = toGooglePrediction(autocompletePrediction);
            suggestionV4.iconType = SuggestionV4.IconType.HISTORY_ICON;
            arrayList.add(suggestionV4);
        }
        SuggestionV4Response suggestionV4Response2 = new SuggestionV4Response();
        suggestionV4Response2.suggestions = arrayList;
        return suggestionV4Response2;
    }
}
