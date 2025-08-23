package as;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSeatMapCabinWingDetails.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\n¨\u0006\u001a"}, m122960d2 = {"Las/z4;", "Lma/m0;", "", "startRow", "endRow", "", "__typename", "<init>", "(IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "I", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.z4, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsSeatMapCabinWingDetails implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int startRow;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int endRow;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    public FlightsSeatMapCabinWingDetails(int i14, int i15, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.startRow = i14;
        this.endRow = i15;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final int getEndRow() {
        return this.endRow;
    }

    /* renamed from: b, reason: from getter */
    public final int getStartRow() {
        return this.startRow;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSeatMapCabinWingDetails)) {
            return false;
        }
        FlightsSeatMapCabinWingDetails flightsSeatMapCabinWingDetails = (FlightsSeatMapCabinWingDetails) other;
        return this.startRow == flightsSeatMapCabinWingDetails.startRow && this.endRow == flightsSeatMapCabinWingDetails.endRow && Intrinsics.m123810e(this.__typename, flightsSeatMapCabinWingDetails.__typename);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.startRow) * 31) + Integer.hashCode(this.endRow)) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSeatMapCabinWingDetails(startRow=" + this.startRow + ", endRow=" + this.endRow + ", __typename=" + this.__typename + ")";
    }
}
