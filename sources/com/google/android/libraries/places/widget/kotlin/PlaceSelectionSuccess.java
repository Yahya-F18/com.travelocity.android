package com.google.android.libraries.places.widget.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.Place;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/google/android/libraries/places/widget/kotlin/PlaceSelectionSuccess;", "Lcom/google/android/libraries/places/widget/kotlin/PlaceSelectionResult;", "place", "Lcom/google/android/libraries/places/api/model/Place;", "<init>", "(Lcom/google/android/libraries/places/api/model/Place;)V", "getPlace", "()Lcom/google/android/libraries/places/api/model/Place;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "java.com.google.android.libraries.places.widget.kotlin_kotlin_3p"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class PlaceSelectionSuccess extends PlaceSelectionResult {

    /* renamed from: zza, reason: from toString */
    @NotNull
    private final Place place;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaceSelectionSuccess(@RecentlyNonNull Place place) {
        super(null);
        Intrinsics.checkNotNullParameter(place, "place");
        this.place = place;
    }

    @RecentlyNonNull
    public static /* synthetic */ PlaceSelectionSuccess copy$default(@RecentlyNonNull PlaceSelectionSuccess placeSelectionSuccess, @RecentlyNonNull Place place, int i14, @RecentlyNonNull Object obj) {
        if ((i14 & 1) != 0) {
            place = placeSelectionSuccess.place;
        }
        return placeSelectionSuccess.copy(place);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Place getPlace() {
        return this.place;
    }

    @NotNull
    public final PlaceSelectionSuccess copy(@RecentlyNonNull Place place) {
        Intrinsics.checkNotNullParameter(place, "place");
        return new PlaceSelectionSuccess(place);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PlaceSelectionSuccess) && Intrinsics.m123810e(this.place, ((PlaceSelectionSuccess) other).place);
    }

    @NotNull
    public final Place getPlace() {
        return this.place;
    }

    public int hashCode() {
        return this.place.hashCode();
    }

    @NotNull
    public String toString() {
        Place place = this.place;
        StringBuilder sb4 = new StringBuilder(String.valueOf(place).length() + 29);
        sb4.append("PlaceSelectionSuccess(place=");
        sb4.append(place);
        sb4.append(")");
        return sb4.toString();
    }
}
