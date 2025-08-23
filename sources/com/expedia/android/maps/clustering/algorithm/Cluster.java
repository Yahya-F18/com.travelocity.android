package com.expedia.android.maps.clustering.algorithm;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGLatLngKt;
import com.expedia.android.maps.api.MapFeature;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NonHierarchicalDistanceBasedAlgorithm.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003J=\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006#"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/algorithm/Cluster;", "", "position", "Lcom/expedia/android/maps/api/EGLatLng;", "items", "", "Lcom/expedia/android/maps/api/MapFeature;", "clusterID", "", "", "clusterType", "Lcom/expedia/android/maps/api/MapFeature$Type;", "<init>", "(Lcom/expedia/android/maps/api/EGLatLng;Ljava/util/List;Ljava/util/Set;Lcom/expedia/android/maps/api/MapFeature$Type;)V", "mapFeature", "(Lcom/expedia/android/maps/api/MapFeature;)V", "getPosition", "()Lcom/expedia/android/maps/api/EGLatLng;", "getItems", "()Ljava/util/List;", "getClusterID", "()Ljava/util/Set;", "getClusterType", "()Lcom/expedia/android/maps/api/MapFeature$Type;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Cluster {
    public static final int $stable = 8;

    @NotNull
    private final Set<String> clusterID;

    @NotNull
    private final MapFeature.Type clusterType;

    @NotNull
    private final List<MapFeature> items;

    @NotNull
    private final EGLatLng position;

    public Cluster(@NotNull EGLatLng position, @NotNull List<MapFeature> items, @NotNull Set<String> clusterID, @NotNull MapFeature.Type clusterType) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(clusterID, "clusterID");
        Intrinsics.checkNotNullParameter(clusterType, "clusterType");
        this.position = position;
        this.items = items;
        this.clusterID = clusterID;
        this.clusterType = clusterType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cluster copy$default(Cluster cluster, EGLatLng eGLatLng, List list, Set set, MapFeature.Type type, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGLatLng = cluster.position;
        }
        if ((i14 & 2) != 0) {
            list = cluster.items;
        }
        if ((i14 & 4) != 0) {
            set = cluster.clusterID;
        }
        if ((i14 & 8) != 0) {
            type = cluster.clusterType;
        }
        return cluster.copy(eGLatLng, list, set, type);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final EGLatLng getPosition() {
        return this.position;
    }

    @NotNull
    public final List<MapFeature> component2() {
        return this.items;
    }

    @NotNull
    public final Set<String> component3() {
        return this.clusterID;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final MapFeature.Type getClusterType() {
        return this.clusterType;
    }

    @NotNull
    public final Cluster copy(@NotNull EGLatLng position, @NotNull List<MapFeature> items, @NotNull Set<String> clusterID, @NotNull MapFeature.Type clusterType) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(clusterID, "clusterID");
        Intrinsics.checkNotNullParameter(clusterType, "clusterType");
        return new Cluster(position, items, clusterID, clusterType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Cluster)) {
            return false;
        }
        Cluster cluster = (Cluster) other;
        return Intrinsics.m123810e(this.position, cluster.position) && Intrinsics.m123810e(this.items, cluster.items) && Intrinsics.m123810e(this.clusterID, cluster.clusterID) && this.clusterType == cluster.clusterType;
    }

    @NotNull
    public final Set<String> getClusterID() {
        return this.clusterID;
    }

    @NotNull
    public final MapFeature.Type getClusterType() {
        return this.clusterType;
    }

    @NotNull
    public final List<MapFeature> getItems() {
        return this.items;
    }

    @NotNull
    public final EGLatLng getPosition() {
        return this.position;
    }

    public int hashCode() {
        return (((((this.position.hashCode() * 31) + this.items.hashCode()) * 31) + this.clusterID.hashCode()) * 31) + this.clusterType.hashCode();
    }

    @NotNull
    public String toString() {
        return "Cluster(position=" + this.position + ", items=" + this.items + ", clusterID=" + this.clusterID + ", clusterType=" + this.clusterType + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Cluster(@NotNull MapFeature mapFeature) {
        this(EGLatLngKt.orNullIsland(mapFeature.getLatLng()), new ArrayList(), mapFeature.getConfiguration$com_expedia_android_maps().getMarkerConfiguration().getClusterID(), mapFeature.getType());
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
    }
}
