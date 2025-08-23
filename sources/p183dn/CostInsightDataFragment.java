package p183dn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CostInsightDataFragment.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m122960d2 = {"Ldn/j1;", "Lma/m0;", "", "avgCost", "maxCost", "minCost", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/Double;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Double;", "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.j1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CostInsightDataFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Double avgCost;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Double maxCost;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Double minCost;

    public CostInsightDataFragment(Double d14, Double d15, Double d16) {
        this.avgCost = d14;
        this.maxCost = d15;
        this.minCost = d16;
    }

    /* renamed from: a, reason: from getter */
    public final Double getAvgCost() {
        return this.avgCost;
    }

    /* renamed from: b, reason: from getter */
    public final Double getMaxCost() {
        return this.maxCost;
    }

    /* renamed from: c, reason: from getter */
    public final Double getMinCost() {
        return this.minCost;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CostInsightDataFragment)) {
            return false;
        }
        CostInsightDataFragment costInsightDataFragment = (CostInsightDataFragment) other;
        return Intrinsics.m123810e(this.avgCost, costInsightDataFragment.avgCost) && Intrinsics.m123810e(this.maxCost, costInsightDataFragment.maxCost) && Intrinsics.m123810e(this.minCost, costInsightDataFragment.minCost);
    }

    public int hashCode() {
        Double d14 = this.avgCost;
        int iHashCode = (d14 == null ? 0 : d14.hashCode()) * 31;
        Double d15 = this.maxCost;
        int iHashCode2 = (iHashCode + (d15 == null ? 0 : d15.hashCode())) * 31;
        Double d16 = this.minCost;
        return iHashCode2 + (d16 != null ? d16.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CostInsightDataFragment(avgCost=" + this.avgCost + ", maxCost=" + this.maxCost + ", minCost=" + this.minCost + ")";
    }
}
