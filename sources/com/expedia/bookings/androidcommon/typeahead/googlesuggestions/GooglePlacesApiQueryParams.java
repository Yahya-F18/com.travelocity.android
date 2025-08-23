package com.expedia.bookings.androidcommon.typeahead.googlesuggestions;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GooglePlacesApiQueryParams.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "", "apiKey", "", "token", "Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;", "origin", "Lcom/google/android/gms/maps/model/LatLng;", "radius", "<init>", "(Ljava/lang/String;Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;Lcom/google/android/gms/maps/model/LatLng;Ljava/lang/String;)V", "getApiKey", "()Ljava/lang/String;", "getToken", "()Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;", "setToken", "(Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;)V", "getOrigin", "()Lcom/google/android/gms/maps/model/LatLng;", "setOrigin", "(Lcom/google/android/gms/maps/model/LatLng;)V", "getRadius", "setRadius", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class GooglePlacesApiQueryParams {
    public static final int $stable = 8;

    @NotNull
    private final String apiKey;
    private LatLng origin;
    private String radius;

    @NotNull
    private AutocompleteSessionToken token;

    public GooglePlacesApiQueryParams(@NotNull String apiKey, @NotNull AutocompleteSessionToken token, LatLng latLng, String str) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(token, "token");
        this.apiKey = apiKey;
        this.token = token;
        this.origin = latLng;
        this.radius = str;
    }

    public static /* synthetic */ GooglePlacesApiQueryParams copy$default(GooglePlacesApiQueryParams googlePlacesApiQueryParams, String str, AutocompleteSessionToken autocompleteSessionToken, LatLng latLng, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = googlePlacesApiQueryParams.apiKey;
        }
        if ((i14 & 2) != 0) {
            autocompleteSessionToken = googlePlacesApiQueryParams.token;
        }
        if ((i14 & 4) != 0) {
            latLng = googlePlacesApiQueryParams.origin;
        }
        if ((i14 & 8) != 0) {
            str2 = googlePlacesApiQueryParams.radius;
        }
        return googlePlacesApiQueryParams.copy(str, autocompleteSessionToken, latLng, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final AutocompleteSessionToken getToken() {
        return this.token;
    }

    /* renamed from: component3, reason: from getter */
    public final LatLng getOrigin() {
        return this.origin;
    }

    /* renamed from: component4, reason: from getter */
    public final String getRadius() {
        return this.radius;
    }

    @NotNull
    public final GooglePlacesApiQueryParams copy(@NotNull String apiKey, @NotNull AutocompleteSessionToken token, LatLng origin, String radius) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(token, "token");
        return new GooglePlacesApiQueryParams(apiKey, token, origin, radius);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GooglePlacesApiQueryParams)) {
            return false;
        }
        GooglePlacesApiQueryParams googlePlacesApiQueryParams = (GooglePlacesApiQueryParams) other;
        return Intrinsics.m123810e(this.apiKey, googlePlacesApiQueryParams.apiKey) && Intrinsics.m123810e(this.token, googlePlacesApiQueryParams.token) && Intrinsics.m123810e(this.origin, googlePlacesApiQueryParams.origin) && Intrinsics.m123810e(this.radius, googlePlacesApiQueryParams.radius);
    }

    @NotNull
    public final String getApiKey() {
        return this.apiKey;
    }

    public final LatLng getOrigin() {
        return this.origin;
    }

    public final String getRadius() {
        return this.radius;
    }

    @NotNull
    public final AutocompleteSessionToken getToken() {
        return this.token;
    }

    public int hashCode() {
        int iHashCode = ((this.apiKey.hashCode() * 31) + this.token.hashCode()) * 31;
        LatLng latLng = this.origin;
        int iHashCode2 = (iHashCode + (latLng == null ? 0 : latLng.hashCode())) * 31;
        String str = this.radius;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final void setOrigin(LatLng latLng) {
        this.origin = latLng;
    }

    public final void setRadius(String str) {
        this.radius = str;
    }

    public final void setToken(@NotNull AutocompleteSessionToken autocompleteSessionToken) {
        Intrinsics.checkNotNullParameter(autocompleteSessionToken, "<set-?>");
        this.token = autocompleteSessionToken;
    }

    @NotNull
    public String toString() {
        return "GooglePlacesApiQueryParams(apiKey=" + this.apiKey + ", token=" + this.token + ", origin=" + this.origin + ", radius=" + this.radius + ")";
    }
}
