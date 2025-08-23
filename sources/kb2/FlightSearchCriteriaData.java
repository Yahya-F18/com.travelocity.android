package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lkb2/n;", "", "Lkb2/y;", "primary", "Lkb2/d0;", "secondary", "<init>", "(Lkb2/y;Lkb2/d0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkb2/y;", "()Lkb2/y;", "b", "Lkb2/d0;", "()Lkb2/d0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.n, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightSearchCriteriaData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrimaryFlightCriteriaData primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ShoppingSearchCriteria secondary;

    public FlightSearchCriteriaData(@NotNull PrimaryFlightCriteriaData primary, ShoppingSearchCriteria shoppingSearchCriteria) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        this.primary = primary;
        this.secondary = shoppingSearchCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final PrimaryFlightCriteriaData getPrimary() {
        return this.primary;
    }

    /* renamed from: b, reason: from getter */
    public final ShoppingSearchCriteria getSecondary() {
        return this.secondary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSearchCriteriaData)) {
            return false;
        }
        FlightSearchCriteriaData flightSearchCriteriaData = (FlightSearchCriteriaData) other;
        return Intrinsics.m123810e(this.primary, flightSearchCriteriaData.primary) && Intrinsics.m123810e(this.secondary, flightSearchCriteriaData.secondary);
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        ShoppingSearchCriteria shoppingSearchCriteria = this.secondary;
        return iHashCode + (shoppingSearchCriteria == null ? 0 : shoppingSearchCriteria.hashCode());
    }

    @NotNull
    public String toString() {
        return "FlightSearchCriteriaData(primary=" + this.primary + ", secondary=" + this.secondary + ")";
    }

    public /* synthetic */ FlightSearchCriteriaData(PrimaryFlightCriteriaData primaryFlightCriteriaData, ShoppingSearchCriteria shoppingSearchCriteria, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(primaryFlightCriteriaData, (i14 & 2) != 0 ? null : shoppingSearchCriteria);
    }
}
