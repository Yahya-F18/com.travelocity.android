package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class RouteModifiers implements Parcelable {

    /* compiled from: com.google.android.libraries.places:places@@4.1.0 */
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract RouteModifiers build();

        public abstract boolean isFerryAvoided();

        public abstract boolean isHighwayAvoided();

        public abstract boolean isIndoorAvoided();

        public abstract boolean isTollAvoided();

        @RecentlyNonNull
        public abstract Builder setFerryAvoided(boolean z14);

        @RecentlyNonNull
        public abstract Builder setHighwayAvoided(boolean z14);

        @RecentlyNonNull
        public abstract Builder setIndoorAvoided(boolean z14);

        @RecentlyNonNull
        public abstract Builder setTollAvoided(boolean z14);
    }

    @RecentlyNonNull
    public static Builder builder() {
        zzaz zzazVar = new zzaz();
        zzazVar.setTollAvoided(false);
        zzazVar.setHighwayAvoided(false);
        zzazVar.setFerryAvoided(false);
        zzazVar.setIndoorAvoided(false);
        return zzazVar;
    }

    public abstract boolean isFerryAvoided();

    public abstract boolean isHighwayAvoided();

    public abstract boolean isIndoorAvoided();

    public abstract boolean isTollAvoided();
}
