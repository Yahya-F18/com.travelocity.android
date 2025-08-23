package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.l81;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p813zj.FlightsPriceDisplayFragment;

/* compiled from: FlightsBargainFareOffer.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001:\f\"(158,$0*/ 2B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b \u0010&R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b/\u0010\u0017R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b1\u0010\u0017R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b0\u00104R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b*\u00107R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b$\u0010:¨\u0006;"}, m122960d2 = {"Lwr/l3;", "Lma/m0;", "Lwr/l3$f;", "header", "Lwr/l3$c;", "description", "Lwr/l3$b;", "bargainPricingInformation", "Lwr/l3$k;", "priceDisplay", "", "bargainFareAccessibilityHeading", "bargainFareAccessibilityMessage", "Lwr/l3$l;", "selectOfferAction", "", "Lwr/l3$h;", "journeys", "Lwr/l3$e;", "flightsBargainOfferAnalytics", "<init>", "(Lwr/l3$f;Lwr/l3$c;Lwr/l3$b;Lwr/l3$k;Ljava/lang/String;Ljava/lang/String;Lwr/l3$l;Ljava/util/List;Lwr/l3$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwr/l3$f;", PhoneLaunchActivity.TAG, "()Lwr/l3$f;", "e", "Lwr/l3$c;", "()Lwr/l3$c;", "Lwr/l3$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/l3$b;", "g", "Lwr/l3$k;", "h", "()Lwr/l3$k;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", "b", "j", "Lwr/l3$l;", "()Lwr/l3$l;", "k", "Ljava/util/List;", "()Ljava/util/List;", "l", "Lwr/l3$e;", "()Lwr/l3$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.l3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBargainFareOffer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Header header;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Description description;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final BargainPricingInformation bargainPricingInformation;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final PriceDisplay priceDisplay;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String bargainFareAccessibilityHeading;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String bargainFareAccessibilityMessage;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final SelectOfferAction selectOfferAction;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Journey> journeys;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final FlightsBargainOfferAnalytics flightsBargainOfferAnalytics;

    /* compiled from: FlightsBargainFareOffer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/l3$a;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l3$a, reason: from toString */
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

    /* compiled from: FlightsBargainFareOffer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\t¨\u0006\u0018"}, m122960d2 = {"Lwr/l3$b;", "", "Lwr/l3$i;", "mainPrice", "", "tripType", "<init>", "(Lwr/l3$i;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwr/l3$i;", "()Lwr/l3$i;", "b", "Ljava/lang/String;", "getTripType$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l3$b, reason: from toString */
    public static final /* data */ class BargainPricingInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final MainPrice mainPrice;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String tripType;

        public BargainPricingInformation(@NotNull MainPrice mainPrice, String str) {
            Intrinsics.checkNotNullParameter(mainPrice, "mainPrice");
            this.mainPrice = mainPrice;
            this.tripType = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MainPrice getMainPrice() {
            return this.mainPrice;
        }

        /* renamed from: b, reason: from getter */
        public final String getTripType() {
            return this.tripType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BargainPricingInformation)) {
                return false;
            }
            BargainPricingInformation bargainPricingInformation = (BargainPricingInformation) other;
            return Intrinsics.m123810e(this.mainPrice, bargainPricingInformation.mainPrice) && Intrinsics.m123810e(this.tripType, bargainPricingInformation.tripType);
        }

        public int hashCode() {
            int iHashCode = this.mainPrice.hashCode() * 31;
            String str = this.tripType;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "BargainPricingInformation(mainPrice=" + this.mainPrice + ", tripType=" + this.tripType + ")";
        }
    }

    /* compiled from: FlightsBargainFareOffer.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwr/l3$c;", "", "", "completeText", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l3$c, reason: from toString */
    public static final /* data */ class Description {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String completeText;

        public Description(@NotNull String completeText) {
            Intrinsics.checkNotNullParameter(completeText, "completeText");
            this.completeText = completeText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCompleteText() {
            return this.completeText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Description) && Intrinsics.m123810e(this.completeText, ((Description) other).completeText);
        }

        public int hashCode() {
            return this.completeText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Description(completeText=" + this.completeText + ")";
        }
    }

    /* compiled from: FlightsBargainFareOffer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/l3$d;", "", "", "__typename", "Lwr/k6;", "flightsDetailsAndFaresPresentation", "<init>", "(Ljava/lang/String;Lwr/k6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/k6;", "()Lwr/k6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l3$d, reason: from toString */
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

    /* compiled from: FlightsBargainFareOffer.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lwr/l3$e;", "", "", "Lwr/l3$j;", "onCollapseAnalytics", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l3$e, reason: from toString */
    public static final /* data */ class FlightsBargainOfferAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<OnCollapseAnalytic> onCollapseAnalytics;

        public FlightsBargainOfferAnalytics(@NotNull List<OnCollapseAnalytic> onCollapseAnalytics) {
            Intrinsics.checkNotNullParameter(onCollapseAnalytics, "onCollapseAnalytics");
            this.onCollapseAnalytics = onCollapseAnalytics;
        }

        @NotNull
        /* renamed from: a */
        public final List<OnCollapseAnalytic> m254560a() {
            return this.onCollapseAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsBargainOfferAnalytics) && Intrinsics.m123810e(this.onCollapseAnalytics, ((FlightsBargainOfferAnalytics) other).onCollapseAnalytics);
        }

        public int hashCode() {
            return this.onCollapseAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsBargainOfferAnalytics(onCollapseAnalytics=" + this.onCollapseAnalytics + ")";
        }
    }

    /* compiled from: FlightsBargainFareOffer.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwr/l3$f;", "", "", "completeText", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l3$f, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String completeText;

        public Header(@NotNull String completeText) {
            Intrinsics.checkNotNullParameter(completeText, "completeText");
            this.completeText = completeText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCompleteText() {
            return this.completeText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Header) && Intrinsics.m123810e(this.completeText, ((Header) other).completeText);
        }

        public int hashCode() {
            return this.completeText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(completeText=" + this.completeText + ")";
        }
    }

    /* compiled from: FlightsBargainFareOffer.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lwr/l3$g;", "", "", "Lmd0/l81;", "styles", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l3$g, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<l81> styles;

        /* JADX WARN: Multi-variable type inference failed */
        public Item(@NotNull List<? extends l81> styles) {
            Intrinsics.checkNotNullParameter(styles, "styles");
            this.styles = styles;
        }

        @NotNull
        /* renamed from: a */
        public final List<l81> m254562a() {
            return this.styles;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Item) && Intrinsics.m123810e(this.styles, ((Item) other).styles);
        }

        public int hashCode() {
            return this.styles.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(styles=" + this.styles + ")";
        }
    }

    /* compiled from: FlightsBargainFareOffer.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwr/l3$h;", "", "Lwr/l3$d;", "detailsAndFares", "<init>", "(Lwr/l3$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwr/l3$d;", "()Lwr/l3$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l3$h, reason: from toString */
    public static final /* data */ class Journey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final DetailsAndFares detailsAndFares;

        public Journey(DetailsAndFares detailsAndFares) {
            this.detailsAndFares = detailsAndFares;
        }

        /* renamed from: a, reason: from getter */
        public final DetailsAndFares getDetailsAndFares() {
            return this.detailsAndFares;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Journey) && Intrinsics.m123810e(this.detailsAndFares, ((Journey) other).detailsAndFares);
        }

        public int hashCode() {
            DetailsAndFares detailsAndFares = this.detailsAndFares;
            if (detailsAndFares == null) {
                return 0;
            }
            return detailsAndFares.hashCode();
        }

        @NotNull
        public String toString() {
            return "Journey(detailsAndFares=" + this.detailsAndFares + ")";
        }
    }

    /* compiled from: FlightsBargainFareOffer.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lwr/l3$i;", "", "", "completeText", "", "Lwr/l3$g;", "items", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l3$i, reason: from toString */
    public static final /* data */ class MainPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String completeText;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Item> items;

        public MainPrice(@NotNull String completeText, @NotNull List<Item> items) {
            Intrinsics.checkNotNullParameter(completeText, "completeText");
            Intrinsics.checkNotNullParameter(items, "items");
            this.completeText = completeText;
            this.items = items;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCompleteText() {
            return this.completeText;
        }

        @NotNull
        /* renamed from: b */
        public final List<Item> m254565b() {
            return this.items;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MainPrice)) {
                return false;
            }
            MainPrice mainPrice = (MainPrice) other;
            return Intrinsics.m123810e(this.completeText, mainPrice.completeText) && Intrinsics.m123810e(this.items, mainPrice.items);
        }

        public int hashCode() {
            return (this.completeText.hashCode() * 31) + this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "MainPrice(completeText=" + this.completeText + ", items=" + this.items + ")";
        }
    }

    /* compiled from: FlightsBargainFareOffer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/l3$j;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l3$j, reason: from toString */
    public static final /* data */ class OnCollapseAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public OnCollapseAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof OnCollapseAnalytic)) {
                return false;
            }
            OnCollapseAnalytic onCollapseAnalytic = (OnCollapseAnalytic) other;
            return Intrinsics.m123810e(this.__typename, onCollapseAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, onCollapseAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnCollapseAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightsBargainFareOffer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/l3$k;", "", "", "__typename", "Lzj/o0;", "flightsPriceDisplayFragment", "<init>", "(Ljava/lang/String;Lzj/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/o0;", "()Lzj/o0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l3$k, reason: from toString */
    public static final /* data */ class PriceDisplay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsPriceDisplayFragment flightsPriceDisplayFragment;

        public PriceDisplay(@NotNull String __typename, @NotNull FlightsPriceDisplayFragment flightsPriceDisplayFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsPriceDisplayFragment, "flightsPriceDisplayFragment");
            this.__typename = __typename;
            this.flightsPriceDisplayFragment = flightsPriceDisplayFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsPriceDisplayFragment getFlightsPriceDisplayFragment() {
            return this.flightsPriceDisplayFragment;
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
            if (!(other instanceof PriceDisplay)) {
                return false;
            }
            PriceDisplay priceDisplay = (PriceDisplay) other;
            return Intrinsics.m123810e(this.__typename, priceDisplay.__typename) && Intrinsics.m123810e(this.flightsPriceDisplayFragment, priceDisplay.flightsPriceDisplayFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsPriceDisplayFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceDisplay(__typename=" + this.__typename + ", flightsPriceDisplayFragment=" + this.flightsPriceDisplayFragment + ")";
        }
    }

    /* compiled from: FlightsBargainFareOffer.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Lwr/l3$l;", "", "", "Lwr/l3$a;", "analyticsList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "getAnalyticsList$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.l3$l, reason: from toString */
    public static final /* data */ class SelectOfferAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AnalyticsList> analyticsList;

        public SelectOfferAction(@NotNull List<AnalyticsList> analyticsList) {
            Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
            this.analyticsList = analyticsList;
        }

        @NotNull
        /* renamed from: a */
        public final List<AnalyticsList> m254570a() {
            return this.analyticsList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectOfferAction) && Intrinsics.m123810e(this.analyticsList, ((SelectOfferAction) other).analyticsList);
        }

        public int hashCode() {
            return this.analyticsList.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectOfferAction(analyticsList=" + this.analyticsList + ")";
        }
    }

    public FlightsBargainFareOffer(@NotNull Header header, @NotNull Description description, BargainPricingInformation bargainPricingInformation, PriceDisplay priceDisplay, String str, @NotNull String bargainFareAccessibilityMessage, @NotNull SelectOfferAction selectOfferAction, @NotNull List<Journey> journeys, FlightsBargainOfferAnalytics flightsBargainOfferAnalytics) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(bargainFareAccessibilityMessage, "bargainFareAccessibilityMessage");
        Intrinsics.checkNotNullParameter(selectOfferAction, "selectOfferAction");
        Intrinsics.checkNotNullParameter(journeys, "journeys");
        this.header = header;
        this.description = description;
        this.bargainPricingInformation = bargainPricingInformation;
        this.priceDisplay = priceDisplay;
        this.bargainFareAccessibilityHeading = str;
        this.bargainFareAccessibilityMessage = bargainFareAccessibilityMessage;
        this.selectOfferAction = selectOfferAction;
        this.journeys = journeys;
        this.flightsBargainOfferAnalytics = flightsBargainOfferAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final String getBargainFareAccessibilityHeading() {
        return this.bargainFareAccessibilityHeading;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getBargainFareAccessibilityMessage() {
        return this.bargainFareAccessibilityMessage;
    }

    /* renamed from: c, reason: from getter */
    public final BargainPricingInformation getBargainPricingInformation() {
        return this.bargainPricingInformation;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Description getDescription() {
        return this.description;
    }

    /* renamed from: e, reason: from getter */
    public final FlightsBargainOfferAnalytics getFlightsBargainOfferAnalytics() {
        return this.flightsBargainOfferAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBargainFareOffer)) {
            return false;
        }
        FlightsBargainFareOffer flightsBargainFareOffer = (FlightsBargainFareOffer) other;
        return Intrinsics.m123810e(this.header, flightsBargainFareOffer.header) && Intrinsics.m123810e(this.description, flightsBargainFareOffer.description) && Intrinsics.m123810e(this.bargainPricingInformation, flightsBargainFareOffer.bargainPricingInformation) && Intrinsics.m123810e(this.priceDisplay, flightsBargainFareOffer.priceDisplay) && Intrinsics.m123810e(this.bargainFareAccessibilityHeading, flightsBargainFareOffer.bargainFareAccessibilityHeading) && Intrinsics.m123810e(this.bargainFareAccessibilityMessage, flightsBargainFareOffer.bargainFareAccessibilityMessage) && Intrinsics.m123810e(this.selectOfferAction, flightsBargainFareOffer.selectOfferAction) && Intrinsics.m123810e(this.journeys, flightsBargainFareOffer.journeys) && Intrinsics.m123810e(this.flightsBargainOfferAnalytics, flightsBargainFareOffer.flightsBargainOfferAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    @NotNull
    /* renamed from: g */
    public final List<Journey> m254550g() {
        return this.journeys;
    }

    /* renamed from: h, reason: from getter */
    public final PriceDisplay getPriceDisplay() {
        return this.priceDisplay;
    }

    public int hashCode() {
        int iHashCode = ((this.header.hashCode() * 31) + this.description.hashCode()) * 31;
        BargainPricingInformation bargainPricingInformation = this.bargainPricingInformation;
        int iHashCode2 = (iHashCode + (bargainPricingInformation == null ? 0 : bargainPricingInformation.hashCode())) * 31;
        PriceDisplay priceDisplay = this.priceDisplay;
        int iHashCode3 = (iHashCode2 + (priceDisplay == null ? 0 : priceDisplay.hashCode())) * 31;
        String str = this.bargainFareAccessibilityHeading;
        int iHashCode4 = (((((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.bargainFareAccessibilityMessage.hashCode()) * 31) + this.selectOfferAction.hashCode()) * 31) + this.journeys.hashCode()) * 31;
        FlightsBargainOfferAnalytics flightsBargainOfferAnalytics = this.flightsBargainOfferAnalytics;
        return iHashCode4 + (flightsBargainOfferAnalytics != null ? flightsBargainOfferAnalytics.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final SelectOfferAction getSelectOfferAction() {
        return this.selectOfferAction;
    }

    @NotNull
    public String toString() {
        return "FlightsBargainFareOffer(header=" + this.header + ", description=" + this.description + ", bargainPricingInformation=" + this.bargainPricingInformation + ", priceDisplay=" + this.priceDisplay + ", bargainFareAccessibilityHeading=" + this.bargainFareAccessibilityHeading + ", bargainFareAccessibilityMessage=" + this.bargainFareAccessibilityMessage + ", selectOfferAction=" + this.selectOfferAction + ", journeys=" + this.journeys + ", flightsBargainOfferAnalytics=" + this.flightsBargainOfferAnalytics + ")";
    }
}
