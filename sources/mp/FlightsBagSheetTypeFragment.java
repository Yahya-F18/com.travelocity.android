package mp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import es.FlightsSheetActionContentFragment;
import es.FlightsSheetInfoContentFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.g31;
import md0.j31;
import org.jetbrains.annotations.NotNull;
import p714wr.EGDSHeadingFragment;

/* compiled from: FlightsBagSheetTypeFragment.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\"\u001b)B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0019\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lmp/r1;", "Lma/m0;", "Lmd0/j31;", "id", "Lmp/r1$c;", "title", "Lmd0/g31;", "initialState", "Lmp/r1$b;", "sheet", "Lmp/r1$a;", "content", "<init>", "(Lmd0/j31;Lmp/r1$c;Lmd0/g31;Lmp/r1$b;Lmp/r1$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/j31;", "b", "()Lmd0/j31;", "e", "Lmp/r1$c;", "()Lmp/r1$c;", PhoneLaunchActivity.TAG, "Lmd0/g31;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/g31;", "g", "Lmp/r1$b;", "()Lmp/r1$b;", "h", "Lmp/r1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmp/r1$a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.r1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBagSheetTypeFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final j31 id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Title title;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final g31 initialState;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Sheet sheet;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Content content;

    /* compiled from: FlightsBagSheetTypeFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmp/r1$a;", "", "", "__typename", "Les/h;", "flightsSheetInfoContentFragment", "Les/a;", "flightsSheetActionContentFragment", "<init>", "(Ljava/lang/String;Les/h;Les/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Les/h;", "()Les/h;", "Les/a;", "()Les/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.r1$a, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsSheetInfoContentFragment flightsSheetInfoContentFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsSheetActionContentFragment flightsSheetActionContentFragment;

        public Content(@NotNull String __typename, FlightsSheetInfoContentFragment flightsSheetInfoContentFragment, FlightsSheetActionContentFragment flightsSheetActionContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsSheetInfoContentFragment = flightsSheetInfoContentFragment;
            this.flightsSheetActionContentFragment = flightsSheetActionContentFragment;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsSheetActionContentFragment getFlightsSheetActionContentFragment() {
            return this.flightsSheetActionContentFragment;
        }

        /* renamed from: b, reason: from getter */
        public final FlightsSheetInfoContentFragment getFlightsSheetInfoContentFragment() {
            return this.flightsSheetInfoContentFragment;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.flightsSheetInfoContentFragment, content.flightsSheetInfoContentFragment) && Intrinsics.m123810e(this.flightsSheetActionContentFragment, content.flightsSheetActionContentFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsSheetInfoContentFragment flightsSheetInfoContentFragment = this.flightsSheetInfoContentFragment;
            int iHashCode2 = (iHashCode + (flightsSheetInfoContentFragment == null ? 0 : flightsSheetInfoContentFragment.hashCode())) * 31;
            FlightsSheetActionContentFragment flightsSheetActionContentFragment = this.flightsSheetActionContentFragment;
            return iHashCode2 + (flightsSheetActionContentFragment != null ? flightsSheetActionContentFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", flightsSheetInfoContentFragment=" + this.flightsSheetInfoContentFragment + ", flightsSheetActionContentFragment=" + this.flightsSheetActionContentFragment + ")";
        }
    }

    /* compiled from: FlightsBagSheetTypeFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/r1$b;", "", "", "__typename", "Lmp/n1;", "flightsBagSheetFragment", "<init>", "(Ljava/lang/String;Lmp/n1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/n1;", "()Lmp/n1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.r1$b, reason: from toString */
    public static final /* data */ class Sheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBagSheetFragment flightsBagSheetFragment;

        public Sheet(@NotNull String __typename, @NotNull FlightsBagSheetFragment flightsBagSheetFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBagSheetFragment, "flightsBagSheetFragment");
            this.__typename = __typename;
            this.flightsBagSheetFragment = flightsBagSheetFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBagSheetFragment getFlightsBagSheetFragment() {
            return this.flightsBagSheetFragment;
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
            if (!(other instanceof Sheet)) {
                return false;
            }
            Sheet sheet = (Sheet) other;
            return Intrinsics.m123810e(this.__typename, sheet.__typename) && Intrinsics.m123810e(this.flightsBagSheetFragment, sheet.flightsBagSheetFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBagSheetFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Sheet(__typename=" + this.__typename + ", flightsBagSheetFragment=" + this.flightsBagSheetFragment + ")";
        }
    }

    /* compiled from: FlightsBagSheetTypeFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/r1$c;", "", "", "__typename", "Lwr/z;", "eGDSHeadingFragment", "<init>", "(Ljava/lang/String;Lwr/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/z;", "()Lwr/z;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.r1$c, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSHeadingFragment eGDSHeadingFragment;

        public Title(@NotNull String __typename, @NotNull EGDSHeadingFragment eGDSHeadingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSHeadingFragment, "eGDSHeadingFragment");
            this.__typename = __typename;
            this.eGDSHeadingFragment = eGDSHeadingFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSHeadingFragment getEGDSHeadingFragment() {
            return this.eGDSHeadingFragment;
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
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.__typename, title.__typename) && Intrinsics.m123810e(this.eGDSHeadingFragment, title.eGDSHeadingFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSHeadingFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(__typename=" + this.__typename + ", eGDSHeadingFragment=" + this.eGDSHeadingFragment + ")";
        }
    }

    public FlightsBagSheetTypeFragment(@NotNull j31 id4, Title title, g31 g31Var, @NotNull Sheet sheet, @NotNull Content content) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        Intrinsics.checkNotNullParameter(content, "content");
        this.id = id4;
        this.title = title;
        this.initialState = g31Var;
        this.sheet = sheet;
        this.content = content;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final j31 getId() {
        return this.id;
    }

    /* renamed from: c, reason: from getter */
    public final g31 getInitialState() {
        return this.initialState;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Sheet getSheet() {
        return this.sheet;
    }

    /* renamed from: e, reason: from getter */
    public final Title getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBagSheetTypeFragment)) {
            return false;
        }
        FlightsBagSheetTypeFragment flightsBagSheetTypeFragment = (FlightsBagSheetTypeFragment) other;
        return this.id == flightsBagSheetTypeFragment.id && Intrinsics.m123810e(this.title, flightsBagSheetTypeFragment.title) && this.initialState == flightsBagSheetTypeFragment.initialState && Intrinsics.m123810e(this.sheet, flightsBagSheetTypeFragment.sheet) && Intrinsics.m123810e(this.content, flightsBagSheetTypeFragment.content);
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        Title title = this.title;
        int iHashCode2 = (iHashCode + (title == null ? 0 : title.hashCode())) * 31;
        g31 g31Var = this.initialState;
        return ((((iHashCode2 + (g31Var != null ? g31Var.hashCode() : 0)) * 31) + this.sheet.hashCode()) * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsBagSheetTypeFragment(id=" + this.id + ", title=" + this.title + ", initialState=" + this.initialState + ", sheet=" + this.sheet + ", content=" + this.content + ")";
    }
}
