package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import com.expedia.destination.navigation.ScreenKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGPointOfInterest.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/android/maps/api/EGPointOfInterest;", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "", "name", "latLng", "Lcom/expedia/android/maps/api/EGLatLng;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/android/maps/api/EGLatLng;)V", "getPlaceId", "()Ljava/lang/String;", "getName", "getLatLng", "()Lcom/expedia/android/maps/api/EGLatLng;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EGPointOfInterest {
    public static final int $stable = 0;

    @NotNull
    private final EGLatLng latLng;

    @NotNull
    private final String name;

    @NotNull
    private final String placeId;

    public EGPointOfInterest(@NotNull String placeId, @NotNull String name, @NotNull EGLatLng latLng) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        this.placeId = placeId;
        this.name = name;
        this.latLng = latLng;
    }

    public static /* synthetic */ EGPointOfInterest copy$default(EGPointOfInterest eGPointOfInterest, String str, String str2, EGLatLng eGLatLng, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = eGPointOfInterest.placeId;
        }
        if ((i14 & 2) != 0) {
            str2 = eGPointOfInterest.name;
        }
        if ((i14 & 4) != 0) {
            eGLatLng = eGPointOfInterest.latLng;
        }
        return eGPointOfInterest.copy(str, str2, eGLatLng);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final EGLatLng getLatLng() {
        return this.latLng;
    }

    @NotNull
    public final EGPointOfInterest copy(@NotNull String placeId, @NotNull String name, @NotNull EGLatLng latLng) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        return new EGPointOfInterest(placeId, name, latLng);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGPointOfInterest)) {
            return false;
        }
        EGPointOfInterest eGPointOfInterest = (EGPointOfInterest) other;
        return Intrinsics.m123810e(this.placeId, eGPointOfInterest.placeId) && Intrinsics.m123810e(this.name, eGPointOfInterest.name) && Intrinsics.m123810e(this.latLng, eGPointOfInterest.latLng);
    }

    @NotNull
    public final EGLatLng getLatLng() {
        return this.latLng;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPlaceId() {
        return this.placeId;
    }

    public int hashCode() {
        return (((this.placeId.hashCode() * 31) + this.name.hashCode()) * 31) + this.latLng.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGPointOfInterest(placeId=" + this.placeId + ", name=" + this.name + ", latLng=" + this.latLng + ")";
    }
}
