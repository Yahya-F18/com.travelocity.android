package com.expedia.android.maps.clustering.algorithm;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.clustering.utils.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NonHierarchicalDistanceBasedAlgorithm.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/algorithm/QuadItem;", "", "mapFeature", "Lcom/expedia/android/maps/api/MapFeature;", "point", "Lcom/expedia/android/maps/clustering/utils/Point;", "<init>", "(Lcom/expedia/android/maps/api/MapFeature;Lcom/expedia/android/maps/clustering/utils/Point;)V", "getMapFeature", "()Lcom/expedia/android/maps/api/MapFeature;", "getPoint", "()Lcom/expedia/android/maps/clustering/utils/Point;", "hashCode", "", "equals", "", "other", "component1", "component2", "copy", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class QuadItem {
    public static final int $stable = 8;

    @NotNull
    private final MapFeature mapFeature;

    @NotNull
    private final Point point;

    public QuadItem(@NotNull MapFeature mapFeature, @NotNull Point point) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        Intrinsics.checkNotNullParameter(point, "point");
        this.mapFeature = mapFeature;
        this.point = point;
    }

    public static /* synthetic */ QuadItem copy$default(QuadItem quadItem, MapFeature mapFeature, Point point, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            mapFeature = quadItem.mapFeature;
        }
        if ((i14 & 2) != 0) {
            point = quadItem.point;
        }
        return quadItem.copy(mapFeature, point);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final MapFeature getMapFeature() {
        return this.mapFeature;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Point getPoint() {
        return this.point;
    }

    @NotNull
    public final QuadItem copy(@NotNull MapFeature mapFeature, @NotNull Point point) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        Intrinsics.checkNotNullParameter(point, "point");
        return new QuadItem(mapFeature, point);
    }

    public boolean equals(Object other) {
        if (other instanceof QuadItem) {
            return Intrinsics.m123810e(((QuadItem) other).mapFeature.getId(), this.mapFeature.getId());
        }
        return false;
    }

    @NotNull
    public final MapFeature getMapFeature() {
        return this.mapFeature;
    }

    @NotNull
    public final Point getPoint() {
        return this.point;
    }

    public int hashCode() {
        return this.mapFeature.getId().hashCode();
    }

    @NotNull
    public String toString() {
        return "QuadItem(mapFeature=" + this.mapFeature + ", point=" + this.point + ")";
    }
}
