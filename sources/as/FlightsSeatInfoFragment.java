package as;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsActionButtonFragment;

/* compiled from: FlightsSeatInfoFragment.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001d.\u001b\u001f!BE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b#\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001b\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b&\u0010\u0012¨\u00060"}, m122960d2 = {"Las/k4;", "Lma/m0;", "Las/k4$a;", Constants.HOTEL_FILTER_AMENITIES_KEY, "Las/k4$b;", "closeSeat", "Las/k4$d;", "selectSeat", "Las/k4$e;", "unselectSeat", "Las/k4$c;", "priceInfoSummary", "", "ancillaryToken", "__typename", "<init>", "(Las/k4$a;Las/k4$b;Las/k4$d;Las/k4$e;Las/k4$c;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Las/k4$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Las/k4$a;", "e", "Las/k4$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Las/k4$b;", PhoneLaunchActivity.TAG, "Las/k4$d;", "()Las/k4$d;", "g", "Las/k4$e;", "()Las/k4$e;", "h", "Las/k4$c;", "()Las/k4$c;", "i", "Ljava/lang/String;", "b", "j", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.k4, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsSeatInfoFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Amenities amenities;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloseSeat closeSeat;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final SelectSeat selectSeat;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final UnselectSeat unselectSeat;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final PriceInfoSummary priceInfoSummary;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String ancillaryToken;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: FlightsSeatInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/k4$a;", "", "", "__typename", "Las/v;", "eGDSTextListFragment", "<init>", "(Ljava/lang/String;Las/v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/v;", "()Las/v;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.k4$a, reason: from toString */
    public static final /* data */ class Amenities {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSTextListFragment eGDSTextListFragment;

        public Amenities(@NotNull String __typename, @NotNull EGDSTextListFragment eGDSTextListFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSTextListFragment, "eGDSTextListFragment");
            this.__typename = __typename;
            this.eGDSTextListFragment = eGDSTextListFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSTextListFragment getEGDSTextListFragment() {
            return this.eGDSTextListFragment;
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
            if (!(other instanceof Amenities)) {
                return false;
            }
            Amenities amenities = (Amenities) other;
            return Intrinsics.m123810e(this.__typename, amenities.__typename) && Intrinsics.m123810e(this.eGDSTextListFragment, amenities.eGDSTextListFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSTextListFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Amenities(__typename=" + this.__typename + ", eGDSTextListFragment=" + this.eGDSTextListFragment + ")";
        }
    }

    /* compiled from: FlightsSeatInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/k4$b;", "", "", "__typename", "Llq/q1;", "flightsActionButtonFragment", "<init>", "(Ljava/lang/String;Llq/q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q1;", "()Llq/q1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.k4$b, reason: from toString */
    public static final /* data */ class CloseSeat {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsActionButtonFragment flightsActionButtonFragment;

        public CloseSeat(@NotNull String __typename, @NotNull FlightsActionButtonFragment flightsActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsActionButtonFragment, "flightsActionButtonFragment");
            this.__typename = __typename;
            this.flightsActionButtonFragment = flightsActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsActionButtonFragment getFlightsActionButtonFragment() {
            return this.flightsActionButtonFragment;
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
            if (!(other instanceof CloseSeat)) {
                return false;
            }
            CloseSeat closeSeat = (CloseSeat) other;
            return Intrinsics.m123810e(this.__typename, closeSeat.__typename) && Intrinsics.m123810e(this.flightsActionButtonFragment, closeSeat.flightsActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseSeat(__typename=" + this.__typename + ", flightsActionButtonFragment=" + this.flightsActionButtonFragment + ")";
        }
    }

    /* compiled from: FlightsSeatInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/k4$c;", "", "", "__typename", "Las/i;", "eGDSPriceInfoSummaryFragment", "<init>", "(Ljava/lang/String;Las/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/i;", "()Las/i;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.k4$c, reason: from toString */
    public static final /* data */ class PriceInfoSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSPriceInfoSummaryFragment eGDSPriceInfoSummaryFragment;

        public PriceInfoSummary(@NotNull String __typename, @NotNull EGDSPriceInfoSummaryFragment eGDSPriceInfoSummaryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSPriceInfoSummaryFragment, "eGDSPriceInfoSummaryFragment");
            this.__typename = __typename;
            this.eGDSPriceInfoSummaryFragment = eGDSPriceInfoSummaryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSPriceInfoSummaryFragment getEGDSPriceInfoSummaryFragment() {
            return this.eGDSPriceInfoSummaryFragment;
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
            if (!(other instanceof PriceInfoSummary)) {
                return false;
            }
            PriceInfoSummary priceInfoSummary = (PriceInfoSummary) other;
            return Intrinsics.m123810e(this.__typename, priceInfoSummary.__typename) && Intrinsics.m123810e(this.eGDSPriceInfoSummaryFragment, priceInfoSummary.eGDSPriceInfoSummaryFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSPriceInfoSummaryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceInfoSummary(__typename=" + this.__typename + ", eGDSPriceInfoSummaryFragment=" + this.eGDSPriceInfoSummaryFragment + ")";
        }
    }

    /* compiled from: FlightsSeatInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/k4$d;", "", "", "__typename", "Llq/q1;", "flightsActionButtonFragment", "<init>", "(Ljava/lang/String;Llq/q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q1;", "()Llq/q1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.k4$d, reason: from toString */
    public static final /* data */ class SelectSeat {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsActionButtonFragment flightsActionButtonFragment;

        public SelectSeat(@NotNull String __typename, @NotNull FlightsActionButtonFragment flightsActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsActionButtonFragment, "flightsActionButtonFragment");
            this.__typename = __typename;
            this.flightsActionButtonFragment = flightsActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsActionButtonFragment getFlightsActionButtonFragment() {
            return this.flightsActionButtonFragment;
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
            if (!(other instanceof SelectSeat)) {
                return false;
            }
            SelectSeat selectSeat = (SelectSeat) other;
            return Intrinsics.m123810e(this.__typename, selectSeat.__typename) && Intrinsics.m123810e(this.flightsActionButtonFragment, selectSeat.flightsActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectSeat(__typename=" + this.__typename + ", flightsActionButtonFragment=" + this.flightsActionButtonFragment + ")";
        }
    }

    /* compiled from: FlightsSeatInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/k4$e;", "", "", "__typename", "Llq/q1;", "flightsActionButtonFragment", "<init>", "(Ljava/lang/String;Llq/q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q1;", "()Llq/q1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.k4$e, reason: from toString */
    public static final /* data */ class UnselectSeat {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsActionButtonFragment flightsActionButtonFragment;

        public UnselectSeat(@NotNull String __typename, @NotNull FlightsActionButtonFragment flightsActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsActionButtonFragment, "flightsActionButtonFragment");
            this.__typename = __typename;
            this.flightsActionButtonFragment = flightsActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsActionButtonFragment getFlightsActionButtonFragment() {
            return this.flightsActionButtonFragment;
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
            if (!(other instanceof UnselectSeat)) {
                return false;
            }
            UnselectSeat unselectSeat = (UnselectSeat) other;
            return Intrinsics.m123810e(this.__typename, unselectSeat.__typename) && Intrinsics.m123810e(this.flightsActionButtonFragment, unselectSeat.flightsActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnselectSeat(__typename=" + this.__typename + ", flightsActionButtonFragment=" + this.flightsActionButtonFragment + ")";
        }
    }

    public FlightsSeatInfoFragment(Amenities amenities, @NotNull CloseSeat closeSeat, @NotNull SelectSeat selectSeat, @NotNull UnselectSeat unselectSeat, PriceInfoSummary priceInfoSummary, String str, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(closeSeat, "closeSeat");
        Intrinsics.checkNotNullParameter(selectSeat, "selectSeat");
        Intrinsics.checkNotNullParameter(unselectSeat, "unselectSeat");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.amenities = amenities;
        this.closeSeat = closeSeat;
        this.selectSeat = selectSeat;
        this.unselectSeat = unselectSeat;
        this.priceInfoSummary = priceInfoSummary;
        this.ancillaryToken = str;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final Amenities getAmenities() {
        return this.amenities;
    }

    /* renamed from: b, reason: from getter */
    public final String getAncillaryToken() {
        return this.ancillaryToken;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final CloseSeat getCloseSeat() {
        return this.closeSeat;
    }

    /* renamed from: d, reason: from getter */
    public final PriceInfoSummary getPriceInfoSummary() {
        return this.priceInfoSummary;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final SelectSeat getSelectSeat() {
        return this.selectSeat;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSeatInfoFragment)) {
            return false;
        }
        FlightsSeatInfoFragment flightsSeatInfoFragment = (FlightsSeatInfoFragment) other;
        return Intrinsics.m123810e(this.amenities, flightsSeatInfoFragment.amenities) && Intrinsics.m123810e(this.closeSeat, flightsSeatInfoFragment.closeSeat) && Intrinsics.m123810e(this.selectSeat, flightsSeatInfoFragment.selectSeat) && Intrinsics.m123810e(this.unselectSeat, flightsSeatInfoFragment.unselectSeat) && Intrinsics.m123810e(this.priceInfoSummary, flightsSeatInfoFragment.priceInfoSummary) && Intrinsics.m123810e(this.ancillaryToken, flightsSeatInfoFragment.ancillaryToken) && Intrinsics.m123810e(this.__typename, flightsSeatInfoFragment.__typename);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final UnselectSeat getUnselectSeat() {
        return this.unselectSeat;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        Amenities amenities = this.amenities;
        int iHashCode = (((((((amenities == null ? 0 : amenities.hashCode()) * 31) + this.closeSeat.hashCode()) * 31) + this.selectSeat.hashCode()) * 31) + this.unselectSeat.hashCode()) * 31;
        PriceInfoSummary priceInfoSummary = this.priceInfoSummary;
        int iHashCode2 = (iHashCode + (priceInfoSummary == null ? 0 : priceInfoSummary.hashCode())) * 31;
        String str = this.ancillaryToken;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSeatInfoFragment(amenities=" + this.amenities + ", closeSeat=" + this.closeSeat + ", selectSeat=" + this.selectSeat + ", unselectSeat=" + this.unselectSeat + ", priceInfoSummary=" + this.priceInfoSummary + ", ancillaryToken=" + this.ancillaryToken + ", __typename=" + this.__typename + ")";
    }
}
