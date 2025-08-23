package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.oz0;
import md0.qz0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsAction.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001:\u0007.)2$1,'Bs\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u001bR&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010+\u001a\u0004\b.\u0010/R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b2\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b,\u00105R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b1\u00108R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b;\u0010=\u001a\u0004\b'\u0010>R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b9\u0010AR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b6\u0010DR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b3\u0010G¨\u0006H"}, m122960d2 = {"Llq/p1;", "Lma/m0;", "Llq/p1$b;", "displayAnalytics", "", "accessibilityMessage", "", "Llq/p1$a;", "analyticsList", "displayAction", "Llq/p1$c;", "flightsDetailCriteria", "Llq/p1$d;", "journeySearchCriteria", "Lmd0/qz0;", "type", "Lmd0/oz0;", "displayType", "Llq/p1$g;", "stepIndicator", "Llq/p1$f;", FlightsConstants.SHOPPING_CONTEXT, "Llq/p1$e;", "relativeURI", "<init>", "(Llq/p1$b;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Llq/p1$c;Llq/p1$d;Lmd0/qz0;Lmd0/oz0;Llq/p1$g;Llq/p1$f;Llq/p1$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llq/p1$b;", "()Llq/p1$b;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getAccessibilityMessage$annotations", "()V", PhoneLaunchActivity.TAG, "Ljava/util/List;", "b", "()Ljava/util/List;", "getAnalyticsList$annotations", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Llq/p1$c;", "()Llq/p1$c;", "i", "Llq/p1$d;", "()Llq/p1$d;", "j", "Lmd0/qz0;", "k", "()Lmd0/qz0;", "Lmd0/oz0;", "()Lmd0/oz0;", "l", "Llq/p1$g;", "()Llq/p1$g;", "m", "Llq/p1$f;", "()Llq/p1$f;", "n", "Llq/p1$e;", "()Llq/p1$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.p1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DisplayAnalytics displayAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibilityMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AnalyticsList> analyticsList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String displayAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final FlightsDetailCriteria flightsDetailCriteria;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final JourneySearchCriteria journeySearchCriteria;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final qz0 type;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final oz0 displayType;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final StepIndicator stepIndicator;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final ShoppingContext shoppingContext;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final RelativeURI relativeURI;

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/p1$a;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.p1$a, reason: from toString */
    public static final /* data */ class AnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public AnalyticsList(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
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
            if (!(other instanceof AnalyticsList)) {
                return false;
            }
            AnalyticsList analyticsList = (AnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, analyticsList.__typename) && Intrinsics.m123810e(this.flightsAnalytics, analyticsList.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsList(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/p1$b;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.p1$b, reason: from toString */
    public static final /* data */ class DisplayAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public DisplayAnalytics(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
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
            if (!(other instanceof DisplayAnalytics)) {
                return false;
            }
            DisplayAnalytics displayAnalytics = (DisplayAnalytics) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytics.__typename) && Intrinsics.m123810e(this.flightsAnalytics, displayAnalytics.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytics(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llq/p1$c;", "", "", "journeyContinuationId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.p1$c, reason: from toString */
    public static final /* data */ class FlightsDetailCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String journeyContinuationId;

        public FlightsDetailCriteria(@NotNull String journeyContinuationId) {
            Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
            this.journeyContinuationId = journeyContinuationId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getJourneyContinuationId() {
            return this.journeyContinuationId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsDetailCriteria) && Intrinsics.m123810e(this.journeyContinuationId, ((FlightsDetailCriteria) other).journeyContinuationId);
        }

        public int hashCode() {
            return this.journeyContinuationId.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsDetailCriteria(journeyContinuationId=" + this.journeyContinuationId + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/p1$d;", "", "", "__typename", "Llq/aa;", "flightsJourneySearchCriteria", "<init>", "(Ljava/lang/String;Llq/aa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/aa;", "()Llq/aa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.p1$d, reason: from toString */
    public static final /* data */ class JourneySearchCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneySearchCriteria flightsJourneySearchCriteria;

        public JourneySearchCriteria(@NotNull String __typename, @NotNull FlightsJourneySearchCriteria flightsJourneySearchCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneySearchCriteria, "flightsJourneySearchCriteria");
            this.__typename = __typename;
            this.flightsJourneySearchCriteria = flightsJourneySearchCriteria;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneySearchCriteria getFlightsJourneySearchCriteria() {
            return this.flightsJourneySearchCriteria;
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
            if (!(other instanceof JourneySearchCriteria)) {
                return false;
            }
            JourneySearchCriteria journeySearchCriteria = (JourneySearchCriteria) other;
            return Intrinsics.m123810e(this.__typename, journeySearchCriteria.__typename) && Intrinsics.m123810e(this.flightsJourneySearchCriteria, journeySearchCriteria.flightsJourneySearchCriteria);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneySearchCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneySearchCriteria(__typename=" + this.__typename + ", flightsJourneySearchCriteria=" + this.flightsJourneySearchCriteria + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Llq/p1$e;", "", "", "relativePath", "value", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.p1$e, reason: from toString */
    public static final /* data */ class RelativeURI {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String relativePath;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public RelativeURI(@NotNull String relativePath, @NotNull String value, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.relativePath = relativePath;
            this.value = value;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getRelativePath() {
            return this.relativePath;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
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
            if (!(other instanceof RelativeURI)) {
                return false;
            }
            RelativeURI relativeURI = (RelativeURI) other;
            return Intrinsics.m123810e(this.relativePath, relativeURI.relativePath) && Intrinsics.m123810e(this.value, relativeURI.value) && Intrinsics.m123810e(this.__typename, relativeURI.__typename);
        }

        public int hashCode() {
            return (((this.relativePath.hashCode() * 31) + this.value.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "RelativeURI(relativePath=" + this.relativePath + ", value=" + this.value + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/p1$f;", "", "", "__typename", "Lzj/w4;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Lzj/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w4;", "()Lzj/w4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.p1$f, reason: from toString */
    public static final /* data */ class ShoppingContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p813zj.ShoppingContext shoppingContext;

        public ShoppingContext(@NotNull String __typename, @NotNull p813zj.ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p813zj.ShoppingContext getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof ShoppingContext)) {
                return false;
            }
            ShoppingContext shoppingContext = (ShoppingContext) other;
            return Intrinsics.m123810e(this.__typename, shoppingContext.__typename) && Intrinsics.m123810e(this.shoppingContext, shoppingContext.shoppingContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llq/p1$g;", "", "", "journeyContinuationId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.p1$g, reason: from toString */
    public static final /* data */ class StepIndicator {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String journeyContinuationId;

        public StepIndicator(@NotNull String journeyContinuationId) {
            Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
            this.journeyContinuationId = journeyContinuationId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getJourneyContinuationId() {
            return this.journeyContinuationId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StepIndicator) && Intrinsics.m123810e(this.journeyContinuationId, ((StepIndicator) other).journeyContinuationId);
        }

        public int hashCode() {
            return this.journeyContinuationId.hashCode();
        }

        @NotNull
        public String toString() {
            return "StepIndicator(journeyContinuationId=" + this.journeyContinuationId + ")";
        }
    }

    public FlightsAction(DisplayAnalytics displayAnalytics, String str, @NotNull List<AnalyticsList> analyticsList, @NotNull String displayAction, FlightsDetailCriteria flightsDetailCriteria, JourneySearchCriteria journeySearchCriteria, @NotNull qz0 type, @NotNull oz0 displayType, StepIndicator stepIndicator, ShoppingContext shoppingContext, RelativeURI relativeURI) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        Intrinsics.checkNotNullParameter(displayAction, "displayAction");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(displayType, "displayType");
        this.displayAnalytics = displayAnalytics;
        this.accessibilityMessage = str;
        this.analyticsList = analyticsList;
        this.displayAction = displayAction;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.journeySearchCriteria = journeySearchCriteria;
        this.type = type;
        this.displayType = displayType;
        this.stepIndicator = stepIndicator;
        this.shoppingContext = shoppingContext;
        this.relativeURI = relativeURI;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityMessage() {
        return this.accessibilityMessage;
    }

    @NotNull
    /* renamed from: b */
    public final List<AnalyticsList> m141397b() {
        return this.analyticsList;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDisplayAction() {
        return this.displayAction;
    }

    /* renamed from: d, reason: from getter */
    public final DisplayAnalytics getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final oz0 getDisplayType() {
        return this.displayType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsAction)) {
            return false;
        }
        FlightsAction flightsAction = (FlightsAction) other;
        return Intrinsics.m123810e(this.displayAnalytics, flightsAction.displayAnalytics) && Intrinsics.m123810e(this.accessibilityMessage, flightsAction.accessibilityMessage) && Intrinsics.m123810e(this.analyticsList, flightsAction.analyticsList) && Intrinsics.m123810e(this.displayAction, flightsAction.displayAction) && Intrinsics.m123810e(this.flightsDetailCriteria, flightsAction.flightsDetailCriteria) && Intrinsics.m123810e(this.journeySearchCriteria, flightsAction.journeySearchCriteria) && this.type == flightsAction.type && this.displayType == flightsAction.displayType && Intrinsics.m123810e(this.stepIndicator, flightsAction.stepIndicator) && Intrinsics.m123810e(this.shoppingContext, flightsAction.shoppingContext) && Intrinsics.m123810e(this.relativeURI, flightsAction.relativeURI);
    }

    /* renamed from: f, reason: from getter */
    public final FlightsDetailCriteria getFlightsDetailCriteria() {
        return this.flightsDetailCriteria;
    }

    /* renamed from: g, reason: from getter */
    public final JourneySearchCriteria getJourneySearchCriteria() {
        return this.journeySearchCriteria;
    }

    /* renamed from: h, reason: from getter */
    public final RelativeURI getRelativeURI() {
        return this.relativeURI;
    }

    public int hashCode() {
        DisplayAnalytics displayAnalytics = this.displayAnalytics;
        int iHashCode = (displayAnalytics == null ? 0 : displayAnalytics.hashCode()) * 31;
        String str = this.accessibilityMessage;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.analyticsList.hashCode()) * 31) + this.displayAction.hashCode()) * 31;
        FlightsDetailCriteria flightsDetailCriteria = this.flightsDetailCriteria;
        int iHashCode3 = (iHashCode2 + (flightsDetailCriteria == null ? 0 : flightsDetailCriteria.hashCode())) * 31;
        JourneySearchCriteria journeySearchCriteria = this.journeySearchCriteria;
        int iHashCode4 = (((((iHashCode3 + (journeySearchCriteria == null ? 0 : journeySearchCriteria.hashCode())) * 31) + this.type.hashCode()) * 31) + this.displayType.hashCode()) * 31;
        StepIndicator stepIndicator = this.stepIndicator;
        int iHashCode5 = (iHashCode4 + (stepIndicator == null ? 0 : stepIndicator.hashCode())) * 31;
        ShoppingContext shoppingContext = this.shoppingContext;
        int iHashCode6 = (iHashCode5 + (shoppingContext == null ? 0 : shoppingContext.hashCode())) * 31;
        RelativeURI relativeURI = this.relativeURI;
        return iHashCode6 + (relativeURI != null ? relativeURI.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final ShoppingContext getShoppingContext() {
        return this.shoppingContext;
    }

    /* renamed from: j, reason: from getter */
    public final StepIndicator getStepIndicator() {
        return this.stepIndicator;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final qz0 getType() {
        return this.type;
    }

    @NotNull
    public String toString() {
        return "FlightsAction(displayAnalytics=" + this.displayAnalytics + ", accessibilityMessage=" + this.accessibilityMessage + ", analyticsList=" + this.analyticsList + ", displayAction=" + this.displayAction + ", flightsDetailCriteria=" + this.flightsDetailCriteria + ", journeySearchCriteria=" + this.journeySearchCriteria + ", type=" + this.type + ", displayType=" + this.displayType + ", stepIndicator=" + this.stepIndicator + ", shoppingContext=" + this.shoppingContext + ", relativeURI=" + this.relativeURI + ")";
    }
}
