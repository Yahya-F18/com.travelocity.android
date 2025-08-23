package p714wr;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p415lq.FlightsFareChoiceInformation;

/* compiled from: FareJourneySummaryFragment.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001:\n\u001c\u001e+\")/\u001f%- BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b\u001c\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b4\u00105\u001a\u0004\b\u001f\u00103¨\u00066"}, m122960d2 = {"Lwr/s1;", "Lma/m0;", "", "title", GrowthMobileProviderImpl.MESSAGE, "Lwr/s1$d;", "detailsAndFares", "", "upsellNudgingFeatureEnabled", "Lwr/s1$g;", "flightsFareNudgeMessage", "Lwr/s1$a;", "additionalDetails", "Lwr/s1$c;", "details", "Lwr/s1$i;", "flightsSelectedJourneyAvailableFaresInformation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lwr/s1$d;ZLwr/s1$g;Lwr/s1$a;Lwr/s1$c;Lwr/s1$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", PhoneLaunchActivity.TAG, "Lwr/s1$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/s1$d;", "Z", "h", "()Z", "Lwr/s1$g;", "()Lwr/s1$g;", "i", "Lwr/s1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/s1$a;", "j", "Lwr/s1$c;", "b", "()Lwr/s1$c;", "k", "Lwr/s1$i;", "()Lwr/s1$i;", "getFlightsSelectedJourneyAvailableFaresInformation$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.s1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FareJourneySummaryFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final DetailsAndFares detailsAndFares;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean upsellNudgingFeatureEnabled;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final FlightsFareNudgeMessage flightsFareNudgeMessage;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final AdditionalDetails additionalDetails;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Details details;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final FlightsSelectedJourneyAvailableFaresInformation flightsSelectedJourneyAvailableFaresInformation;

    /* compiled from: FareJourneySummaryFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/s1$a;", "", "", "__typename", "Lwr/p4;", "flightsCategorizedList", "<init>", "(Ljava/lang/String;Lwr/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/p4;", "()Lwr/p4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.s1$a, reason: from toString */
    public static final /* data */ class AdditionalDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsCategorizedList flightsCategorizedList;

        public AdditionalDetails(@NotNull String __typename, @NotNull FlightsCategorizedList flightsCategorizedList) {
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
            if (!(other instanceof AdditionalDetails)) {
                return false;
            }
            AdditionalDetails additionalDetails = (AdditionalDetails) other;
            return Intrinsics.m123810e(this.__typename, additionalDetails.__typename) && Intrinsics.m123810e(this.flightsCategorizedList, additionalDetails.flightsCategorizedList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsCategorizedList.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdditionalDetails(__typename=" + this.__typename + ", flightsCategorizedList=" + this.flightsCategorizedList + ")";
        }
    }

    /* compiled from: FareJourneySummaryFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/s1$b;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.s1$b, reason: from toString */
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

    /* compiled from: FareJourneySummaryFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0017\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0016\u0010\u000eR&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b \u0010\u001c\u001a\u0004\b\u0019\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b\u001d\u0010\"¨\u0006#"}, m122960d2 = {"Lwr/s1$c;", "", "", "__typename", "displayAction", "accessibilityMessage", "", "Lwr/s1$b;", "analyticsList", "Lwr/s1$e;", "displayAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lwr/s1$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getAccessibilityMessage$annotations", "()V", "d", "Ljava/util/List;", "()Ljava/util/List;", "getAnalyticsList$annotations", "Lwr/s1$e;", "()Lwr/s1$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.s1$c, reason: from toString */
    public static final /* data */ class Details {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String displayAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibilityMessage;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AnalyticsList> analyticsList;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final DisplayAnalytics displayAnalytics;

        public Details(@NotNull String __typename, @NotNull String displayAction, String str, @NotNull List<AnalyticsList> analyticsList, DisplayAnalytics displayAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(displayAction, "displayAction");
            Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
            this.__typename = __typename;
            this.displayAction = displayAction;
            this.accessibilityMessage = str;
            this.analyticsList = analyticsList;
            this.displayAnalytics = displayAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityMessage() {
            return this.accessibilityMessage;
        }

        @NotNull
        /* renamed from: b */
        public final List<AnalyticsList> m255047b() {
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
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Details)) {
                return false;
            }
            Details details = (Details) other;
            return Intrinsics.m123810e(this.__typename, details.__typename) && Intrinsics.m123810e(this.displayAction, details.displayAction) && Intrinsics.m123810e(this.accessibilityMessage, details.accessibilityMessage) && Intrinsics.m123810e(this.analyticsList, details.analyticsList) && Intrinsics.m123810e(this.displayAnalytics, details.displayAnalytics);
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.displayAction.hashCode()) * 31;
            String str = this.accessibilityMessage;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.analyticsList.hashCode()) * 31;
            DisplayAnalytics displayAnalytics = this.displayAnalytics;
            return iHashCode2 + (displayAnalytics != null ? displayAnalytics.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Details(__typename=" + this.__typename + ", displayAction=" + this.displayAction + ", accessibilityMessage=" + this.accessibilityMessage + ", analyticsList=" + this.analyticsList + ", displayAnalytics=" + this.displayAnalytics + ")";
        }
    }

    /* compiled from: FareJourneySummaryFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/s1$d;", "", "", "__typename", "Lwr/k6;", "flightsDetailsAndFaresPresentation", "<init>", "(Ljava/lang/String;Lwr/k6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/k6;", "()Lwr/k6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.s1$d, reason: from toString */
    public static final /* data */ class DetailsAndFares {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation;

        public DetailsAndFares(@NotNull String __typename, @NotNull FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailsAndFaresPresentation, "flightsDetailsAndFaresPresentation");
            this.__typename = __typename;
            this.flightsDetailsAndFaresPresentation = flightsDetailsAndFaresPresentation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailsAndFaresPresentation getFlightsDetailsAndFaresPresentation() {
            return this.flightsDetailsAndFaresPresentation;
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
            if (!(other instanceof DetailsAndFares)) {
                return false;
            }
            DetailsAndFares detailsAndFares = (DetailsAndFares) other;
            return Intrinsics.m123810e(this.__typename, detailsAndFares.__typename) && Intrinsics.m123810e(this.flightsDetailsAndFaresPresentation, detailsAndFares.flightsDetailsAndFaresPresentation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailsAndFaresPresentation.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailsAndFares(__typename=" + this.__typename + ", flightsDetailsAndFaresPresentation=" + this.flightsDetailsAndFaresPresentation + ")";
        }
    }

    /* compiled from: FareJourneySummaryFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/s1$e;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.s1$e, reason: from toString */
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

    /* compiled from: FareJourneySummaryFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/s1$f;", "", "", "__typename", "Llq/c6;", "flightsFareChoiceInformation", "<init>", "(Ljava/lang/String;Llq/c6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/c6;", "()Llq/c6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.s1$f, reason: from toString */
    public static final /* data */ class FareChoiceInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsFareChoiceInformation flightsFareChoiceInformation;

        public FareChoiceInformation(@NotNull String __typename, @NotNull FlightsFareChoiceInformation flightsFareChoiceInformation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsFareChoiceInformation, "flightsFareChoiceInformation");
            this.__typename = __typename;
            this.flightsFareChoiceInformation = flightsFareChoiceInformation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsFareChoiceInformation getFlightsFareChoiceInformation() {
            return this.flightsFareChoiceInformation;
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
            if (!(other instanceof FareChoiceInformation)) {
                return false;
            }
            FareChoiceInformation fareChoiceInformation = (FareChoiceInformation) other;
            return Intrinsics.m123810e(this.__typename, fareChoiceInformation.__typename) && Intrinsics.m123810e(this.flightsFareChoiceInformation, fareChoiceInformation.flightsFareChoiceInformation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsFareChoiceInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "FareChoiceInformation(__typename=" + this.__typename + ", flightsFareChoiceInformation=" + this.flightsFareChoiceInformation + ")";
        }
    }

    /* compiled from: FareJourneySummaryFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/s1$g;", "", "", "__typename", "Lwr/v8;", "flightsIconAndLabelFragment", "<init>", "(Ljava/lang/String;Lwr/v8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/v8;", "()Lwr/v8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.s1$g, reason: from toString */
    public static final /* data */ class FlightsFareNudgeMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsIconAndLabelFragment flightsIconAndLabelFragment;

        public FlightsFareNudgeMessage(@NotNull String __typename, @NotNull FlightsIconAndLabelFragment flightsIconAndLabelFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsIconAndLabelFragment, "flightsIconAndLabelFragment");
            this.__typename = __typename;
            this.flightsIconAndLabelFragment = flightsIconAndLabelFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsIconAndLabelFragment getFlightsIconAndLabelFragment() {
            return this.flightsIconAndLabelFragment;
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
            if (!(other instanceof FlightsFareNudgeMessage)) {
                return false;
            }
            FlightsFareNudgeMessage flightsFareNudgeMessage = (FlightsFareNudgeMessage) other;
            return Intrinsics.m123810e(this.__typename, flightsFareNudgeMessage.__typename) && Intrinsics.m123810e(this.flightsIconAndLabelFragment, flightsFareNudgeMessage.flightsIconAndLabelFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsIconAndLabelFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsFareNudgeMessage(__typename=" + this.__typename + ", flightsIconAndLabelFragment=" + this.flightsIconAndLabelFragment + ")";
        }
    }

    /* compiled from: FareJourneySummaryFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/s1$h;", "", "", "__typename", "Llq/u9;", "flightsJourneyHeaders", "<init>", "(Ljava/lang/String;Llq/u9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/u9;", "()Llq/u9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.s1$h, reason: from toString */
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

    /* compiled from: FareJourneySummaryFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lwr/s1$i;", "", "", "openAccessibility", "Lwr/s1$h;", "flightsJourneyHeaders", "Lwr/s1$j;", "signInMessagingCard", "Lwr/s1$f;", "fareChoiceInformation", "<init>", "(Ljava/lang/String;Lwr/s1$h;Lwr/s1$j;Lwr/s1$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lwr/s1$h;", "()Lwr/s1$h;", "Lwr/s1$j;", "d", "()Lwr/s1$j;", "Lwr/s1$f;", "()Lwr/s1$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.s1$i, reason: from toString */
    public static final /* data */ class FlightsSelectedJourneyAvailableFaresInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String openAccessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneyHeaders flightsJourneyHeaders;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final SignInMessagingCard signInMessagingCard;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FareChoiceInformation fareChoiceInformation;

        public FlightsSelectedJourneyAvailableFaresInformation(@NotNull String openAccessibility, @NotNull FlightsJourneyHeaders flightsJourneyHeaders, SignInMessagingCard signInMessagingCard, @NotNull FareChoiceInformation fareChoiceInformation) {
            Intrinsics.checkNotNullParameter(openAccessibility, "openAccessibility");
            Intrinsics.checkNotNullParameter(flightsJourneyHeaders, "flightsJourneyHeaders");
            Intrinsics.checkNotNullParameter(fareChoiceInformation, "fareChoiceInformation");
            this.openAccessibility = openAccessibility;
            this.flightsJourneyHeaders = flightsJourneyHeaders;
            this.signInMessagingCard = signInMessagingCard;
            this.fareChoiceInformation = fareChoiceInformation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FareChoiceInformation getFareChoiceInformation() {
            return this.fareChoiceInformation;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final FlightsJourneyHeaders getFlightsJourneyHeaders() {
            return this.flightsJourneyHeaders;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getOpenAccessibility() {
            return this.openAccessibility;
        }

        /* renamed from: d, reason: from getter */
        public final SignInMessagingCard getSignInMessagingCard() {
            return this.signInMessagingCard;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsSelectedJourneyAvailableFaresInformation)) {
                return false;
            }
            FlightsSelectedJourneyAvailableFaresInformation flightsSelectedJourneyAvailableFaresInformation = (FlightsSelectedJourneyAvailableFaresInformation) other;
            return Intrinsics.m123810e(this.openAccessibility, flightsSelectedJourneyAvailableFaresInformation.openAccessibility) && Intrinsics.m123810e(this.flightsJourneyHeaders, flightsSelectedJourneyAvailableFaresInformation.flightsJourneyHeaders) && Intrinsics.m123810e(this.signInMessagingCard, flightsSelectedJourneyAvailableFaresInformation.signInMessagingCard) && Intrinsics.m123810e(this.fareChoiceInformation, flightsSelectedJourneyAvailableFaresInformation.fareChoiceInformation);
        }

        public int hashCode() {
            int iHashCode = ((this.openAccessibility.hashCode() * 31) + this.flightsJourneyHeaders.hashCode()) * 31;
            SignInMessagingCard signInMessagingCard = this.signInMessagingCard;
            return ((iHashCode + (signInMessagingCard == null ? 0 : signInMessagingCard.hashCode())) * 31) + this.fareChoiceInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsSelectedJourneyAvailableFaresInformation(openAccessibility=" + this.openAccessibility + ", flightsJourneyHeaders=" + this.flightsJourneyHeaders + ", signInMessagingCard=" + this.signInMessagingCard + ", fareChoiceInformation=" + this.fareChoiceInformation + ")";
        }
    }

    /* compiled from: FareJourneySummaryFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/s1$j;", "", "", "__typename", "Lwr/x0;", "eGDSStandardMessagingCardFragment", "<init>", "(Ljava/lang/String;Lwr/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/x0;", "()Lwr/x0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.s1$j, reason: from toString */
    public static final /* data */ class SignInMessagingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSStandardMessagingCardFragment eGDSStandardMessagingCardFragment;

        public SignInMessagingCard(@NotNull String __typename, @NotNull EGDSStandardMessagingCardFragment eGDSStandardMessagingCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSStandardMessagingCardFragment, "eGDSStandardMessagingCardFragment");
            this.__typename = __typename;
            this.eGDSStandardMessagingCardFragment = eGDSStandardMessagingCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSStandardMessagingCardFragment getEGDSStandardMessagingCardFragment() {
            return this.eGDSStandardMessagingCardFragment;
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
            if (!(other instanceof SignInMessagingCard)) {
                return false;
            }
            SignInMessagingCard signInMessagingCard = (SignInMessagingCard) other;
            return Intrinsics.m123810e(this.__typename, signInMessagingCard.__typename) && Intrinsics.m123810e(this.eGDSStandardMessagingCardFragment, signInMessagingCard.eGDSStandardMessagingCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSStandardMessagingCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignInMessagingCard(__typename=" + this.__typename + ", eGDSStandardMessagingCardFragment=" + this.eGDSStandardMessagingCardFragment + ")";
        }
    }

    public FareJourneySummaryFragment(@NotNull String title, @NotNull String message, DetailsAndFares detailsAndFares, boolean z14, FlightsFareNudgeMessage flightsFareNudgeMessage, AdditionalDetails additionalDetails, @NotNull Details details, FlightsSelectedJourneyAvailableFaresInformation flightsSelectedJourneyAvailableFaresInformation) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(details, "details");
        this.title = title;
        this.message = message;
        this.detailsAndFares = detailsAndFares;
        this.upsellNudgingFeatureEnabled = z14;
        this.flightsFareNudgeMessage = flightsFareNudgeMessage;
        this.additionalDetails = additionalDetails;
        this.details = details;
        this.flightsSelectedJourneyAvailableFaresInformation = flightsSelectedJourneyAvailableFaresInformation;
    }

    /* renamed from: a, reason: from getter */
    public final AdditionalDetails getAdditionalDetails() {
        return this.additionalDetails;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Details getDetails() {
        return this.details;
    }

    /* renamed from: c, reason: from getter */
    public final DetailsAndFares getDetailsAndFares() {
        return this.detailsAndFares;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsFareNudgeMessage getFlightsFareNudgeMessage() {
        return this.flightsFareNudgeMessage;
    }

    /* renamed from: e, reason: from getter */
    public final FlightsSelectedJourneyAvailableFaresInformation getFlightsSelectedJourneyAvailableFaresInformation() {
        return this.flightsSelectedJourneyAvailableFaresInformation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FareJourneySummaryFragment)) {
            return false;
        }
        FareJourneySummaryFragment fareJourneySummaryFragment = (FareJourneySummaryFragment) other;
        return Intrinsics.m123810e(this.title, fareJourneySummaryFragment.title) && Intrinsics.m123810e(this.message, fareJourneySummaryFragment.message) && Intrinsics.m123810e(this.detailsAndFares, fareJourneySummaryFragment.detailsAndFares) && this.upsellNudgingFeatureEnabled == fareJourneySummaryFragment.upsellNudgingFeatureEnabled && Intrinsics.m123810e(this.flightsFareNudgeMessage, fareJourneySummaryFragment.flightsFareNudgeMessage) && Intrinsics.m123810e(this.additionalDetails, fareJourneySummaryFragment.additionalDetails) && Intrinsics.m123810e(this.details, fareJourneySummaryFragment.details) && Intrinsics.m123810e(this.flightsSelectedJourneyAvailableFaresInformation, fareJourneySummaryFragment.flightsSelectedJourneyAvailableFaresInformation);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getUpsellNudgingFeatureEnabled() {
        return this.upsellNudgingFeatureEnabled;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.message.hashCode()) * 31;
        DetailsAndFares detailsAndFares = this.detailsAndFares;
        int iHashCode2 = (((iHashCode + (detailsAndFares == null ? 0 : detailsAndFares.hashCode())) * 31) + Boolean.hashCode(this.upsellNudgingFeatureEnabled)) * 31;
        FlightsFareNudgeMessage flightsFareNudgeMessage = this.flightsFareNudgeMessage;
        int iHashCode3 = (iHashCode2 + (flightsFareNudgeMessage == null ? 0 : flightsFareNudgeMessage.hashCode())) * 31;
        AdditionalDetails additionalDetails = this.additionalDetails;
        int iHashCode4 = (((iHashCode3 + (additionalDetails == null ? 0 : additionalDetails.hashCode())) * 31) + this.details.hashCode()) * 31;
        FlightsSelectedJourneyAvailableFaresInformation flightsSelectedJourneyAvailableFaresInformation = this.flightsSelectedJourneyAvailableFaresInformation;
        return iHashCode4 + (flightsSelectedJourneyAvailableFaresInformation != null ? flightsSelectedJourneyAvailableFaresInformation.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FareJourneySummaryFragment(title=" + this.title + ", message=" + this.message + ", detailsAndFares=" + this.detailsAndFares + ", upsellNudgingFeatureEnabled=" + this.upsellNudgingFeatureEnabled + ", flightsFareNudgeMessage=" + this.flightsFareNudgeMessage + ", additionalDetails=" + this.additionalDetails + ", details=" + this.details + ", flightsSelectedJourneyAvailableFaresInformation=" + this.flightsSelectedJourneyAvailableFaresInformation + ")";
    }
}
