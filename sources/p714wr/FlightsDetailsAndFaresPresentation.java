package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicTabs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.j31;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsDetailsAndFaresDialogSheet;
import p415lq.TextWrapper;

/* compiled from: FlightsDetailsAndFaresPresentation.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001:\t\u001f#\u001d.%0(!+BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001d\u0010'R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b!\u0010-R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b%\u00104¨\u00065"}, m122960d2 = {"Lwr/k6;", "Lma/m0;", "Lwr/k6$b;", "flightsDetailsAndFares", "Lwr/k6$c;", "flightsFaresWrapper", "Lwr/k6$d;", "footer", "Lwr/k6$i;", "trigger", "Lwr/k6$f;", "preloadedInfo", "Lwr/k6$a;", "airlineTabs", "Lwr/k6$g;", "sideSheetInformationText", "<init>", "(Lwr/k6$b;Lwr/k6$c;Lwr/k6$d;Lwr/k6$i;Lwr/k6$f;Lwr/k6$a;Lwr/k6$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwr/k6$b;", "b", "()Lwr/k6$b;", "e", "Lwr/k6$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/k6$c;", PhoneLaunchActivity.TAG, "Lwr/k6$d;", "()Lwr/k6$d;", "g", "Lwr/k6$i;", "()Lwr/k6$i;", "h", "Lwr/k6$f;", "()Lwr/k6$f;", "i", "Lwr/k6$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/k6$a;", "j", "Lwr/k6$g;", "()Lwr/k6$g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.k6, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsDetailsAndFaresPresentation implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsDetailsAndFares flightsDetailsAndFares;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsFaresWrapper flightsFaresWrapper;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Footer footer;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Trigger trigger;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final PreloadedInfo preloadedInfo;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final AirlineTabs airlineTabs;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final SideSheetInformationText sideSheetInformationText;

    /* compiled from: FlightsDetailsAndFaresPresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/k6$a;", "", "", "__typename", "Lge/d1;", "egdsBasicTabs", "<init>", "(Ljava/lang/String;Lge/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/d1;", "()Lge/d1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.k6$a, reason: from toString */
    public static final /* data */ class AirlineTabs {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBasicTabs egdsBasicTabs;

        public AirlineTabs(@NotNull String __typename, @NotNull EgdsBasicTabs egdsBasicTabs) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBasicTabs, "egdsBasicTabs");
            this.__typename = __typename;
            this.egdsBasicTabs = egdsBasicTabs;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBasicTabs getEgdsBasicTabs() {
            return this.egdsBasicTabs;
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
            if (!(other instanceof AirlineTabs)) {
                return false;
            }
            AirlineTabs airlineTabs = (AirlineTabs) other;
            return Intrinsics.m123810e(this.__typename, airlineTabs.__typename) && Intrinsics.m123810e(this.egdsBasicTabs, airlineTabs.egdsBasicTabs);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBasicTabs.hashCode();
        }

        @NotNull
        public String toString() {
            return "AirlineTabs(__typename=" + this.__typename + ", egdsBasicTabs=" + this.egdsBasicTabs + ")";
        }
    }

    /* compiled from: FlightsDetailsAndFaresPresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/k6$b;", "", "", "__typename", "Lwr/z5;", "flightsDetailsAndFaresContent", "<init>", "(Ljava/lang/String;Lwr/z5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/z5;", "()Lwr/z5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.k6$b, reason: from toString */
    public static final /* data */ class FlightsDetailsAndFares {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailsAndFaresContent flightsDetailsAndFaresContent;

        public FlightsDetailsAndFares(@NotNull String __typename, @NotNull FlightsDetailsAndFaresContent flightsDetailsAndFaresContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailsAndFaresContent, "flightsDetailsAndFaresContent");
            this.__typename = __typename;
            this.flightsDetailsAndFaresContent = flightsDetailsAndFaresContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailsAndFaresContent getFlightsDetailsAndFaresContent() {
            return this.flightsDetailsAndFaresContent;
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
            if (!(other instanceof FlightsDetailsAndFares)) {
                return false;
            }
            FlightsDetailsAndFares flightsDetailsAndFares = (FlightsDetailsAndFares) other;
            return Intrinsics.m123810e(this.__typename, flightsDetailsAndFares.__typename) && Intrinsics.m123810e(this.flightsDetailsAndFaresContent, flightsDetailsAndFares.flightsDetailsAndFaresContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailsAndFaresContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsDetailsAndFares(__typename=" + this.__typename + ", flightsDetailsAndFaresContent=" + this.flightsDetailsAndFaresContent + ")";
        }
    }

    /* compiled from: FlightsDetailsAndFaresPresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/k6$c;", "", "", "__typename", "Llq/u4;", "flightsDetailsAndFaresDialogSheet", "<init>", "(Ljava/lang/String;Llq/u4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/u4;", "()Llq/u4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.k6$c, reason: from toString */
    public static final /* data */ class FlightsFaresWrapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailsAndFaresDialogSheet flightsDetailsAndFaresDialogSheet;

        public FlightsFaresWrapper(@NotNull String __typename, @NotNull FlightsDetailsAndFaresDialogSheet flightsDetailsAndFaresDialogSheet) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailsAndFaresDialogSheet, "flightsDetailsAndFaresDialogSheet");
            this.__typename = __typename;
            this.flightsDetailsAndFaresDialogSheet = flightsDetailsAndFaresDialogSheet;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailsAndFaresDialogSheet getFlightsDetailsAndFaresDialogSheet() {
            return this.flightsDetailsAndFaresDialogSheet;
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
            if (!(other instanceof FlightsFaresWrapper)) {
                return false;
            }
            FlightsFaresWrapper flightsFaresWrapper = (FlightsFaresWrapper) other;
            return Intrinsics.m123810e(this.__typename, flightsFaresWrapper.__typename) && Intrinsics.m123810e(this.flightsDetailsAndFaresDialogSheet, flightsFaresWrapper.flightsDetailsAndFaresDialogSheet);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailsAndFaresDialogSheet.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsFaresWrapper(__typename=" + this.__typename + ", flightsDetailsAndFaresDialogSheet=" + this.flightsDetailsAndFaresDialogSheet + ")";
        }
    }

    /* compiled from: FlightsDetailsAndFaresPresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/k6$d;", "", "", "__typename", "Lwr/f6;", "flightsDetailsAndFaresFooter", "<init>", "(Ljava/lang/String;Lwr/f6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/f6;", "()Lwr/f6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.k6$d, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailsAndFaresFooter flightsDetailsAndFaresFooter;

        public Footer(@NotNull String __typename, @NotNull FlightsDetailsAndFaresFooter flightsDetailsAndFaresFooter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailsAndFaresFooter, "flightsDetailsAndFaresFooter");
            this.__typename = __typename;
            this.flightsDetailsAndFaresFooter = flightsDetailsAndFaresFooter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailsAndFaresFooter getFlightsDetailsAndFaresFooter() {
            return this.flightsDetailsAndFaresFooter;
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
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.flightsDetailsAndFaresFooter, footer.flightsDetailsAndFaresFooter);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailsAndFaresFooter.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", flightsDetailsAndFaresFooter=" + this.flightsDetailsAndFaresFooter + ")";
        }
    }

    /* compiled from: FlightsDetailsAndFaresPresentation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwr/k6$e;", "", "Lmd0/j31;", "dialogId", "", "dynamicDialogId", "Lwr/k6$h;", "trigger", "<init>", "(Lmd0/j31;Ljava/lang/String;Lwr/k6$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/j31;", "()Lmd0/j31;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwr/k6$h;", "()Lwr/k6$h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.k6$e, reason: from toString */
    public static final /* data */ class OnFlightsDialogTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final j31 dialogId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String dynamicDialogId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Trigger1 trigger;

        public OnFlightsDialogTrigger(@NotNull j31 dialogId, String str, @NotNull Trigger1 trigger) {
            Intrinsics.checkNotNullParameter(dialogId, "dialogId");
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            this.dialogId = dialogId;
            this.dynamicDialogId = str;
            this.trigger = trigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final j31 getDialogId() {
            return this.dialogId;
        }

        /* renamed from: b, reason: from getter */
        public final String getDynamicDialogId() {
            return this.dynamicDialogId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Trigger1 getTrigger() {
            return this.trigger;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsDialogTrigger)) {
                return false;
            }
            OnFlightsDialogTrigger onFlightsDialogTrigger = (OnFlightsDialogTrigger) other;
            return this.dialogId == onFlightsDialogTrigger.dialogId && Intrinsics.m123810e(this.dynamicDialogId, onFlightsDialogTrigger.dynamicDialogId) && Intrinsics.m123810e(this.trigger, onFlightsDialogTrigger.trigger);
        }

        public int hashCode() {
            int iHashCode = this.dialogId.hashCode() * 31;
            String str = this.dynamicDialogId;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.trigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsDialogTrigger(dialogId=" + this.dialogId + ", dynamicDialogId=" + this.dynamicDialogId + ", trigger=" + this.trigger + ")";
        }
    }

    /* compiled from: FlightsDetailsAndFaresPresentation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lwr/k6$f;", "", "", "header", "journeyDate", "durationAndStops", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.k6$f, reason: from toString */
    public static final /* data */ class PreloadedInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String header;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String journeyDate;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String durationAndStops;

        public PreloadedInfo(String str, String str2, String str3) {
            this.header = str;
            this.journeyDate = str2;
            this.durationAndStops = str3;
        }

        /* renamed from: a, reason: from getter */
        public final String getDurationAndStops() {
            return this.durationAndStops;
        }

        /* renamed from: b, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        /* renamed from: c, reason: from getter */
        public final String getJourneyDate() {
            return this.journeyDate;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreloadedInfo)) {
                return false;
            }
            PreloadedInfo preloadedInfo = (PreloadedInfo) other;
            return Intrinsics.m123810e(this.header, preloadedInfo.header) && Intrinsics.m123810e(this.journeyDate, preloadedInfo.journeyDate) && Intrinsics.m123810e(this.durationAndStops, preloadedInfo.durationAndStops);
        }

        public int hashCode() {
            String str = this.header;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.journeyDate;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.durationAndStops;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PreloadedInfo(header=" + this.header + ", journeyDate=" + this.journeyDate + ", durationAndStops=" + this.durationAndStops + ")";
        }
    }

    /* compiled from: FlightsDetailsAndFaresPresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/k6$g;", "", "", "__typename", "Llq/ci;", "textWrapper", "<init>", "(Ljava/lang/String;Llq/ci;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/ci;", "()Llq/ci;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.k6$g, reason: from toString */
    public static final /* data */ class SideSheetInformationText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TextWrapper textWrapper;

        public SideSheetInformationText(@NotNull String __typename, @NotNull TextWrapper textWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(textWrapper, "textWrapper");
            this.__typename = __typename;
            this.textWrapper = textWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TextWrapper getTextWrapper() {
            return this.textWrapper;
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
            if (!(other instanceof SideSheetInformationText)) {
                return false;
            }
            SideSheetInformationText sideSheetInformationText = (SideSheetInformationText) other;
            return Intrinsics.m123810e(this.__typename, sideSheetInformationText.__typename) && Intrinsics.m123810e(this.textWrapper, sideSheetInformationText.textWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.textWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "SideSheetInformationText(__typename=" + this.__typename + ", textWrapper=" + this.textWrapper + ")";
        }
    }

    /* compiled from: FlightsDetailsAndFaresPresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/k6$h;", "", "", "__typename", "Lwr/n;", "dnfFlightsDialogTriggerType", "<init>", "(Ljava/lang/String;Lwr/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/n;", "()Lwr/n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.k6$h, reason: from toString */
    public static final /* data */ class Trigger1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DnfFlightsDialogTriggerType dnfFlightsDialogTriggerType;

        public Trigger1(@NotNull String __typename, @NotNull DnfFlightsDialogTriggerType dnfFlightsDialogTriggerType) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dnfFlightsDialogTriggerType, "dnfFlightsDialogTriggerType");
            this.__typename = __typename;
            this.dnfFlightsDialogTriggerType = dnfFlightsDialogTriggerType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DnfFlightsDialogTriggerType getDnfFlightsDialogTriggerType() {
            return this.dnfFlightsDialogTriggerType;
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
            if (!(other instanceof Trigger1)) {
                return false;
            }
            Trigger1 trigger1 = (Trigger1) other;
            return Intrinsics.m123810e(this.__typename, trigger1.__typename) && Intrinsics.m123810e(this.dnfFlightsDialogTriggerType, trigger1.dnfFlightsDialogTriggerType);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dnfFlightsDialogTriggerType.hashCode();
        }

        @NotNull
        public String toString() {
            return "Trigger1(__typename=" + this.__typename + ", dnfFlightsDialogTriggerType=" + this.dnfFlightsDialogTriggerType + ")";
        }
    }

    /* compiled from: FlightsDetailsAndFaresPresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/k6$i;", "", "", "__typename", "Lwr/k6$e;", "onFlightsDialogTrigger", "<init>", "(Ljava/lang/String;Lwr/k6$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/k6$e;", "()Lwr/k6$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.k6$i, reason: from toString */
    public static final /* data */ class Trigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnFlightsDialogTrigger onFlightsDialogTrigger;

        public Trigger(@NotNull String __typename, @NotNull OnFlightsDialogTrigger onFlightsDialogTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onFlightsDialogTrigger, "onFlightsDialogTrigger");
            this.__typename = __typename;
            this.onFlightsDialogTrigger = onFlightsDialogTrigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnFlightsDialogTrigger getOnFlightsDialogTrigger() {
            return this.onFlightsDialogTrigger;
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
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return Intrinsics.m123810e(this.__typename, trigger.__typename) && Intrinsics.m123810e(this.onFlightsDialogTrigger, trigger.onFlightsDialogTrigger);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onFlightsDialogTrigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "Trigger(__typename=" + this.__typename + ", onFlightsDialogTrigger=" + this.onFlightsDialogTrigger + ")";
        }
    }

    public FlightsDetailsAndFaresPresentation(@NotNull FlightsDetailsAndFares flightsDetailsAndFares, @NotNull FlightsFaresWrapper flightsFaresWrapper, Footer footer, @NotNull Trigger trigger, PreloadedInfo preloadedInfo, AirlineTabs airlineTabs, SideSheetInformationText sideSheetInformationText) {
        Intrinsics.checkNotNullParameter(flightsDetailsAndFares, "flightsDetailsAndFares");
        Intrinsics.checkNotNullParameter(flightsFaresWrapper, "flightsFaresWrapper");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.flightsDetailsAndFares = flightsDetailsAndFares;
        this.flightsFaresWrapper = flightsFaresWrapper;
        this.footer = footer;
        this.trigger = trigger;
        this.preloadedInfo = preloadedInfo;
        this.airlineTabs = airlineTabs;
        this.sideSheetInformationText = sideSheetInformationText;
    }

    /* renamed from: a, reason: from getter */
    public final AirlineTabs getAirlineTabs() {
        return this.airlineTabs;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightsDetailsAndFares getFlightsDetailsAndFares() {
        return this.flightsDetailsAndFares;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FlightsFaresWrapper getFlightsFaresWrapper() {
        return this.flightsFaresWrapper;
    }

    /* renamed from: d, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    /* renamed from: e, reason: from getter */
    public final PreloadedInfo getPreloadedInfo() {
        return this.preloadedInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDetailsAndFaresPresentation)) {
            return false;
        }
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = (FlightsDetailsAndFaresPresentation) other;
        return Intrinsics.m123810e(this.flightsDetailsAndFares, flightsDetailsAndFaresPresentation.flightsDetailsAndFares) && Intrinsics.m123810e(this.flightsFaresWrapper, flightsDetailsAndFaresPresentation.flightsFaresWrapper) && Intrinsics.m123810e(this.footer, flightsDetailsAndFaresPresentation.footer) && Intrinsics.m123810e(this.trigger, flightsDetailsAndFaresPresentation.trigger) && Intrinsics.m123810e(this.preloadedInfo, flightsDetailsAndFaresPresentation.preloadedInfo) && Intrinsics.m123810e(this.airlineTabs, flightsDetailsAndFaresPresentation.airlineTabs) && Intrinsics.m123810e(this.sideSheetInformationText, flightsDetailsAndFaresPresentation.sideSheetInformationText);
    }

    /* renamed from: f, reason: from getter */
    public final SideSheetInformationText getSideSheetInformationText() {
        return this.sideSheetInformationText;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Trigger getTrigger() {
        return this.trigger;
    }

    public int hashCode() {
        int iHashCode = ((this.flightsDetailsAndFares.hashCode() * 31) + this.flightsFaresWrapper.hashCode()) * 31;
        Footer footer = this.footer;
        int iHashCode2 = (((iHashCode + (footer == null ? 0 : footer.hashCode())) * 31) + this.trigger.hashCode()) * 31;
        PreloadedInfo preloadedInfo = this.preloadedInfo;
        int iHashCode3 = (iHashCode2 + (preloadedInfo == null ? 0 : preloadedInfo.hashCode())) * 31;
        AirlineTabs airlineTabs = this.airlineTabs;
        int iHashCode4 = (iHashCode3 + (airlineTabs == null ? 0 : airlineTabs.hashCode())) * 31;
        SideSheetInformationText sideSheetInformationText = this.sideSheetInformationText;
        return iHashCode4 + (sideSheetInformationText != null ? sideSheetInformationText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsDetailsAndFaresPresentation(flightsDetailsAndFares=" + this.flightsDetailsAndFares + ", flightsFaresWrapper=" + this.flightsFaresWrapper + ", footer=" + this.footer + ", trigger=" + this.trigger + ", preloadedInfo=" + this.preloadedInfo + ", airlineTabs=" + this.airlineTabs + ", sideSheetInformationText=" + this.sideSheetInformationText + ")";
    }
}
