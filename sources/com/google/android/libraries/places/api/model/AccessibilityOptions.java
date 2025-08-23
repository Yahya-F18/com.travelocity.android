package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.Place;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class AccessibilityOptions implements Parcelable {

    /* compiled from: com.google.android.libraries.places:places@@4.1.0 */
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract AccessibilityOptions build();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getWheelchairAccessibleEntrance();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getWheelchairAccessibleParking();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getWheelchairAccessibleRestroom();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getWheelchairAccessibleSeating();

        @RecentlyNonNull
        public abstract Builder setWheelchairAccessibleEntrance(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setWheelchairAccessibleParking(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setWheelchairAccessibleRestroom(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setWheelchairAccessibleSeating(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);
    }

    @RecentlyNonNull
    public static Builder builder() {
        zza zzaVar = new zza();
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = Place.BooleanPlaceAttributeValue.UNKNOWN;
        zzaVar.setWheelchairAccessibleEntrance(booleanPlaceAttributeValue);
        zzaVar.setWheelchairAccessibleRestroom(booleanPlaceAttributeValue);
        zzaVar.setWheelchairAccessibleParking(booleanPlaceAttributeValue);
        zzaVar.setWheelchairAccessibleSeating(booleanPlaceAttributeValue);
        return zzaVar;
    }

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getWheelchairAccessibleEntrance();

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getWheelchairAccessibleParking();

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getWheelchairAccessibleRestroom();

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getWheelchairAccessibleSeating();
}
