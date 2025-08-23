package z22;

import as.FlightsJourneySeatContentFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatMapData.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0018\u0010\"R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001c\u0010\u001fR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b \u0010\u001f¨\u0006#"}, m122960d2 = {"Lz22/t0;", "", "", "legIdentifierKey", "", "Lz22/u0;", "seatMapRows", "Lz22/j0;", "cabinDimensionDetails", "Las/j1$c;", "displayAnalyticsList", "Las/j1$d;", "egcsDisplayAnalyticList", "<init>", "(Ljava/lang/Integer;Ljava/util/List;Lz22/j0;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "b", "Ljava/util/List;", "e", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lz22/j0;", "()Lz22/j0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z22.t0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SeatMapResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Integer legIdentifierKey;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SeatMapRow> seatMapRows;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final SeatMapCabinDetails cabinDimensionDetails;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneySeatContentFragment.DisplayAnalytic> displayAnalyticsList;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneySeatContentFragment.EgcsDisplayAnalytic> egcsDisplayAnalyticList;

    public SeatMapResult(Integer num, @NotNull List<SeatMapRow> seatMapRows, @NotNull SeatMapCabinDetails cabinDimensionDetails, @NotNull List<FlightsJourneySeatContentFragment.DisplayAnalytic> displayAnalyticsList, @NotNull List<FlightsJourneySeatContentFragment.EgcsDisplayAnalytic> egcsDisplayAnalyticList) {
        Intrinsics.checkNotNullParameter(seatMapRows, "seatMapRows");
        Intrinsics.checkNotNullParameter(cabinDimensionDetails, "cabinDimensionDetails");
        Intrinsics.checkNotNullParameter(displayAnalyticsList, "displayAnalyticsList");
        Intrinsics.checkNotNullParameter(egcsDisplayAnalyticList, "egcsDisplayAnalyticList");
        this.legIdentifierKey = num;
        this.seatMapRows = seatMapRows;
        this.cabinDimensionDetails = cabinDimensionDetails;
        this.displayAnalyticsList = displayAnalyticsList;
        this.egcsDisplayAnalyticList = egcsDisplayAnalyticList;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SeatMapCabinDetails getCabinDimensionDetails() {
        return this.cabinDimensionDetails;
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightsJourneySeatContentFragment.DisplayAnalytic> m272149b() {
        return this.displayAnalyticsList;
    }

    @NotNull
    /* renamed from: c */
    public final List<FlightsJourneySeatContentFragment.EgcsDisplayAnalytic> m272150c() {
        return this.egcsDisplayAnalyticList;
    }

    /* renamed from: d, reason: from getter */
    public final Integer getLegIdentifierKey() {
        return this.legIdentifierKey;
    }

    @NotNull
    /* renamed from: e */
    public final List<SeatMapRow> m272152e() {
        return this.seatMapRows;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatMapResult)) {
            return false;
        }
        SeatMapResult seatMapResult = (SeatMapResult) other;
        return Intrinsics.m123810e(this.legIdentifierKey, seatMapResult.legIdentifierKey) && Intrinsics.m123810e(this.seatMapRows, seatMapResult.seatMapRows) && Intrinsics.m123810e(this.cabinDimensionDetails, seatMapResult.cabinDimensionDetails) && Intrinsics.m123810e(this.displayAnalyticsList, seatMapResult.displayAnalyticsList) && Intrinsics.m123810e(this.egcsDisplayAnalyticList, seatMapResult.egcsDisplayAnalyticList);
    }

    public int hashCode() {
        Integer num = this.legIdentifierKey;
        return ((((((((num == null ? 0 : num.hashCode()) * 31) + this.seatMapRows.hashCode()) * 31) + this.cabinDimensionDetails.hashCode()) * 31) + this.displayAnalyticsList.hashCode()) * 31) + this.egcsDisplayAnalyticList.hashCode();
    }

    @NotNull
    public String toString() {
        return "SeatMapResult(legIdentifierKey=" + this.legIdentifierKey + ", seatMapRows=" + this.seatMapRows + ", cabinDimensionDetails=" + this.cabinDimensionDetails + ", displayAnalyticsList=" + this.displayAnalyticsList + ", egcsDisplayAnalyticList=" + this.egcsDisplayAnalyticList + ")";
    }
}
