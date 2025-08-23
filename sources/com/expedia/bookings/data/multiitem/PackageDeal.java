package com.expedia.bookings.data.multiitem;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageDeal.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\tHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/PackageDeal;", "", "markers", "", "Lcom/expedia/bookings/data/multiitem/Marker;", "savingsPercentage", "", "savingsAmount", "rank", "", "<init>", "(Ljava/util/List;DDI)V", "getMarkers", "()Ljava/util/List;", "getSavingsPercentage", "()D", "getSavingsAmount", "getRank", "()I", "getDeal", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PackageDeal {

    @NotNull
    private final List<Marker> markers;
    private final int rank;
    private final double savingsAmount;
    private final double savingsPercentage;

    public PackageDeal(@NotNull List<Marker> markers, double d14, double d15, int i14) {
        Intrinsics.checkNotNullParameter(markers, "markers");
        this.markers = markers;
        this.savingsPercentage = d14;
        this.savingsAmount = d15;
        this.rank = i14;
    }

    public static /* synthetic */ PackageDeal copy$default(PackageDeal packageDeal, List list, double d14, double d15, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            list = packageDeal.markers;
        }
        if ((i15 & 2) != 0) {
            d14 = packageDeal.savingsPercentage;
        }
        if ((i15 & 4) != 0) {
            d15 = packageDeal.savingsAmount;
        }
        if ((i15 & 8) != 0) {
            i14 = packageDeal.rank;
        }
        int i16 = i14;
        return packageDeal.copy(list, d14, d15, i16);
    }

    @NotNull
    public final List<Marker> component1() {
        return this.markers;
    }

    /* renamed from: component2, reason: from getter */
    public final double getSavingsPercentage() {
        return this.savingsPercentage;
    }

    /* renamed from: component3, reason: from getter */
    public final double getSavingsAmount() {
        return this.savingsAmount;
    }

    /* renamed from: component4, reason: from getter */
    public final int getRank() {
        return this.rank;
    }

    @NotNull
    public final PackageDeal copy(@NotNull List<Marker> markers, double savingsPercentage, double savingsAmount, int rank) {
        Intrinsics.checkNotNullParameter(markers, "markers");
        return new PackageDeal(markers, savingsPercentage, savingsAmount, rank);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageDeal)) {
            return false;
        }
        PackageDeal packageDeal = (PackageDeal) other;
        return Intrinsics.m123810e(this.markers, packageDeal.markers) && Double.compare(this.savingsPercentage, packageDeal.savingsPercentage) == 0 && Double.compare(this.savingsAmount, packageDeal.savingsAmount) == 0 && this.rank == packageDeal.rank;
    }

    public final Marker getDeal() {
        if (this.rank < 0) {
            return null;
        }
        return (Marker) CollectionsKt.firstOrNull(this.markers);
    }

    @NotNull
    public final List<Marker> getMarkers() {
        return this.markers;
    }

    public final int getRank() {
        return this.rank;
    }

    public final double getSavingsAmount() {
        return this.savingsAmount;
    }

    public final double getSavingsPercentage() {
        return this.savingsPercentage;
    }

    public int hashCode() {
        return (((((this.markers.hashCode() * 31) + Double.hashCode(this.savingsPercentage)) * 31) + Double.hashCode(this.savingsAmount)) * 31) + Integer.hashCode(this.rank);
    }

    @NotNull
    public String toString() {
        return "PackageDeal(markers=" + this.markers + ", savingsPercentage=" + this.savingsPercentage + ", savingsAmount=" + this.savingsAmount + ", rank=" + this.rank + ")";
    }
}
