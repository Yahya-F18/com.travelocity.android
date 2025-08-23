package z22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatMapData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u001c"}, m122960d2 = {"Lz22/j0;", "", "Lz22/k0;", "wingDetails", "", "rowsCount", "columnsCount", "exitsCount", "aislesCount", "<init>", "(Lz22/k0;IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lz22/k0;", "e", "()Lz22/k0;", "b", "I", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z22.j0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SeatMapCabinDetails {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final SeatMapCabinWingDetails wingDetails;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int rowsCount;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int columnsCount;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int exitsCount;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int aislesCount;

    public SeatMapCabinDetails(SeatMapCabinWingDetails seatMapCabinWingDetails, int i14, int i15, int i16, int i17) {
        this.wingDetails = seatMapCabinWingDetails;
        this.rowsCount = i14;
        this.columnsCount = i15;
        this.exitsCount = i16;
        this.aislesCount = i17;
    }

    /* renamed from: a, reason: from getter */
    public final int getAislesCount() {
        return this.aislesCount;
    }

    /* renamed from: b, reason: from getter */
    public final int getColumnsCount() {
        return this.columnsCount;
    }

    /* renamed from: c, reason: from getter */
    public final int getExitsCount() {
        return this.exitsCount;
    }

    /* renamed from: d, reason: from getter */
    public final int getRowsCount() {
        return this.rowsCount;
    }

    /* renamed from: e, reason: from getter */
    public final SeatMapCabinWingDetails getWingDetails() {
        return this.wingDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatMapCabinDetails)) {
            return false;
        }
        SeatMapCabinDetails seatMapCabinDetails = (SeatMapCabinDetails) other;
        return Intrinsics.m123810e(this.wingDetails, seatMapCabinDetails.wingDetails) && this.rowsCount == seatMapCabinDetails.rowsCount && this.columnsCount == seatMapCabinDetails.columnsCount && this.exitsCount == seatMapCabinDetails.exitsCount && this.aislesCount == seatMapCabinDetails.aislesCount;
    }

    public int hashCode() {
        SeatMapCabinWingDetails seatMapCabinWingDetails = this.wingDetails;
        return ((((((((seatMapCabinWingDetails == null ? 0 : seatMapCabinWingDetails.hashCode()) * 31) + Integer.hashCode(this.rowsCount)) * 31) + Integer.hashCode(this.columnsCount)) * 31) + Integer.hashCode(this.exitsCount)) * 31) + Integer.hashCode(this.aislesCount);
    }

    @NotNull
    public String toString() {
        return "SeatMapCabinDetails(wingDetails=" + this.wingDetails + ", rowsCount=" + this.rowsCount + ", columnsCount=" + this.columnsCount + ", exitsCount=" + this.exitsCount + ", aislesCount=" + this.aislesCount + ")";
    }
}
