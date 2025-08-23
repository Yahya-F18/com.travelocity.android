package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsExpandoPeekFragment;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.a41;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsFaresInformation.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001:\u00058\"$% Bu\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010\u0018R&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010!\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b,\u0010\u0018R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u001aR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b$\u00100R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b \u00103R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b(\u00106R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b7\u0010'\u001a\u0004\b8\u0010\u0018¨\u00069"}, m122960d2 = {"Lwr/w7;", "Lma/m0;", "", "Lwr/w7$a;", "currentDisplayAnalytics", "Lwr/w7$b;", "fares", "", "heading", "Lwr/w7$e;", "scrollAnalytics", "subheading", "", "totalFareCount", "Lmd0/a41;", "faresScrollDirection", "Lwr/w7$c;", "faresScrollAnalytics", "Lwr/w7$d;", "revealFaresToggle", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILmd0/a41;Lwr/w7$c;Lwr/w7$d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "h", "getScrollAnalytics$annotations", "()V", "i", "I", "j", "Lmd0/a41;", "()Lmd0/a41;", "k", "Lwr/w7$c;", "()Lwr/w7$c;", "l", "Lwr/w7$d;", "()Lwr/w7$d;", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.w7, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsFaresInformation implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CurrentDisplayAnalytic> currentDisplayAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Fare> fares;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ScrollAnalytic> scrollAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String subheading;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int totalFareCount;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final a41 faresScrollDirection;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final FaresScrollAnalytics faresScrollAnalytics;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final RevealFaresToggle revealFaresToggle;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* compiled from: FlightsFaresInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/w7$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.w7$a, reason: from toString */
    public static final /* data */ class CurrentDisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public CurrentDisplayAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof CurrentDisplayAnalytic)) {
                return false;
            }
            CurrentDisplayAnalytic currentDisplayAnalytic = (CurrentDisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, currentDisplayAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, currentDisplayAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CurrentDisplayAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightsFaresInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/w7$b;", "", "", "__typename", "Lwr/l7;", "flightsFareInformationCard", "<init>", "(Ljava/lang/String;Lwr/l7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/l7;", "()Lwr/l7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.w7$b, reason: from toString */
    public static final /* data */ class Fare {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsFareInformationCard flightsFareInformationCard;

        public Fare(@NotNull String __typename, @NotNull FlightsFareInformationCard flightsFareInformationCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsFareInformationCard, "flightsFareInformationCard");
            this.__typename = __typename;
            this.flightsFareInformationCard = flightsFareInformationCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsFareInformationCard getFlightsFareInformationCard() {
            return this.flightsFareInformationCard;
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
            if (!(other instanceof Fare)) {
                return false;
            }
            Fare fare = (Fare) other;
            return Intrinsics.m123810e(this.__typename, fare.__typename) && Intrinsics.m123810e(this.flightsFareInformationCard, fare.flightsFareInformationCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsFareInformationCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Fare(__typename=" + this.__typename + ", flightsFareInformationCard=" + this.flightsFareInformationCard + ")";
        }
    }

    /* compiled from: FlightsFaresInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/w7$c;", "", "", "__typename", "Lwr/d8;", "flightsFaresScrollAnalytics", "<init>", "(Ljava/lang/String;Lwr/d8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/d8;", "()Lwr/d8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.w7$c, reason: from toString */
    public static final /* data */ class FaresScrollAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsFaresScrollAnalytics flightsFaresScrollAnalytics;

        public FaresScrollAnalytics(@NotNull String __typename, @NotNull FlightsFaresScrollAnalytics flightsFaresScrollAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsFaresScrollAnalytics, "flightsFaresScrollAnalytics");
            this.__typename = __typename;
            this.flightsFaresScrollAnalytics = flightsFaresScrollAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsFaresScrollAnalytics getFlightsFaresScrollAnalytics() {
            return this.flightsFaresScrollAnalytics;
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
            if (!(other instanceof FaresScrollAnalytics)) {
                return false;
            }
            FaresScrollAnalytics faresScrollAnalytics = (FaresScrollAnalytics) other;
            return Intrinsics.m123810e(this.__typename, faresScrollAnalytics.__typename) && Intrinsics.m123810e(this.flightsFaresScrollAnalytics, faresScrollAnalytics.flightsFaresScrollAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsFaresScrollAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "FaresScrollAnalytics(__typename=" + this.__typename + ", flightsFaresScrollAnalytics=" + this.flightsFaresScrollAnalytics + ")";
        }
    }

    /* compiled from: FlightsFaresInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/w7$d;", "", "", "__typename", "Lge/m3;", "egdsExpandoPeekFragment", "<init>", "(Ljava/lang/String;Lge/m3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m3;", "()Lge/m3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.w7$d, reason: from toString */
    public static final /* data */ class RevealFaresToggle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsExpandoPeekFragment egdsExpandoPeekFragment;

        public RevealFaresToggle(@NotNull String __typename, @NotNull EgdsExpandoPeekFragment egdsExpandoPeekFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsExpandoPeekFragment, "egdsExpandoPeekFragment");
            this.__typename = __typename;
            this.egdsExpandoPeekFragment = egdsExpandoPeekFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsExpandoPeekFragment getEgdsExpandoPeekFragment() {
            return this.egdsExpandoPeekFragment;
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
            if (!(other instanceof RevealFaresToggle)) {
                return false;
            }
            RevealFaresToggle revealFaresToggle = (RevealFaresToggle) other;
            return Intrinsics.m123810e(this.__typename, revealFaresToggle.__typename) && Intrinsics.m123810e(this.egdsExpandoPeekFragment, revealFaresToggle.egdsExpandoPeekFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsExpandoPeekFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "RevealFaresToggle(__typename=" + this.__typename + ", egdsExpandoPeekFragment=" + this.egdsExpandoPeekFragment + ")";
        }
    }

    /* compiled from: FlightsFaresInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/w7$e;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.w7$e, reason: from toString */
    public static final /* data */ class ScrollAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ScrollAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ScrollAnalytic)) {
                return false;
            }
            ScrollAnalytic scrollAnalytic = (ScrollAnalytic) other;
            return Intrinsics.m123810e(this.__typename, scrollAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, scrollAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ScrollAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    public FlightsFaresInformation(@NotNull List<CurrentDisplayAnalytic> currentDisplayAnalytics, @NotNull List<Fare> fares, String str, @NotNull List<ScrollAnalytic> scrollAnalytics, String str2, int i14, a41 a41Var, FaresScrollAnalytics faresScrollAnalytics, RevealFaresToggle revealFaresToggle, String str3) {
        Intrinsics.checkNotNullParameter(currentDisplayAnalytics, "currentDisplayAnalytics");
        Intrinsics.checkNotNullParameter(fares, "fares");
        Intrinsics.checkNotNullParameter(scrollAnalytics, "scrollAnalytics");
        this.currentDisplayAnalytics = currentDisplayAnalytics;
        this.fares = fares;
        this.heading = str;
        this.scrollAnalytics = scrollAnalytics;
        this.subheading = str2;
        this.totalFareCount = i14;
        this.faresScrollDirection = a41Var;
        this.faresScrollAnalytics = faresScrollAnalytics;
        this.revealFaresToggle = revealFaresToggle;
        this.accessibility = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b */
    public final List<CurrentDisplayAnalytic> m255401b() {
        return this.currentDisplayAnalytics;
    }

    @NotNull
    /* renamed from: c */
    public final List<Fare> m255402c() {
        return this.fares;
    }

    /* renamed from: d, reason: from getter */
    public final FaresScrollAnalytics getFaresScrollAnalytics() {
        return this.faresScrollAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final a41 getFaresScrollDirection() {
        return this.faresScrollDirection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsFaresInformation)) {
            return false;
        }
        FlightsFaresInformation flightsFaresInformation = (FlightsFaresInformation) other;
        return Intrinsics.m123810e(this.currentDisplayAnalytics, flightsFaresInformation.currentDisplayAnalytics) && Intrinsics.m123810e(this.fares, flightsFaresInformation.fares) && Intrinsics.m123810e(this.heading, flightsFaresInformation.heading) && Intrinsics.m123810e(this.scrollAnalytics, flightsFaresInformation.scrollAnalytics) && Intrinsics.m123810e(this.subheading, flightsFaresInformation.subheading) && this.totalFareCount == flightsFaresInformation.totalFareCount && this.faresScrollDirection == flightsFaresInformation.faresScrollDirection && Intrinsics.m123810e(this.faresScrollAnalytics, flightsFaresInformation.faresScrollAnalytics) && Intrinsics.m123810e(this.revealFaresToggle, flightsFaresInformation.revealFaresToggle) && Intrinsics.m123810e(this.accessibility, flightsFaresInformation.accessibility);
    }

    /* renamed from: f, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: g, reason: from getter */
    public final RevealFaresToggle getRevealFaresToggle() {
        return this.revealFaresToggle;
    }

    @NotNull
    /* renamed from: h */
    public final List<ScrollAnalytic> m255407h() {
        return this.scrollAnalytics;
    }

    public int hashCode() {
        int iHashCode = ((this.currentDisplayAnalytics.hashCode() * 31) + this.fares.hashCode()) * 31;
        String str = this.heading;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.scrollAnalytics.hashCode()) * 31;
        String str2 = this.subheading;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.totalFareCount)) * 31;
        a41 a41Var = this.faresScrollDirection;
        int iHashCode4 = (iHashCode3 + (a41Var == null ? 0 : a41Var.hashCode())) * 31;
        FaresScrollAnalytics faresScrollAnalytics = this.faresScrollAnalytics;
        int iHashCode5 = (iHashCode4 + (faresScrollAnalytics == null ? 0 : faresScrollAnalytics.hashCode())) * 31;
        RevealFaresToggle revealFaresToggle = this.revealFaresToggle;
        int iHashCode6 = (iHashCode5 + (revealFaresToggle == null ? 0 : revealFaresToggle.hashCode())) * 31;
        String str3 = this.accessibility;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getSubheading() {
        return this.subheading;
    }

    /* renamed from: j, reason: from getter */
    public final int getTotalFareCount() {
        return this.totalFareCount;
    }

    @NotNull
    public String toString() {
        return "FlightsFaresInformation(currentDisplayAnalytics=" + this.currentDisplayAnalytics + ", fares=" + this.fares + ", heading=" + this.heading + ", scrollAnalytics=" + this.scrollAnalytics + ", subheading=" + this.subheading + ", totalFareCount=" + this.totalFareCount + ", faresScrollDirection=" + this.faresScrollDirection + ", faresScrollAnalytics=" + this.faresScrollAnalytics + ", revealFaresToggle=" + this.revealFaresToggle + ", accessibility=" + this.accessibility + ")";
    }
}
