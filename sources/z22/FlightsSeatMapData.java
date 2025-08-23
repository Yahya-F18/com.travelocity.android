package z22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w22.SeatConfirmedDetails;

/* compiled from: SeatMapData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0016\u0010\u000eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001f¨\u0006 "}, m122960d2 = {"Lz22/x;", "", "Lz22/t0;", "seatMapResult", "", "seatSelected", "", "Lw22/i1;", "seatConfirmedDetails", "cabinClassName", "seatCellTravelerLabel", "<init>", "(Lz22/t0;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lz22/t0;", "d", "()Lz22/t0;", "b", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z22.x, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsSeatMapData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SeatMapResult seatMapResult;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String seatSelected;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SeatConfirmedDetails> seatConfirmedDetails;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String cabinClassName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> seatCellTravelerLabel;

    public FlightsSeatMapData(@NotNull SeatMapResult seatMapResult, @NotNull String seatSelected, @NotNull List<SeatConfirmedDetails> seatConfirmedDetails, String str, @NotNull List<String> seatCellTravelerLabel) {
        Intrinsics.checkNotNullParameter(seatMapResult, "seatMapResult");
        Intrinsics.checkNotNullParameter(seatSelected, "seatSelected");
        Intrinsics.checkNotNullParameter(seatConfirmedDetails, "seatConfirmedDetails");
        Intrinsics.checkNotNullParameter(seatCellTravelerLabel, "seatCellTravelerLabel");
        this.seatMapResult = seatMapResult;
        this.seatSelected = seatSelected;
        this.seatConfirmedDetails = seatConfirmedDetails;
        this.cabinClassName = str;
        this.seatCellTravelerLabel = seatCellTravelerLabel;
    }

    /* renamed from: a, reason: from getter */
    public final String getCabinClassName() {
        return this.cabinClassName;
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m272183b() {
        return this.seatCellTravelerLabel;
    }

    @NotNull
    /* renamed from: c */
    public final List<SeatConfirmedDetails> m272184c() {
        return this.seatConfirmedDetails;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SeatMapResult getSeatMapResult() {
        return this.seatMapResult;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getSeatSelected() {
        return this.seatSelected;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSeatMapData)) {
            return false;
        }
        FlightsSeatMapData flightsSeatMapData = (FlightsSeatMapData) other;
        return Intrinsics.m123810e(this.seatMapResult, flightsSeatMapData.seatMapResult) && Intrinsics.m123810e(this.seatSelected, flightsSeatMapData.seatSelected) && Intrinsics.m123810e(this.seatConfirmedDetails, flightsSeatMapData.seatConfirmedDetails) && Intrinsics.m123810e(this.cabinClassName, flightsSeatMapData.cabinClassName) && Intrinsics.m123810e(this.seatCellTravelerLabel, flightsSeatMapData.seatCellTravelerLabel);
    }

    public int hashCode() {
        int iHashCode = ((((this.seatMapResult.hashCode() * 31) + this.seatSelected.hashCode()) * 31) + this.seatConfirmedDetails.hashCode()) * 31;
        String str = this.cabinClassName;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.seatCellTravelerLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSeatMapData(seatMapResult=" + this.seatMapResult + ", seatSelected=" + this.seatSelected + ", seatConfirmedDetails=" + this.seatConfirmedDetails + ", cabinClassName=" + this.cabinClassName + ", seatCellTravelerLabel=" + this.seatCellTravelerLabel + ")";
    }

    public /* synthetic */ FlightsSeatMapData(SeatMapResult seatMapResult, String str, List list, String str2, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(seatMapResult, str, list, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? C41063f.m123527n() : list2);
    }
}
