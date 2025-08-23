package as;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSeatMapGridDetailsFragment.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0017\u001bB%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, m122960d2 = {"Las/b5;", "Lma/m0;", "", "Las/b5$b;", "seatMapRows", "Las/b5$a;", "cabinDimensionDetails", "", "__typename", "<init>", "(Ljava/util/List;Las/b5$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", "Las/b5$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Las/b5$a;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.b5, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsSeatMapGridDetailsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SeatMapRow> seatMapRows;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final CabinDimensionDetails cabinDimensionDetails;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: FlightsSeatMapGridDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/b5$a;", "", "", "__typename", "Las/w4;", "flightsSeatMapCabinDimensionDetails", "<init>", "(Ljava/lang/String;Las/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/w4;", "()Las/w4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.b5$a, reason: from toString */
    public static final /* data */ class CabinDimensionDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSeatMapCabinDimensionDetails flightsSeatMapCabinDimensionDetails;

        public CabinDimensionDetails(@NotNull String __typename, @NotNull FlightsSeatMapCabinDimensionDetails flightsSeatMapCabinDimensionDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSeatMapCabinDimensionDetails, "flightsSeatMapCabinDimensionDetails");
            this.__typename = __typename;
            this.flightsSeatMapCabinDimensionDetails = flightsSeatMapCabinDimensionDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSeatMapCabinDimensionDetails getFlightsSeatMapCabinDimensionDetails() {
            return this.flightsSeatMapCabinDimensionDetails;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CabinDimensionDetails)) {
                return false;
            }
            CabinDimensionDetails cabinDimensionDetails = (CabinDimensionDetails) other;
            return Intrinsics.m123810e(this.__typename, cabinDimensionDetails.__typename) && Intrinsics.m123810e(this.flightsSeatMapCabinDimensionDetails, cabinDimensionDetails.flightsSeatMapCabinDimensionDetails);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSeatMapCabinDimensionDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "CabinDimensionDetails(__typename=" + this.__typename + ", flightsSeatMapCabinDimensionDetails=" + this.flightsSeatMapCabinDimensionDetails + ")";
        }
    }

    /* compiled from: FlightsSeatMapGridDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/b5$b;", "", "", "__typename", "Las/f5;", "flightsSeatMapRowFragment", "<init>", "(Ljava/lang/String;Las/f5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/f5;", "()Las/f5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.b5$b, reason: from toString */
    public static final /* data */ class SeatMapRow {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSeatMapRowFragment flightsSeatMapRowFragment;

        public SeatMapRow(@NotNull String __typename, @NotNull FlightsSeatMapRowFragment flightsSeatMapRowFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSeatMapRowFragment, "flightsSeatMapRowFragment");
            this.__typename = __typename;
            this.flightsSeatMapRowFragment = flightsSeatMapRowFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSeatMapRowFragment getFlightsSeatMapRowFragment() {
            return this.flightsSeatMapRowFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SeatMapRow)) {
                return false;
            }
            SeatMapRow seatMapRow = (SeatMapRow) other;
            return Intrinsics.m123810e(this.__typename, seatMapRow.__typename) && Intrinsics.m123810e(this.flightsSeatMapRowFragment, seatMapRow.flightsSeatMapRowFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSeatMapRowFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatMapRow(__typename=" + this.__typename + ", flightsSeatMapRowFragment=" + this.flightsSeatMapRowFragment + ")";
        }
    }

    public FlightsSeatMapGridDetailsFragment(@NotNull List<SeatMapRow> seatMapRows, @NotNull CabinDimensionDetails cabinDimensionDetails, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(seatMapRows, "seatMapRows");
        Intrinsics.checkNotNullParameter(cabinDimensionDetails, "cabinDimensionDetails");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.seatMapRows = seatMapRows;
        this.cabinDimensionDetails = cabinDimensionDetails;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CabinDimensionDetails getCabinDimensionDetails() {
        return this.cabinDimensionDetails;
    }

    @NotNull
    /* renamed from: b */
    public final List<SeatMapRow> m24327b() {
        return this.seatMapRows;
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
        if (!(other instanceof FlightsSeatMapGridDetailsFragment)) {
            return false;
        }
        FlightsSeatMapGridDetailsFragment flightsSeatMapGridDetailsFragment = (FlightsSeatMapGridDetailsFragment) other;
        return Intrinsics.m123810e(this.seatMapRows, flightsSeatMapGridDetailsFragment.seatMapRows) && Intrinsics.m123810e(this.cabinDimensionDetails, flightsSeatMapGridDetailsFragment.cabinDimensionDetails) && Intrinsics.m123810e(this.__typename, flightsSeatMapGridDetailsFragment.__typename);
    }

    public int hashCode() {
        return (((this.seatMapRows.hashCode() * 31) + this.cabinDimensionDetails.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSeatMapGridDetailsFragment(seatMapRows=" + this.seatMapRows + ", cabinDimensionDetails=" + this.cabinDimensionDetails + ", __typename=" + this.__typename + ")";
    }
}
