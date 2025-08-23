package com.expedia.android.maps.clustering;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGLatLng;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClusteredMarker.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/ClusteredMarker;", "", "clusterID", "", "location", "Lcom/expedia/android/maps/api/EGLatLng;", "<init>", "(ILcom/expedia/android/maps/api/EGLatLng;)V", "getClusterID", "()I", "getLocation", "()Lcom/expedia/android/maps/api/EGLatLng;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ClusteredMarker {
    public static final int $stable = 0;
    private final int clusterID;

    @NotNull
    private final EGLatLng location;

    public ClusteredMarker(int i14, @NotNull EGLatLng location) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.clusterID = i14;
        this.location = location;
    }

    public static /* synthetic */ ClusteredMarker copy$default(ClusteredMarker clusteredMarker, int i14, EGLatLng eGLatLng, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = clusteredMarker.clusterID;
        }
        if ((i15 & 2) != 0) {
            eGLatLng = clusteredMarker.location;
        }
        return clusteredMarker.copy(i14, eGLatLng);
    }

    /* renamed from: component1, reason: from getter */
    public final int getClusterID() {
        return this.clusterID;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final EGLatLng getLocation() {
        return this.location;
    }

    @NotNull
    public final ClusteredMarker copy(int clusterID, @NotNull EGLatLng location) {
        Intrinsics.checkNotNullParameter(location, "location");
        return new ClusteredMarker(clusterID, location);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClusteredMarker)) {
            return false;
        }
        ClusteredMarker clusteredMarker = (ClusteredMarker) other;
        return this.clusterID == clusteredMarker.clusterID && Intrinsics.m123810e(this.location, clusteredMarker.location);
    }

    public final int getClusterID() {
        return this.clusterID;
    }

    @NotNull
    public final EGLatLng getLocation() {
        return this.location;
    }

    public int hashCode() {
        return (Integer.hashCode(this.clusterID) * 31) + this.location.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClusteredMarker(clusterID=" + this.clusterID + ", location=" + this.location + ")";
    }
}
