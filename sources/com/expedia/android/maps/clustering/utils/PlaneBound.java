package com.expedia.android.maps.clustering.utils;

import com.expedia.android.maps.BuildConfig;
import com.expedia.p125lx.common.MapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlaneBound.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 '2\u00020\u0001:\u0001'BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nB)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\u000bJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0000J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0000J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\u00142\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006("}, m122960d2 = {"Lcom/expedia/android/maps/clustering/utils/PlaneBound;", "", "minX", "", "maxX", "minY", "maxY", "midX", "midY", "<init>", "(DDDDDD)V", "(DDDD)V", "getMinX", "()D", "getMaxX", "getMinY", "getMaxY", "getMidX", "getMidY", "contains", "", "point", "Lcom/expedia/android/maps/clustering/utils/Point;", "intersects", "searchBounds", "bounds", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PlaneBound {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final double maxX;
    private final double maxY;
    private final double midX;
    private final double midY;
    private final double minX;
    private final double minY;

    /* compiled from: PlaneBound.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/utils/PlaneBound$Companion;", "", "<init>", "()V", "createBoundFromSpan", "Lcom/expedia/android/maps/clustering/utils/PlaneBound;", "point", "Lcom/expedia/android/maps/clustering/utils/Point;", "span", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlaneBound createBoundFromSpan(@NotNull Point point, double span) {
            Intrinsics.checkNotNullParameter(point, "point");
            double d14 = span / 2;
            return new PlaneBound(point.getX() - d14, point.getX() + d14, point.getY() - d14, point.getY() + d14);
        }

        private Companion() {
        }
    }

    public PlaneBound() {
        this(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, 63, null);
    }

    public static /* synthetic */ PlaneBound copy$default(PlaneBound planeBound, double d14, double d15, double d16, double d17, double d18, double d19, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            d14 = planeBound.minX;
        }
        return planeBound.copy(d14, (i14 & 2) != 0 ? planeBound.maxX : d15, (i14 & 4) != 0 ? planeBound.minY : d16, (i14 & 8) != 0 ? planeBound.maxY : d17, (i14 & 16) != 0 ? planeBound.midX : d18, (i14 & 32) != 0 ? planeBound.midY : d19);
    }

    /* renamed from: component1, reason: from getter */
    public final double getMinX() {
        return this.minX;
    }

    /* renamed from: component2, reason: from getter */
    public final double getMaxX() {
        return this.maxX;
    }

    /* renamed from: component3, reason: from getter */
    public final double getMinY() {
        return this.minY;
    }

    /* renamed from: component4, reason: from getter */
    public final double getMaxY() {
        return this.maxY;
    }

    /* renamed from: component5, reason: from getter */
    public final double getMidX() {
        return this.midX;
    }

    /* renamed from: component6, reason: from getter */
    public final double getMidY() {
        return this.midY;
    }

    public final boolean contains(@NotNull Point point) {
        Intrinsics.checkNotNullParameter(point, "point");
        double d14 = this.minX;
        double d15 = this.maxX;
        double x14 = point.getX();
        if (d14 > x14 || x14 > d15) {
            return false;
        }
        double d16 = this.minY;
        double d17 = this.maxY;
        double y14 = point.getY();
        return d16 <= y14 && y14 <= d17;
    }

    @NotNull
    public final PlaneBound copy(double minX, double maxX, double minY, double maxY, double midX, double midY) {
        return new PlaneBound(minX, maxX, minY, maxY, midX, midY);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaneBound)) {
            return false;
        }
        PlaneBound planeBound = (PlaneBound) other;
        return Double.compare(this.minX, planeBound.minX) == 0 && Double.compare(this.maxX, planeBound.maxX) == 0 && Double.compare(this.minY, planeBound.minY) == 0 && Double.compare(this.maxY, planeBound.maxY) == 0 && Double.compare(this.midX, planeBound.midX) == 0 && Double.compare(this.midY, planeBound.midY) == 0;
    }

    public final double getMaxX() {
        return this.maxX;
    }

    public final double getMaxY() {
        return this.maxY;
    }

    public final double getMidX() {
        return this.midX;
    }

    public final double getMidY() {
        return this.midY;
    }

    public final double getMinX() {
        return this.minX;
    }

    public final double getMinY() {
        return this.minY;
    }

    public int hashCode() {
        return (((((((((Double.hashCode(this.minX) * 31) + Double.hashCode(this.maxX)) * 31) + Double.hashCode(this.minY)) * 31) + Double.hashCode(this.maxY)) * 31) + Double.hashCode(this.midX)) * 31) + Double.hashCode(this.midY);
    }

    public final boolean intersects(@NotNull PlaneBound searchBounds) {
        Intrinsics.checkNotNullParameter(searchBounds, "searchBounds");
        return searchBounds.minX < this.maxX && this.minX < searchBounds.maxX && searchBounds.minY < this.maxY && this.minY < searchBounds.maxY;
    }

    @NotNull
    public String toString() {
        return "PlaneBound(minX=" + this.minX + ", maxX=" + this.maxX + ", minY=" + this.minY + ", maxY=" + this.maxY + ", midX=" + this.midX + ", midY=" + this.midY + ")";
    }

    public PlaneBound(double d14, double d15, double d16, double d17, double d18, double d19) {
        this.minX = d14;
        this.maxX = d15;
        this.minY = d16;
        this.maxY = d17;
        this.midX = d18;
        this.midY = d19;
    }

    public final boolean contains(@NotNull PlaneBound bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return bounds.minX >= this.minX && bounds.maxX <= this.maxX && bounds.minY >= this.minY && bounds.maxY <= this.maxY;
    }

    public /* synthetic */ PlaneBound(double d14, double d15, double d16, double d17, double d18, double d19, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 0.0d : d14, (i14 & 2) != 0 ? 0.0d : d15, (i14 & 4) != 0 ? 0.0d : d16, (i14 & 8) != 0 ? 0.0d : d17, (i14 & 16) != 0 ? 0.0d : d18, (i14 & 32) != 0 ? 0.0d : d19);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PlaneBound(double d14, double d15, double d16, double d17) {
        double d18 = 2;
        this(d14, d15, d16, d17, (d14 + d15) / d18, (d16 + d17) / d18);
    }
}
