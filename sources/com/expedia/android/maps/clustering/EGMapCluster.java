package com.expedia.android.maps.clustering;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.DefaultMarkerConfiguration;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.configuration.EGMapClusteringConfiguration;
import com.expedia.android.maps.clustering.algorithm.Cluster;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapCluster.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012B\u0019\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0011\u0010\u0017B=\b\u0010\u0012\u0006\u0010\u0018\u001a\u00020\b\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u001aJ\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u0015\u00104\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000eHÆ\u0003J\t\u00105\u001a\u00020\u0010HÆ\u0003Jg\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R&\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006="}, m122960d2 = {"Lcom/expedia/android/maps/clustering/EGMapCluster;", "", "id", "", "mapFeatures", "", "Lcom/expedia/android/maps/api/MapFeature;", "center", "Lcom/expedia/android/maps/api/EGLatLng;", "zIndex", "", "clusterID", "", "markerAnchor", "Lkotlin/Pair;", "type", "Lcom/expedia/android/maps/api/MapFeature$Type;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/android/maps/api/EGLatLng;FLjava/util/Set;Lkotlin/Pair;Lcom/expedia/android/maps/api/MapFeature$Type;)V", "cluster", "Lcom/expedia/android/maps/clustering/algorithm/Cluster;", "configuration", "Lcom/expedia/android/maps/api/configuration/EGMapClusteringConfiguration;", "(Lcom/expedia/android/maps/clustering/algorithm/Cluster;Lcom/expedia/android/maps/api/configuration/EGMapClusteringConfiguration;)V", "position", "items", "(Lcom/expedia/android/maps/api/EGLatLng;Ljava/util/List;Ljava/util/Set;Lcom/expedia/android/maps/api/configuration/EGMapClusteringConfiguration;Lcom/expedia/android/maps/api/MapFeature$Type;)V", "getId", "()Ljava/lang/String;", "getMapFeatures", "()Ljava/util/List;", "getCenter", "()Lcom/expedia/android/maps/api/EGLatLng;", "getZIndex", "()F", "setZIndex", "(F)V", "getClusterID", "()Ljava/util/Set;", "getMarkerAnchor", "()Lkotlin/Pair;", "setMarkerAnchor", "(Lkotlin/Pair;)V", "getType", "()Lcom/expedia/android/maps/api/MapFeature$Type;", "setType", "(Lcom/expedia/android/maps/api/MapFeature$Type;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EGMapCluster {
    public static final int $stable = 8;

    @NotNull
    private final EGLatLng center;

    @NotNull
    private final Set<String> clusterID;

    @NotNull
    private final String id;

    @NotNull
    private final List<MapFeature> mapFeatures;

    @NotNull
    private Pair<Float, Float> markerAnchor;

    @NotNull
    private MapFeature.Type type;
    private float zIndex;

    public EGMapCluster(@NotNull String id4, @NotNull List<MapFeature> mapFeatures, @NotNull EGLatLng center, float f14, @NotNull Set<String> clusterID, @NotNull Pair<Float, Float> markerAnchor, @NotNull MapFeature.Type type) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(mapFeatures, "mapFeatures");
        Intrinsics.checkNotNullParameter(center, "center");
        Intrinsics.checkNotNullParameter(clusterID, "clusterID");
        Intrinsics.checkNotNullParameter(markerAnchor, "markerAnchor");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id4;
        this.mapFeatures = mapFeatures;
        this.center = center;
        this.zIndex = f14;
        this.clusterID = clusterID;
        this.markerAnchor = markerAnchor;
        this.type = type;
    }

    public static /* synthetic */ EGMapCluster copy$default(EGMapCluster eGMapCluster, String str, List list, EGLatLng eGLatLng, float f14, Set set, Pair pair, MapFeature.Type type, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = eGMapCluster.id;
        }
        if ((i14 & 2) != 0) {
            list = eGMapCluster.mapFeatures;
        }
        if ((i14 & 4) != 0) {
            eGLatLng = eGMapCluster.center;
        }
        if ((i14 & 8) != 0) {
            f14 = eGMapCluster.zIndex;
        }
        if ((i14 & 16) != 0) {
            set = eGMapCluster.clusterID;
        }
        if ((i14 & 32) != 0) {
            pair = eGMapCluster.markerAnchor;
        }
        if ((i14 & 64) != 0) {
            type = eGMapCluster.type;
        }
        Pair pair2 = pair;
        MapFeature.Type type2 = type;
        Set set2 = set;
        EGLatLng eGLatLng2 = eGLatLng;
        return eGMapCluster.copy(str, list, eGLatLng2, f14, set2, pair2, type2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<MapFeature> component2() {
        return this.mapFeatures;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final EGLatLng getCenter() {
        return this.center;
    }

    /* renamed from: component4, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    @NotNull
    public final Set<String> component5() {
        return this.clusterID;
    }

    @NotNull
    public final Pair<Float, Float> component6() {
        return this.markerAnchor;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final MapFeature.Type getType() {
        return this.type;
    }

    @NotNull
    public final EGMapCluster copy(@NotNull String id4, @NotNull List<MapFeature> mapFeatures, @NotNull EGLatLng center, float zIndex, @NotNull Set<String> clusterID, @NotNull Pair<Float, Float> markerAnchor, @NotNull MapFeature.Type type) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(mapFeatures, "mapFeatures");
        Intrinsics.checkNotNullParameter(center, "center");
        Intrinsics.checkNotNullParameter(clusterID, "clusterID");
        Intrinsics.checkNotNullParameter(markerAnchor, "markerAnchor");
        Intrinsics.checkNotNullParameter(type, "type");
        return new EGMapCluster(id4, mapFeatures, center, zIndex, clusterID, markerAnchor, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGMapCluster)) {
            return false;
        }
        EGMapCluster eGMapCluster = (EGMapCluster) other;
        return Intrinsics.m123810e(this.id, eGMapCluster.id) && Intrinsics.m123810e(this.mapFeatures, eGMapCluster.mapFeatures) && Intrinsics.m123810e(this.center, eGMapCluster.center) && Float.compare(this.zIndex, eGMapCluster.zIndex) == 0 && Intrinsics.m123810e(this.clusterID, eGMapCluster.clusterID) && Intrinsics.m123810e(this.markerAnchor, eGMapCluster.markerAnchor) && this.type == eGMapCluster.type;
    }

    @NotNull
    public final EGLatLng getCenter() {
        return this.center;
    }

    @NotNull
    public final Set<String> getClusterID() {
        return this.clusterID;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<MapFeature> getMapFeatures() {
        return this.mapFeatures;
    }

    @NotNull
    public final Pair<Float, Float> getMarkerAnchor() {
        return this.markerAnchor;
    }

    @NotNull
    public final MapFeature.Type getType() {
        return this.type;
    }

    public final float getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.mapFeatures.hashCode()) * 31) + this.center.hashCode()) * 31) + Float.hashCode(this.zIndex)) * 31) + this.clusterID.hashCode()) * 31) + this.markerAnchor.hashCode()) * 31) + this.type.hashCode();
    }

    public final void setMarkerAnchor(@NotNull Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.markerAnchor = pair;
    }

    public final void setType(@NotNull MapFeature.Type type) {
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.type = type;
    }

    public final void setZIndex(float f14) {
        this.zIndex = f14;
    }

    @NotNull
    public String toString() {
        return "EGMapCluster(id=" + this.id + ", mapFeatures=" + this.mapFeatures + ", center=" + this.center + ", zIndex=" + this.zIndex + ", clusterID=" + this.clusterID + ", markerAnchor=" + this.markerAnchor + ", type=" + this.type + ")";
    }

    public /* synthetic */ EGMapCluster(String str, List list, EGLatLng eGLatLng, float f14, Set set, Pair pair, MapFeature.Type type, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? UUID.randomUUID().toString() : str, list, eGLatLng, f14, set, pair, type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EGMapCluster(@NotNull Cluster cluster, @NotNull EGMapClusteringConfiguration configuration) {
        this(cluster.getPosition(), cluster.getItems(), cluster.getClusterID(), configuration, cluster.getClusterType());
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EGMapCluster(@NotNull EGLatLng position, @NotNull List<MapFeature> items, @NotNull Set<String> clusterID, @NotNull EGMapClusteringConfiguration configuration, @NotNull MapFeature.Type type) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(clusterID, "clusterID");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(type, "type");
        float zIndex = configuration.getZIndex();
        Pair<Float, Float> markerAnchor = configuration.getMarkerAnchor();
        this(null, items, position, zIndex, clusterID, markerAnchor == null ? DefaultMarkerConfiguration.INSTANCE.getMarkerAnchor() : markerAnchor, type, 1, null);
    }
}
