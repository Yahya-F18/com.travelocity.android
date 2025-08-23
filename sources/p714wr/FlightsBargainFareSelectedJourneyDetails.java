package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientSideAnalyticsList;
import p415lq.FlightsAction;
import p415lq.FlightsTextSection;

/* compiled from: FlightsBargainFareSelectedJourneyDetails.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u001a\u001c\u001e \"\u0018B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b\u0018\u0010\u001f¨\u0006%"}, m122960d2 = {"Lwr/z3;", "Lma/m0;", "Lwr/z3$a;", "changeFlight", "", "Lwr/z3$e;", "journeyHighlights", "Lwr/z3$c;", "flightsJourneyPolicies", "Lwr/z3$f;", "onViewedAnalyticsList", "<init>", "(Lwr/z3$a;Ljava/util/List;Lwr/z3$c;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwr/z3$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/z3$a;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lwr/z3$c;", "b", "()Lwr/z3$c;", "g", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.z3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBargainFareSelectedJourneyDetails implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ChangeFlight changeFlight;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyHighlight> journeyHighlights;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FlightsJourneyPolicies flightsJourneyPolicies;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<OnViewedAnalyticsList> onViewedAnalyticsList;

    /* compiled from: FlightsBargainFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/z3$a;", "", "", "__typename", "Llq/p1;", "flightsAction", "<init>", "(Ljava/lang/String;Llq/p1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/p1;", "()Llq/p1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.z3$a, reason: from toString */
    public static final /* data */ class ChangeFlight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAction flightsAction;

        public ChangeFlight(@NotNull String __typename, @NotNull FlightsAction flightsAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
            this.__typename = __typename;
            this.flightsAction = flightsAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAction getFlightsAction() {
            return this.flightsAction;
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
            if (!(other instanceof ChangeFlight)) {
                return false;
            }
            ChangeFlight changeFlight = (ChangeFlight) other;
            return Intrinsics.m123810e(this.__typename, changeFlight.__typename) && Intrinsics.m123810e(this.flightsAction, changeFlight.flightsAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeFlight(__typename=" + this.__typename + ", flightsAction=" + this.flightsAction + ")";
        }
    }

    /* compiled from: FlightsBargainFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/z3$b;", "", "", "__typename", "Llq/u9;", "flightsJourneyHeaders", "<init>", "(Ljava/lang/String;Llq/u9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/u9;", "()Llq/u9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.z3$b, reason: from toString */
    public static final /* data */ class FlightsJourneyHeaders {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p415lq.FlightsJourneyHeaders flightsJourneyHeaders;

        public FlightsJourneyHeaders(@NotNull String __typename, @NotNull p415lq.FlightsJourneyHeaders flightsJourneyHeaders) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneyHeaders, "flightsJourneyHeaders");
            this.__typename = __typename;
            this.flightsJourneyHeaders = flightsJourneyHeaders;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p415lq.FlightsJourneyHeaders getFlightsJourneyHeaders() {
            return this.flightsJourneyHeaders;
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
            if (!(other instanceof FlightsJourneyHeaders)) {
                return false;
            }
            FlightsJourneyHeaders flightsJourneyHeaders = (FlightsJourneyHeaders) other;
            return Intrinsics.m123810e(this.__typename, flightsJourneyHeaders.__typename) && Intrinsics.m123810e(this.flightsJourneyHeaders, flightsJourneyHeaders.flightsJourneyHeaders);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneyHeaders.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsJourneyHeaders(__typename=" + this.__typename + ", flightsJourneyHeaders=" + this.flightsJourneyHeaders + ")";
        }
    }

    /* compiled from: FlightsBargainFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/z3$c;", "", "", "__typename", "Llq/tf;", "flightsTextSection", "<init>", "(Ljava/lang/String;Llq/tf;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/tf;", "()Llq/tf;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.z3$c, reason: from toString */
    public static final /* data */ class FlightsJourneyPolicies {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsTextSection flightsTextSection;

        public FlightsJourneyPolicies(@NotNull String __typename, @NotNull FlightsTextSection flightsTextSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsTextSection, "flightsTextSection");
            this.__typename = __typename;
            this.flightsTextSection = flightsTextSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsTextSection getFlightsTextSection() {
            return this.flightsTextSection;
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
            if (!(other instanceof FlightsJourneyPolicies)) {
                return false;
            }
            FlightsJourneyPolicies flightsJourneyPolicies = (FlightsJourneyPolicies) other;
            return Intrinsics.m123810e(this.__typename, flightsJourneyPolicies.__typename) && Intrinsics.m123810e(this.flightsTextSection, flightsJourneyPolicies.flightsTextSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsTextSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsJourneyPolicies(__typename=" + this.__typename + ", flightsTextSection=" + this.flightsTextSection + ")";
        }
    }

    /* compiled from: FlightsBargainFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/z3$d;", "", "", "__typename", "Llq/qa;", "flightsJourneySummary", "<init>", "(Ljava/lang/String;Llq/qa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/qa;", "()Llq/qa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.z3$d, reason: from toString */
    public static final /* data */ class FlightsJourneySummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p415lq.FlightsJourneySummary flightsJourneySummary;

        public FlightsJourneySummary(@NotNull String __typename, @NotNull p415lq.FlightsJourneySummary flightsJourneySummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneySummary, "flightsJourneySummary");
            this.__typename = __typename;
            this.flightsJourneySummary = flightsJourneySummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p415lq.FlightsJourneySummary getFlightsJourneySummary() {
            return this.flightsJourneySummary;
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
            if (!(other instanceof FlightsJourneySummary)) {
                return false;
            }
            FlightsJourneySummary flightsJourneySummary = (FlightsJourneySummary) other;
            return Intrinsics.m123810e(this.__typename, flightsJourneySummary.__typename) && Intrinsics.m123810e(this.flightsJourneySummary, flightsJourneySummary.flightsJourneySummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneySummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsJourneySummary(__typename=" + this.__typename + ", flightsJourneySummary=" + this.flightsJourneySummary + ")";
        }
    }

    /* compiled from: FlightsBargainFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lwr/z3$e;", "", "Lwr/z3$b;", "flightsJourneyHeaders", "Lwr/z3$d;", "flightsJourneySummary", "<init>", "(Lwr/z3$b;Lwr/z3$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwr/z3$b;", "()Lwr/z3$b;", "b", "Lwr/z3$d;", "()Lwr/z3$d;", "getFlightsJourneySummary$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.z3$e, reason: from toString */
    public static final /* data */ class JourneyHighlight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneyHeaders flightsJourneyHeaders;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneySummary flightsJourneySummary;

        public JourneyHighlight(@NotNull FlightsJourneyHeaders flightsJourneyHeaders, @NotNull FlightsJourneySummary flightsJourneySummary) {
            Intrinsics.checkNotNullParameter(flightsJourneyHeaders, "flightsJourneyHeaders");
            Intrinsics.checkNotNullParameter(flightsJourneySummary, "flightsJourneySummary");
            this.flightsJourneyHeaders = flightsJourneyHeaders;
            this.flightsJourneySummary = flightsJourneySummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneyHeaders getFlightsJourneyHeaders() {
            return this.flightsJourneyHeaders;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final FlightsJourneySummary getFlightsJourneySummary() {
            return this.flightsJourneySummary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JourneyHighlight)) {
                return false;
            }
            JourneyHighlight journeyHighlight = (JourneyHighlight) other;
            return Intrinsics.m123810e(this.flightsJourneyHeaders, journeyHighlight.flightsJourneyHeaders) && Intrinsics.m123810e(this.flightsJourneySummary, journeyHighlight.flightsJourneySummary);
        }

        public int hashCode() {
            return (this.flightsJourneyHeaders.hashCode() * 31) + this.flightsJourneySummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyHighlight(flightsJourneyHeaders=" + this.flightsJourneyHeaders + ", flightsJourneySummary=" + this.flightsJourneySummary + ")";
        }
    }

    /* compiled from: FlightsBargainFareSelectedJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/z3$f;", "", "", "__typename", "Llq/p;", "clientSideAnalyticsList", "<init>", "(Ljava/lang/String;Llq/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/p;", "()Llq/p;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.z3$f, reason: from toString */
    public static final /* data */ class OnViewedAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalyticsList clientSideAnalyticsList;

        public OnViewedAnalyticsList(@NotNull String __typename, @NotNull ClientSideAnalyticsList clientSideAnalyticsList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalyticsList, "clientSideAnalyticsList");
            this.__typename = __typename;
            this.clientSideAnalyticsList = clientSideAnalyticsList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalyticsList getClientSideAnalyticsList() {
            return this.clientSideAnalyticsList;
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
            if (!(other instanceof OnViewedAnalyticsList)) {
                return false;
            }
            OnViewedAnalyticsList onViewedAnalyticsList = (OnViewedAnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, onViewedAnalyticsList.__typename) && Intrinsics.m123810e(this.clientSideAnalyticsList, onViewedAnalyticsList.clientSideAnalyticsList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalyticsList.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnViewedAnalyticsList(__typename=" + this.__typename + ", clientSideAnalyticsList=" + this.clientSideAnalyticsList + ")";
        }
    }

    public FlightsBargainFareSelectedJourneyDetails(@NotNull ChangeFlight changeFlight, @NotNull List<JourneyHighlight> journeyHighlights, FlightsJourneyPolicies flightsJourneyPolicies, List<OnViewedAnalyticsList> list) {
        Intrinsics.checkNotNullParameter(changeFlight, "changeFlight");
        Intrinsics.checkNotNullParameter(journeyHighlights, "journeyHighlights");
        this.changeFlight = changeFlight;
        this.journeyHighlights = journeyHighlights;
        this.flightsJourneyPolicies = flightsJourneyPolicies;
        this.onViewedAnalyticsList = list;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ChangeFlight getChangeFlight() {
        return this.changeFlight;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsJourneyPolicies getFlightsJourneyPolicies() {
        return this.flightsJourneyPolicies;
    }

    @NotNull
    /* renamed from: c */
    public final List<JourneyHighlight> m255595c() {
        return this.journeyHighlights;
    }

    /* renamed from: d */
    public final List<OnViewedAnalyticsList> m255596d() {
        return this.onViewedAnalyticsList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBargainFareSelectedJourneyDetails)) {
            return false;
        }
        FlightsBargainFareSelectedJourneyDetails flightsBargainFareSelectedJourneyDetails = (FlightsBargainFareSelectedJourneyDetails) other;
        return Intrinsics.m123810e(this.changeFlight, flightsBargainFareSelectedJourneyDetails.changeFlight) && Intrinsics.m123810e(this.journeyHighlights, flightsBargainFareSelectedJourneyDetails.journeyHighlights) && Intrinsics.m123810e(this.flightsJourneyPolicies, flightsBargainFareSelectedJourneyDetails.flightsJourneyPolicies) && Intrinsics.m123810e(this.onViewedAnalyticsList, flightsBargainFareSelectedJourneyDetails.onViewedAnalyticsList);
    }

    public int hashCode() {
        int iHashCode = ((this.changeFlight.hashCode() * 31) + this.journeyHighlights.hashCode()) * 31;
        FlightsJourneyPolicies flightsJourneyPolicies = this.flightsJourneyPolicies;
        int iHashCode2 = (iHashCode + (flightsJourneyPolicies == null ? 0 : flightsJourneyPolicies.hashCode())) * 31;
        List<OnViewedAnalyticsList> list = this.onViewedAnalyticsList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsBargainFareSelectedJourneyDetails(changeFlight=" + this.changeFlight + ", journeyHighlights=" + this.journeyHighlights + ", flightsJourneyPolicies=" + this.flightsJourneyPolicies + ", onViewedAnalyticsList=" + this.onViewedAnalyticsList + ")";
    }
}
