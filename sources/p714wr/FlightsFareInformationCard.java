package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextWrapper;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.FarePriceMatchPromisePresentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.cx0;
import org.jetbrains.annotations.NotNull;
import p415lq.FareActionFragment;

/* compiled from: FlightsFareInformationCard.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001:\tH-/36:4+1B½\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\t\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0002\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0002\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0002¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b3\u0010,\u001a\u0004\b4\u0010.R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010#R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b:\u0010<R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b=\u00107\u001a\u0004\b=\u00109R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b>\u00107\u001a\u0004\b?\u00109R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b@\u0010BR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u0015\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bE\u00105\u001a\u0004\bG\u0010#R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00028\u0006¢\u0006\f\n\u0004\bG\u0010,\u001a\u0004\bC\u0010.R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b?\u00105\u001a\u0004\b+\u0010#R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b8\u00105\u001a\u0004\bH\u0010#R\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bI\u0010,\u001a\u0004\b>\u0010.R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00028\u0006¢\u0006\f\n\u0004\bJ\u0010,\u001a\u0004\b3\u0010.R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00028\u0006¢\u0006\f\n\u0004\bK\u0010,\u001a\u0004\b/\u0010.¨\u0006L"}, m122960d2 = {"Lwr/l7;", "Lma/m0;", "", "Lwr/l7$a;", "action", "Lwr/l7$b;", Constants.HOTEL_FILTER_AMENITIES_KEY, "Lwr/l7$e;", "fareDetails", "", "featuredHeader", "", "isSponsored", "Lwr/l7$f;", "heading", "highlighted", "isPopularFare", "Lwr/l7$h;", "priceMatchPromise", "Lmd0/cx0;", "state", "__typename", "Lwr/l7$i;", "scrollAnalytics", "amenityHighlight", "accessibilityMessage", "Lwr/l7$g;", "journeyDetails", "Lwr/l7$d;", "collapsedStateScrollAnalytics", "Lwr/l7$c;", "collapseAnalytics", "<init>", "(Ljava/util/List;Lwr/l7$b;Ljava/util/List;Ljava/lang/String;ZLwr/l7$f;ZZLwr/l7$h;Lmd0/cx0;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", "Lwr/l7$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/l7$b;", PhoneLaunchActivity.TAG, "g", "Ljava/lang/String;", "h", "Z", "q", "()Z", "i", "Lwr/l7$f;", "()Lwr/l7$f;", "j", "k", "p", "l", "Lwr/l7$h;", "()Lwr/l7$h;", "m", "Lmd0/cx0;", "n", "()Lmd0/cx0;", "o", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "r", "s", "t", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.l7, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsFareInformationCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Action> action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Amenities amenities;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FareDetail> fareDetails;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String featuredHeader;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean isSponsored;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final Heading heading;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean highlighted;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean isPopularFare;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final PriceMatchPromise priceMatchPromise;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final cx0 state;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ScrollAnalytic> scrollAnalytics;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final String amenityHighlight;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final String accessibilityMessage;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final List<JourneyDetail> journeyDetails;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CollapsedStateScrollAnalytic> collapsedStateScrollAnalytics;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CollapseAnalytic> collapseAnalytics;

    /* compiled from: FlightsFareInformationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/l7$a;", "", "", "__typename", "Llq/h1;", "fareActionFragment", "<init>", "(Ljava/lang/String;Llq/h1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/h1;", "()Llq/h1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l7$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FareActionFragment fareActionFragment;

        public Action(@NotNull String __typename, @NotNull FareActionFragment fareActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(fareActionFragment, "fareActionFragment");
            this.__typename = __typename;
            this.fareActionFragment = fareActionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FareActionFragment getFareActionFragment() {
            return this.fareActionFragment;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.fareActionFragment, action.fareActionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.fareActionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", fareActionFragment=" + this.fareActionFragment + ")";
        }
    }

    /* compiled from: FlightsFareInformationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/l7$b;", "", "", "__typename", "Lwr/p4;", "flightsCategorizedList", "<init>", "(Ljava/lang/String;Lwr/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/p4;", "()Lwr/p4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l7$b, reason: from toString */
    public static final /* data */ class Amenities {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsCategorizedList flightsCategorizedList;

        public Amenities(@NotNull String __typename, @NotNull FlightsCategorizedList flightsCategorizedList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsCategorizedList, "flightsCategorizedList");
            this.__typename = __typename;
            this.flightsCategorizedList = flightsCategorizedList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsCategorizedList getFlightsCategorizedList() {
            return this.flightsCategorizedList;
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
            return Intrinsics.m123810e(this.__typename, amenities.__typename) && Intrinsics.m123810e(this.flightsCategorizedList, amenities.flightsCategorizedList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsCategorizedList.hashCode();
        }

        @NotNull
        public String toString() {
            return "Amenities(__typename=" + this.__typename + ", flightsCategorizedList=" + this.flightsCategorizedList + ")";
        }
    }

    /* compiled from: FlightsFareInformationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/l7$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l7$c, reason: from toString */
    public static final /* data */ class CollapseAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public CollapseAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof CollapseAnalytic)) {
                return false;
            }
            CollapseAnalytic collapseAnalytic = (CollapseAnalytic) other;
            return Intrinsics.m123810e(this.__typename, collapseAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, collapseAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CollapseAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightsFareInformationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/l7$d;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l7$d, reason: from toString */
    public static final /* data */ class CollapsedStateScrollAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public CollapsedStateScrollAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof CollapsedStateScrollAnalytic)) {
                return false;
            }
            CollapsedStateScrollAnalytic collapsedStateScrollAnalytic = (CollapsedStateScrollAnalytic) other;
            return Intrinsics.m123810e(this.__typename, collapsedStateScrollAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, collapsedStateScrollAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CollapsedStateScrollAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightsFareInformationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/l7$e;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l7$e, reason: from toString */
    public static final /* data */ class FareDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public FareDetail(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextWrapper, "egdsTextWrapper");
            this.__typename = __typename;
            this.egdsTextWrapper = egdsTextWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextWrapper getEgdsTextWrapper() {
            return this.egdsTextWrapper;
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
            if (!(other instanceof FareDetail)) {
                return false;
            }
            FareDetail fareDetail = (FareDetail) other;
            return Intrinsics.m123810e(this.__typename, fareDetail.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, fareDetail.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "FareDetail(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    /* compiled from: FlightsFareInformationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/l7$f;", "", "", "__typename", "Lwr/o1;", "fareHeading", "<init>", "(Ljava/lang/String;Lwr/o1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/o1;", "()Lwr/o1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l7$f, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FareHeading fareHeading;

        public Heading(@NotNull String __typename, @NotNull FareHeading fareHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(fareHeading, "fareHeading");
            this.__typename = __typename;
            this.fareHeading = fareHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FareHeading getFareHeading() {
            return this.fareHeading;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.fareHeading, heading.fareHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.fareHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", fareHeading=" + this.fareHeading + ")";
        }
    }

    /* compiled from: FlightsFareInformationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/l7$g;", "", "", "__typename", "Lwr/ca;", "flightsJourneyWithDetails", "<init>", "(Ljava/lang/String;Lwr/ca;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/ca;", "()Lwr/ca;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l7$g, reason: from toString */
    public static final /* data */ class JourneyDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneyWithDetails flightsJourneyWithDetails;

        public JourneyDetail(@NotNull String __typename, @NotNull FlightsJourneyWithDetails flightsJourneyWithDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneyWithDetails, "flightsJourneyWithDetails");
            this.__typename = __typename;
            this.flightsJourneyWithDetails = flightsJourneyWithDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneyWithDetails getFlightsJourneyWithDetails() {
            return this.flightsJourneyWithDetails;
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
            if (!(other instanceof JourneyDetail)) {
                return false;
            }
            JourneyDetail journeyDetail = (JourneyDetail) other;
            return Intrinsics.m123810e(this.__typename, journeyDetail.__typename) && Intrinsics.m123810e(this.flightsJourneyWithDetails, journeyDetail.flightsJourneyWithDetails);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneyWithDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyDetail(__typename=" + this.__typename + ", flightsJourneyWithDetails=" + this.flightsJourneyWithDetails + ")";
        }
    }

    /* compiled from: FlightsFareInformationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/l7$h;", "", "", "__typename", "Lke/q1;", "farePriceMatchPromisePresentation", "<init>", "(Ljava/lang/String;Lke/q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/q1;", "()Lke/q1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l7$h, reason: from toString */
    public static final /* data */ class PriceMatchPromise {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FarePriceMatchPromisePresentation farePriceMatchPromisePresentation;

        public PriceMatchPromise(@NotNull String __typename, @NotNull FarePriceMatchPromisePresentation farePriceMatchPromisePresentation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(farePriceMatchPromisePresentation, "farePriceMatchPromisePresentation");
            this.__typename = __typename;
            this.farePriceMatchPromisePresentation = farePriceMatchPromisePresentation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FarePriceMatchPromisePresentation getFarePriceMatchPromisePresentation() {
            return this.farePriceMatchPromisePresentation;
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
            if (!(other instanceof PriceMatchPromise)) {
                return false;
            }
            PriceMatchPromise priceMatchPromise = (PriceMatchPromise) other;
            return Intrinsics.m123810e(this.__typename, priceMatchPromise.__typename) && Intrinsics.m123810e(this.farePriceMatchPromisePresentation, priceMatchPromise.farePriceMatchPromisePresentation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.farePriceMatchPromisePresentation.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceMatchPromise(__typename=" + this.__typename + ", farePriceMatchPromisePresentation=" + this.farePriceMatchPromisePresentation + ")";
        }
    }

    /* compiled from: FlightsFareInformationCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/l7$i;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l7$i, reason: from toString */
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

    public FlightsFareInformationCard(@NotNull List<Action> action, @NotNull Amenities amenities, @NotNull List<FareDetail> fareDetails, String str, boolean z14, @NotNull Heading heading, boolean z15, boolean z16, PriceMatchPromise priceMatchPromise, @NotNull cx0 state, @NotNull String __typename, @NotNull List<ScrollAnalytic> scrollAnalytics, String str2, String str3, List<JourneyDetail> list, @NotNull List<CollapsedStateScrollAnalytic> collapsedStateScrollAnalytics, @NotNull List<CollapseAnalytic> collapseAnalytics) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(amenities, "amenities");
        Intrinsics.checkNotNullParameter(fareDetails, "fareDetails");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(scrollAnalytics, "scrollAnalytics");
        Intrinsics.checkNotNullParameter(collapsedStateScrollAnalytics, "collapsedStateScrollAnalytics");
        Intrinsics.checkNotNullParameter(collapseAnalytics, "collapseAnalytics");
        this.action = action;
        this.amenities = amenities;
        this.fareDetails = fareDetails;
        this.featuredHeader = str;
        this.isSponsored = z14;
        this.heading = heading;
        this.highlighted = z15;
        this.isPopularFare = z16;
        this.priceMatchPromise = priceMatchPromise;
        this.state = state;
        this.__typename = __typename;
        this.scrollAnalytics = scrollAnalytics;
        this.amenityHighlight = str2;
        this.accessibilityMessage = str3;
        this.journeyDetails = list;
        this.collapsedStateScrollAnalytics = collapsedStateScrollAnalytics;
        this.collapseAnalytics = collapseAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityMessage() {
        return this.accessibilityMessage;
    }

    @NotNull
    /* renamed from: b */
    public final List<Action> m254578b() {
        return this.action;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Amenities getAmenities() {
        return this.amenities;
    }

    /* renamed from: d, reason: from getter */
    public final String getAmenityHighlight() {
        return this.amenityHighlight;
    }

    @NotNull
    /* renamed from: e */
    public final List<CollapseAnalytic> m254581e() {
        return this.collapseAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsFareInformationCard)) {
            return false;
        }
        FlightsFareInformationCard flightsFareInformationCard = (FlightsFareInformationCard) other;
        return Intrinsics.m123810e(this.action, flightsFareInformationCard.action) && Intrinsics.m123810e(this.amenities, flightsFareInformationCard.amenities) && Intrinsics.m123810e(this.fareDetails, flightsFareInformationCard.fareDetails) && Intrinsics.m123810e(this.featuredHeader, flightsFareInformationCard.featuredHeader) && this.isSponsored == flightsFareInformationCard.isSponsored && Intrinsics.m123810e(this.heading, flightsFareInformationCard.heading) && this.highlighted == flightsFareInformationCard.highlighted && this.isPopularFare == flightsFareInformationCard.isPopularFare && Intrinsics.m123810e(this.priceMatchPromise, flightsFareInformationCard.priceMatchPromise) && this.state == flightsFareInformationCard.state && Intrinsics.m123810e(this.__typename, flightsFareInformationCard.__typename) && Intrinsics.m123810e(this.scrollAnalytics, flightsFareInformationCard.scrollAnalytics) && Intrinsics.m123810e(this.amenityHighlight, flightsFareInformationCard.amenityHighlight) && Intrinsics.m123810e(this.accessibilityMessage, flightsFareInformationCard.accessibilityMessage) && Intrinsics.m123810e(this.journeyDetails, flightsFareInformationCard.journeyDetails) && Intrinsics.m123810e(this.collapsedStateScrollAnalytics, flightsFareInformationCard.collapsedStateScrollAnalytics) && Intrinsics.m123810e(this.collapseAnalytics, flightsFareInformationCard.collapseAnalytics);
    }

    @NotNull
    /* renamed from: f */
    public final List<CollapsedStateScrollAnalytic> m254582f() {
        return this.collapsedStateScrollAnalytics;
    }

    @NotNull
    /* renamed from: g */
    public final List<FareDetail> m254583g() {
        return this.fareDetails;
    }

    /* renamed from: h, reason: from getter */
    public final String getFeaturedHeader() {
        return this.featuredHeader;
    }

    public int hashCode() {
        int iHashCode = ((((this.action.hashCode() * 31) + this.amenities.hashCode()) * 31) + this.fareDetails.hashCode()) * 31;
        String str = this.featuredHeader;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isSponsored)) * 31) + this.heading.hashCode()) * 31) + Boolean.hashCode(this.highlighted)) * 31) + Boolean.hashCode(this.isPopularFare)) * 31;
        PriceMatchPromise priceMatchPromise = this.priceMatchPromise;
        int iHashCode3 = (((((((iHashCode2 + (priceMatchPromise == null ? 0 : priceMatchPromise.hashCode())) * 31) + this.state.hashCode()) * 31) + this.__typename.hashCode()) * 31) + this.scrollAnalytics.hashCode()) * 31;
        String str2 = this.amenityHighlight;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessibilityMessage;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<JourneyDetail> list = this.journeyDetails;
        return ((((iHashCode5 + (list != null ? list.hashCode() : 0)) * 31) + this.collapsedStateScrollAnalytics.hashCode()) * 31) + this.collapseAnalytics.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getHighlighted() {
        return this.highlighted;
    }

    /* renamed from: k */
    public final List<JourneyDetail> m254587k() {
        return this.journeyDetails;
    }

    /* renamed from: l, reason: from getter */
    public final PriceMatchPromise getPriceMatchPromise() {
        return this.priceMatchPromise;
    }

    @NotNull
    /* renamed from: m */
    public final List<ScrollAnalytic> m254589m() {
        return this.scrollAnalytics;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final cx0 getState() {
        return this.state;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getIsPopularFare() {
        return this.isPopularFare;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getIsSponsored() {
        return this.isSponsored;
    }

    @NotNull
    public String toString() {
        return "FlightsFareInformationCard(action=" + this.action + ", amenities=" + this.amenities + ", fareDetails=" + this.fareDetails + ", featuredHeader=" + this.featuredHeader + ", isSponsored=" + this.isSponsored + ", heading=" + this.heading + ", highlighted=" + this.highlighted + ", isPopularFare=" + this.isPopularFare + ", priceMatchPromise=" + this.priceMatchPromise + ", state=" + this.state + ", __typename=" + this.__typename + ", scrollAnalytics=" + this.scrollAnalytics + ", amenityHighlight=" + this.amenityHighlight + ", accessibilityMessage=" + this.accessibilityMessage + ", journeyDetails=" + this.journeyDetails + ", collapsedStateScrollAnalytics=" + this.collapsedStateScrollAnalytics + ", collapseAnalytics=" + this.collapseAnalytics + ")";
    }
}
