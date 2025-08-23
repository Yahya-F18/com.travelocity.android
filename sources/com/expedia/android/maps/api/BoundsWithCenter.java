package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Bounds.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/android/maps/api/BoundsWithCenter;", "", "bounds", "Lcom/expedia/android/maps/api/Bounds;", "center", "Lcom/expedia/android/maps/api/EGLatLng;", "<init>", "(Lcom/expedia/android/maps/api/Bounds;Lcom/expedia/android/maps/api/EGLatLng;)V", "getBounds", "()Lcom/expedia/android/maps/api/Bounds;", "getCenter", "()Lcom/expedia/android/maps/api/EGLatLng;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BoundsWithCenter {
    public static final int $stable = 0;

    @NotNull
    private final Bounds bounds;

    @NotNull
    private final EGLatLng center;

    public BoundsWithCenter(@NotNull Bounds bounds, @NotNull EGLatLng center) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(center, "center");
        this.bounds = bounds;
        this.center = center;
    }

    public static /* synthetic */ BoundsWithCenter copy$default(BoundsWithCenter boundsWithCenter, Bounds bounds, EGLatLng eGLatLng, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bounds = boundsWithCenter.bounds;
        }
        if ((i14 & 2) != 0) {
            eGLatLng = boundsWithCenter.center;
        }
        return boundsWithCenter.copy(bounds, eGLatLng);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Bounds getBounds() {
        return this.bounds;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final EGLatLng getCenter() {
        return this.center;
    }

    @NotNull
    public final BoundsWithCenter copy(@NotNull Bounds bounds, @NotNull EGLatLng center) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(center, "center");
        return new BoundsWithCenter(bounds, center);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoundsWithCenter)) {
            return false;
        }
        BoundsWithCenter boundsWithCenter = (BoundsWithCenter) other;
        return Intrinsics.m123810e(this.bounds, boundsWithCenter.bounds) && Intrinsics.m123810e(this.center, boundsWithCenter.center);
    }

    @NotNull
    public final Bounds getBounds() {
        return this.bounds;
    }

    @NotNull
    public final EGLatLng getCenter() {
        return this.center;
    }

    public int hashCode() {
        return (this.bounds.hashCode() * 31) + this.center.hashCode();
    }

    @NotNull
    public String toString() {
        return "BoundsWithCenter(bounds=" + this.bounds + ", center=" + this.center + ")";
    }
}
