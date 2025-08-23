package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsBargainFareSelectedJourneyDetails;
import p714wr.FlightsStandardFareSelectedJourneyDetails;

/* compiled from: FlightsInformationResponse.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001:\u000f6&D4<.2?B(*F0,9B\u0087\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b2\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b(\u00103\u001a\u0004\b4\u00105R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b&\u00101R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b*\u00108R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b6\u0010;R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b9\u0010>R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b.\u0010AR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006G"}, m122960d2 = {"Llq/t7;", "Lma/m0;", "Llq/t7$j;", "pageTitle", "Llq/t7$d;", "brandPolicies", "", "Llq/t7$c;", "banners", "Llq/t7$i;", "messagingCards", "Llq/t7$l;", "priceSummary", "Llq/t7$f;", "flightsSelectedJourneyDetails", "Llq/t7$g;", "freeCancellation", "Llq/t7$m;", "separateTicketBanner", "Llq/t7$n;", "serverErrorMessaging", "Llq/t7$h;", "hygieneAmenitiesPresentation", "Llq/t7$e;", "flightsInformationPriceMatchPromise", "<init>", "(Llq/t7$j;Llq/t7$d;Ljava/util/List;Ljava/util/List;Llq/t7$l;Ljava/util/List;Llq/t7$g;Llq/t7$m;Llq/t7$n;Llq/t7$h;Llq/t7$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llq/t7$j;", "h", "()Llq/t7$j;", "e", "Llq/t7$d;", "b", "()Llq/t7$d;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "g", "Llq/t7$l;", "i", "()Llq/t7$l;", "j", "Llq/t7$g;", "()Llq/t7$g;", "k", "Llq/t7$m;", "()Llq/t7$m;", "l", "Llq/t7$n;", "()Llq/t7$n;", "m", "Llq/t7$h;", "()Llq/t7$h;", "n", "Llq/t7$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/t7$e;", "o", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.t7, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsInformationResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PageTitle pageTitle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final BrandPolicies brandPolicies;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Banner> banners;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<MessagingCard> messagingCards;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final PriceSummary priceSummary;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<FlightsSelectedJourneyDetail> flightsSelectedJourneyDetails;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final FreeCancellation freeCancellation;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final SeparateTicketBanner separateTicketBanner;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final ServerErrorMessaging serverErrorMessaging;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final HygieneAmenitiesPresentation hygieneAmenitiesPresentation;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final FlightsInformationPriceMatchPromise flightsInformationPriceMatchPromise;

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/t7$a;", "", "", "__typename", "Llq/m2;", "flightsAirlineAmenityGroup", "<init>", "(Ljava/lang/String;Llq/m2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/m2;", "()Llq/m2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$a, reason: from toString */
    public static final /* data */ class AirlineAmenityGroup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAirlineAmenityGroup flightsAirlineAmenityGroup;

        public AirlineAmenityGroup(@NotNull String __typename, @NotNull FlightsAirlineAmenityGroup flightsAirlineAmenityGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAirlineAmenityGroup, "flightsAirlineAmenityGroup");
            this.__typename = __typename;
            this.flightsAirlineAmenityGroup = flightsAirlineAmenityGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAirlineAmenityGroup getFlightsAirlineAmenityGroup() {
            return this.flightsAirlineAmenityGroup;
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
            if (!(other instanceof AirlineAmenityGroup)) {
                return false;
            }
            AirlineAmenityGroup airlineAmenityGroup = (AirlineAmenityGroup) other;
            return Intrinsics.m123810e(this.__typename, airlineAmenityGroup.__typename) && Intrinsics.m123810e(this.flightsAirlineAmenityGroup, airlineAmenityGroup.flightsAirlineAmenityGroup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAirlineAmenityGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "AirlineAmenityGroup(__typename=" + this.__typename + ", flightsAirlineAmenityGroup=" + this.flightsAirlineAmenityGroup + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/t7$b;", "", "", "__typename", "Llq/tf;", "flightsTextSection", "<init>", "(Ljava/lang/String;Llq/tf;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/tf;", "()Llq/tf;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$b, reason: from toString */
    public static final /* data */ class AmenitiesAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsTextSection flightsTextSection;

        public AmenitiesAction(@NotNull String __typename, @NotNull FlightsTextSection flightsTextSection) {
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
            if (!(other instanceof AmenitiesAction)) {
                return false;
            }
            AmenitiesAction amenitiesAction = (AmenitiesAction) other;
            return Intrinsics.m123810e(this.__typename, amenitiesAction.__typename) && Intrinsics.m123810e(this.flightsTextSection, amenitiesAction.flightsTextSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsTextSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "AmenitiesAction(__typename=" + this.__typename + ", flightsTextSection=" + this.flightsTextSection + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/t7$c;", "", "", "__typename", "Llq/pc;", "flightsPlacard", "<init>", "(Ljava/lang/String;Llq/pc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/pc;", "()Llq/pc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$c, reason: from toString */
    public static final /* data */ class Banner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsPlacard flightsPlacard;

        public Banner(@NotNull String __typename, @NotNull FlightsPlacard flightsPlacard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsPlacard, "flightsPlacard");
            this.__typename = __typename;
            this.flightsPlacard = flightsPlacard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsPlacard getFlightsPlacard() {
            return this.flightsPlacard;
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
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return Intrinsics.m123810e(this.__typename, banner.__typename) && Intrinsics.m123810e(this.flightsPlacard, banner.flightsPlacard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsPlacard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Banner(__typename=" + this.__typename + ", flightsPlacard=" + this.flightsPlacard + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/t7$d;", "", "", "__typename", "Llq/tf;", "flightsTextSection", "<init>", "(Ljava/lang/String;Llq/tf;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/tf;", "()Llq/tf;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$d, reason: from toString */
    public static final /* data */ class BrandPolicies {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsTextSection flightsTextSection;

        public BrandPolicies(@NotNull String __typename, @NotNull FlightsTextSection flightsTextSection) {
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
            if (!(other instanceof BrandPolicies)) {
                return false;
            }
            BrandPolicies brandPolicies = (BrandPolicies) other;
            return Intrinsics.m123810e(this.__typename, brandPolicies.__typename) && Intrinsics.m123810e(this.flightsTextSection, brandPolicies.flightsTextSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsTextSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "BrandPolicies(__typename=" + this.__typename + ", flightsTextSection=" + this.flightsTextSection + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Llq/t7$e;", "", "Llq/t7$k;", "placementCard", "<init>", "(Llq/t7$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/t7$k;", "()Llq/t7$k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$e, reason: from toString */
    public static final /* data */ class FlightsInformationPriceMatchPromise {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final PlacementCard placementCard;

        public FlightsInformationPriceMatchPromise(PlacementCard placementCard) {
            this.placementCard = placementCard;
        }

        /* renamed from: a, reason: from getter */
        public final PlacementCard getPlacementCard() {
            return this.placementCard;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsInformationPriceMatchPromise) && Intrinsics.m123810e(this.placementCard, ((FlightsInformationPriceMatchPromise) other).placementCard);
        }

        public int hashCode() {
            PlacementCard placementCard = this.placementCard;
            if (placementCard == null) {
                return 0;
            }
            return placementCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsInformationPriceMatchPromise(placementCard=" + this.placementCard + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Llq/t7$f;", "", "", "__typename", "Lwr/ee;", "flightsStandardFareSelectedJourneyDetails", "Lwr/z3;", "flightsBargainFareSelectedJourneyDetails", "<init>", "(Ljava/lang/String;Lwr/ee;Lwr/z3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lwr/ee;", "()Lwr/ee;", "Lwr/z3;", "()Lwr/z3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$f, reason: from toString */
    public static final /* data */ class FlightsSelectedJourneyDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsStandardFareSelectedJourneyDetails flightsStandardFareSelectedJourneyDetails;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsBargainFareSelectedJourneyDetails flightsBargainFareSelectedJourneyDetails;

        public FlightsSelectedJourneyDetail(@NotNull String __typename, FlightsStandardFareSelectedJourneyDetails flightsStandardFareSelectedJourneyDetails, FlightsBargainFareSelectedJourneyDetails flightsBargainFareSelectedJourneyDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsStandardFareSelectedJourneyDetails = flightsStandardFareSelectedJourneyDetails;
            this.flightsBargainFareSelectedJourneyDetails = flightsBargainFareSelectedJourneyDetails;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsBargainFareSelectedJourneyDetails getFlightsBargainFareSelectedJourneyDetails() {
            return this.flightsBargainFareSelectedJourneyDetails;
        }

        /* renamed from: b, reason: from getter */
        public final FlightsStandardFareSelectedJourneyDetails getFlightsStandardFareSelectedJourneyDetails() {
            return this.flightsStandardFareSelectedJourneyDetails;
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
            if (!(other instanceof FlightsSelectedJourneyDetail)) {
                return false;
            }
            FlightsSelectedJourneyDetail flightsSelectedJourneyDetail = (FlightsSelectedJourneyDetail) other;
            return Intrinsics.m123810e(this.__typename, flightsSelectedJourneyDetail.__typename) && Intrinsics.m123810e(this.flightsStandardFareSelectedJourneyDetails, flightsSelectedJourneyDetail.flightsStandardFareSelectedJourneyDetails) && Intrinsics.m123810e(this.flightsBargainFareSelectedJourneyDetails, flightsSelectedJourneyDetail.flightsBargainFareSelectedJourneyDetails);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsStandardFareSelectedJourneyDetails flightsStandardFareSelectedJourneyDetails = this.flightsStandardFareSelectedJourneyDetails;
            int iHashCode2 = (iHashCode + (flightsStandardFareSelectedJourneyDetails == null ? 0 : flightsStandardFareSelectedJourneyDetails.hashCode())) * 31;
            FlightsBargainFareSelectedJourneyDetails flightsBargainFareSelectedJourneyDetails = this.flightsBargainFareSelectedJourneyDetails;
            return iHashCode2 + (flightsBargainFareSelectedJourneyDetails != null ? flightsBargainFareSelectedJourneyDetails.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsSelectedJourneyDetail(__typename=" + this.__typename + ", flightsStandardFareSelectedJourneyDetails=" + this.flightsStandardFareSelectedJourneyDetails + ", flightsBargainFareSelectedJourneyDetails=" + this.flightsBargainFareSelectedJourneyDetails + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/t7$g;", "", "", "__typename", "Llq/pc;", "flightsPlacard", "<init>", "(Ljava/lang/String;Llq/pc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/pc;", "()Llq/pc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$g, reason: from toString */
    public static final /* data */ class FreeCancellation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsPlacard flightsPlacard;

        public FreeCancellation(@NotNull String __typename, @NotNull FlightsPlacard flightsPlacard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsPlacard, "flightsPlacard");
            this.__typename = __typename;
            this.flightsPlacard = flightsPlacard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsPlacard getFlightsPlacard() {
            return this.flightsPlacard;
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
            if (!(other instanceof FreeCancellation)) {
                return false;
            }
            FreeCancellation freeCancellation = (FreeCancellation) other;
            return Intrinsics.m123810e(this.__typename, freeCancellation.__typename) && Intrinsics.m123810e(this.flightsPlacard, freeCancellation.flightsPlacard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsPlacard.hashCode();
        }

        @NotNull
        public String toString() {
            return "FreeCancellation(__typename=" + this.__typename + ", flightsPlacard=" + this.flightsPlacard + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Llq/t7$h;", "", "", "Llq/t7$a;", "airlineAmenityGroups", "", "disclaimerMessage", "Llq/t7$b;", "amenitiesAction", "<init>", "(Ljava/util/List;Ljava/lang/String;Llq/t7$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Llq/t7$b;", "()Llq/t7$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$h, reason: from toString */
    public static final /* data */ class HygieneAmenitiesPresentation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AirlineAmenityGroup> airlineAmenityGroups;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String disclaimerMessage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AmenitiesAction amenitiesAction;

        public HygieneAmenitiesPresentation(@NotNull List<AirlineAmenityGroup> airlineAmenityGroups, @NotNull String disclaimerMessage, AmenitiesAction amenitiesAction) {
            Intrinsics.checkNotNullParameter(airlineAmenityGroups, "airlineAmenityGroups");
            Intrinsics.checkNotNullParameter(disclaimerMessage, "disclaimerMessage");
            this.airlineAmenityGroups = airlineAmenityGroups;
            this.disclaimerMessage = disclaimerMessage;
            this.amenitiesAction = amenitiesAction;
        }

        @NotNull
        /* renamed from: a */
        public final List<AirlineAmenityGroup> m141761a() {
            return this.airlineAmenityGroups;
        }

        /* renamed from: b, reason: from getter */
        public final AmenitiesAction getAmenitiesAction() {
            return this.amenitiesAction;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getDisclaimerMessage() {
            return this.disclaimerMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HygieneAmenitiesPresentation)) {
                return false;
            }
            HygieneAmenitiesPresentation hygieneAmenitiesPresentation = (HygieneAmenitiesPresentation) other;
            return Intrinsics.m123810e(this.airlineAmenityGroups, hygieneAmenitiesPresentation.airlineAmenityGroups) && Intrinsics.m123810e(this.disclaimerMessage, hygieneAmenitiesPresentation.disclaimerMessage) && Intrinsics.m123810e(this.amenitiesAction, hygieneAmenitiesPresentation.amenitiesAction);
        }

        public int hashCode() {
            int iHashCode = ((this.airlineAmenityGroups.hashCode() * 31) + this.disclaimerMessage.hashCode()) * 31;
            AmenitiesAction amenitiesAction = this.amenitiesAction;
            return iHashCode + (amenitiesAction == null ? 0 : amenitiesAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "HygieneAmenitiesPresentation(airlineAmenityGroups=" + this.airlineAmenityGroups + ", disclaimerMessage=" + this.disclaimerMessage + ", amenitiesAction=" + this.amenitiesAction + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/t7$i;", "", "", "__typename", "Llq/pc;", "flightsPlacard", "<init>", "(Ljava/lang/String;Llq/pc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/pc;", "()Llq/pc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$i, reason: from toString */
    public static final /* data */ class MessagingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsPlacard flightsPlacard;

        public MessagingCard(@NotNull String __typename, @NotNull FlightsPlacard flightsPlacard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsPlacard, "flightsPlacard");
            this.__typename = __typename;
            this.flightsPlacard = flightsPlacard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsPlacard getFlightsPlacard() {
            return this.flightsPlacard;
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
            if (!(other instanceof MessagingCard)) {
                return false;
            }
            MessagingCard messagingCard = (MessagingCard) other;
            return Intrinsics.m123810e(this.__typename, messagingCard.__typename) && Intrinsics.m123810e(this.flightsPlacard, messagingCard.flightsPlacard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsPlacard.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessagingCard(__typename=" + this.__typename + ", flightsPlacard=" + this.flightsPlacard + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Llq/t7$j;", "", "Llq/t7$o;", "title", "<init>", "(Llq/t7$o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/t7$o;", "()Llq/t7$o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$j, reason: from toString */
    public static final /* data */ class PageTitle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Title title;

        public PageTitle(@NotNull Title title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PageTitle) && Intrinsics.m123810e(this.title, ((PageTitle) other).title);
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "PageTitle(title=" + this.title + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/t7$k;", "", "", "__typename", "Llq/ug;", "priceDropProtectionPresentation", "<init>", "(Ljava/lang/String;Llq/ug;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/ug;", "()Llq/ug;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$k, reason: from toString */
    public static final /* data */ class PlacementCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceDropProtectionPresentation priceDropProtectionPresentation;

        public PlacementCard(@NotNull String __typename, @NotNull PriceDropProtectionPresentation priceDropProtectionPresentation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(priceDropProtectionPresentation, "priceDropProtectionPresentation");
            this.__typename = __typename;
            this.priceDropProtectionPresentation = priceDropProtectionPresentation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PriceDropProtectionPresentation getPriceDropProtectionPresentation() {
            return this.priceDropProtectionPresentation;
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
            if (!(other instanceof PlacementCard)) {
                return false;
            }
            PlacementCard placementCard = (PlacementCard) other;
            return Intrinsics.m123810e(this.__typename, placementCard.__typename) && Intrinsics.m123810e(this.priceDropProtectionPresentation, placementCard.priceDropProtectionPresentation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.priceDropProtectionPresentation.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlacementCard(__typename=" + this.__typename + ", priceDropProtectionPresentation=" + this.priceDropProtectionPresentation + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/t7$l;", "", "", "__typename", "Llq/hd;", "flightsPriceSummary", "<init>", "(Ljava/lang/String;Llq/hd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/hd;", "()Llq/hd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$l, reason: from toString */
    public static final /* data */ class PriceSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsPriceSummary flightsPriceSummary;

        public PriceSummary(@NotNull String __typename, @NotNull FlightsPriceSummary flightsPriceSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsPriceSummary, "flightsPriceSummary");
            this.__typename = __typename;
            this.flightsPriceSummary = flightsPriceSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsPriceSummary getFlightsPriceSummary() {
            return this.flightsPriceSummary;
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
            if (!(other instanceof PriceSummary)) {
                return false;
            }
            PriceSummary priceSummary = (PriceSummary) other;
            return Intrinsics.m123810e(this.__typename, priceSummary.__typename) && Intrinsics.m123810e(this.flightsPriceSummary, priceSummary.flightsPriceSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsPriceSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceSummary(__typename=" + this.__typename + ", flightsPriceSummary=" + this.flightsPriceSummary + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/t7$m;", "", "", "__typename", "Llq/pc;", "flightsPlacard", "<init>", "(Ljava/lang/String;Llq/pc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/pc;", "()Llq/pc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$m, reason: from toString */
    public static final /* data */ class SeparateTicketBanner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsPlacard flightsPlacard;

        public SeparateTicketBanner(@NotNull String __typename, @NotNull FlightsPlacard flightsPlacard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsPlacard, "flightsPlacard");
            this.__typename = __typename;
            this.flightsPlacard = flightsPlacard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsPlacard getFlightsPlacard() {
            return this.flightsPlacard;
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
            if (!(other instanceof SeparateTicketBanner)) {
                return false;
            }
            SeparateTicketBanner separateTicketBanner = (SeparateTicketBanner) other;
            return Intrinsics.m123810e(this.__typename, separateTicketBanner.__typename) && Intrinsics.m123810e(this.flightsPlacard, separateTicketBanner.flightsPlacard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsPlacard.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeparateTicketBanner(__typename=" + this.__typename + ", flightsPlacard=" + this.flightsPlacard + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/t7$n;", "", "", "__typename", "Llq/f1;", "errorMessaging", "<init>", "(Ljava/lang/String;Llq/f1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/f1;", "()Llq/f1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$n, reason: from toString */
    public static final /* data */ class ServerErrorMessaging {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorMessaging errorMessaging;

        public ServerErrorMessaging(@NotNull String __typename, @NotNull ErrorMessaging errorMessaging) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(errorMessaging, "errorMessaging");
            this.__typename = __typename;
            this.errorMessaging = errorMessaging;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorMessaging getErrorMessaging() {
            return this.errorMessaging;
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
            if (!(other instanceof ServerErrorMessaging)) {
                return false;
            }
            ServerErrorMessaging serverErrorMessaging = (ServerErrorMessaging) other;
            return Intrinsics.m123810e(this.__typename, serverErrorMessaging.__typename) && Intrinsics.m123810e(this.errorMessaging, serverErrorMessaging.errorMessaging);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.errorMessaging.hashCode();
        }

        @NotNull
        public String toString() {
            return "ServerErrorMessaging(__typename=" + this.__typename + ", errorMessaging=" + this.errorMessaging + ")";
        }
    }

    /* compiled from: FlightsInformationResponse.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llq/t7$o;", "", "", "shortMessage", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.t7$o, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String shortMessage;

        public Title(String str) {
            this.shortMessage = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getShortMessage() {
            return this.shortMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Title) && Intrinsics.m123810e(this.shortMessage, ((Title) other).shortMessage);
        }

        public int hashCode() {
            String str = this.shortMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(shortMessage=" + this.shortMessage + ")";
        }
    }

    public FlightsInformationResponse(PageTitle pageTitle, BrandPolicies brandPolicies, List<Banner> list, List<MessagingCard> list2, PriceSummary priceSummary, List<FlightsSelectedJourneyDetail> list3, FreeCancellation freeCancellation, SeparateTicketBanner separateTicketBanner, ServerErrorMessaging serverErrorMessaging, HygieneAmenitiesPresentation hygieneAmenitiesPresentation, FlightsInformationPriceMatchPromise flightsInformationPriceMatchPromise) {
        this.pageTitle = pageTitle;
        this.brandPolicies = brandPolicies;
        this.banners = list;
        this.messagingCards = list2;
        this.priceSummary = priceSummary;
        this.flightsSelectedJourneyDetails = list3;
        this.freeCancellation = freeCancellation;
        this.separateTicketBanner = separateTicketBanner;
        this.serverErrorMessaging = serverErrorMessaging;
        this.hygieneAmenitiesPresentation = hygieneAmenitiesPresentation;
        this.flightsInformationPriceMatchPromise = flightsInformationPriceMatchPromise;
    }

    /* renamed from: a */
    public final List<Banner> m141736a() {
        return this.banners;
    }

    /* renamed from: b, reason: from getter */
    public final BrandPolicies getBrandPolicies() {
        return this.brandPolicies;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsInformationPriceMatchPromise getFlightsInformationPriceMatchPromise() {
        return this.flightsInformationPriceMatchPromise;
    }

    /* renamed from: d */
    public final List<FlightsSelectedJourneyDetail> m141739d() {
        return this.flightsSelectedJourneyDetails;
    }

    /* renamed from: e, reason: from getter */
    public final FreeCancellation getFreeCancellation() {
        return this.freeCancellation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsInformationResponse)) {
            return false;
        }
        FlightsInformationResponse flightsInformationResponse = (FlightsInformationResponse) other;
        return Intrinsics.m123810e(this.pageTitle, flightsInformationResponse.pageTitle) && Intrinsics.m123810e(this.brandPolicies, flightsInformationResponse.brandPolicies) && Intrinsics.m123810e(this.banners, flightsInformationResponse.banners) && Intrinsics.m123810e(this.messagingCards, flightsInformationResponse.messagingCards) && Intrinsics.m123810e(this.priceSummary, flightsInformationResponse.priceSummary) && Intrinsics.m123810e(this.flightsSelectedJourneyDetails, flightsInformationResponse.flightsSelectedJourneyDetails) && Intrinsics.m123810e(this.freeCancellation, flightsInformationResponse.freeCancellation) && Intrinsics.m123810e(this.separateTicketBanner, flightsInformationResponse.separateTicketBanner) && Intrinsics.m123810e(this.serverErrorMessaging, flightsInformationResponse.serverErrorMessaging) && Intrinsics.m123810e(this.hygieneAmenitiesPresentation, flightsInformationResponse.hygieneAmenitiesPresentation) && Intrinsics.m123810e(this.flightsInformationPriceMatchPromise, flightsInformationResponse.flightsInformationPriceMatchPromise);
    }

    /* renamed from: f, reason: from getter */
    public final HygieneAmenitiesPresentation getHygieneAmenitiesPresentation() {
        return this.hygieneAmenitiesPresentation;
    }

    /* renamed from: g */
    public final List<MessagingCard> m141742g() {
        return this.messagingCards;
    }

    /* renamed from: h, reason: from getter */
    public final PageTitle getPageTitle() {
        return this.pageTitle;
    }

    public int hashCode() {
        PageTitle pageTitle = this.pageTitle;
        int iHashCode = (pageTitle == null ? 0 : pageTitle.hashCode()) * 31;
        BrandPolicies brandPolicies = this.brandPolicies;
        int iHashCode2 = (iHashCode + (brandPolicies == null ? 0 : brandPolicies.hashCode())) * 31;
        List<Banner> list = this.banners;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<MessagingCard> list2 = this.messagingCards;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        PriceSummary priceSummary = this.priceSummary;
        int iHashCode5 = (iHashCode4 + (priceSummary == null ? 0 : priceSummary.hashCode())) * 31;
        List<FlightsSelectedJourneyDetail> list3 = this.flightsSelectedJourneyDetails;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        FreeCancellation freeCancellation = this.freeCancellation;
        int iHashCode7 = (iHashCode6 + (freeCancellation == null ? 0 : freeCancellation.hashCode())) * 31;
        SeparateTicketBanner separateTicketBanner = this.separateTicketBanner;
        int iHashCode8 = (iHashCode7 + (separateTicketBanner == null ? 0 : separateTicketBanner.hashCode())) * 31;
        ServerErrorMessaging serverErrorMessaging = this.serverErrorMessaging;
        int iHashCode9 = (iHashCode8 + (serverErrorMessaging == null ? 0 : serverErrorMessaging.hashCode())) * 31;
        HygieneAmenitiesPresentation hygieneAmenitiesPresentation = this.hygieneAmenitiesPresentation;
        int iHashCode10 = (iHashCode9 + (hygieneAmenitiesPresentation == null ? 0 : hygieneAmenitiesPresentation.hashCode())) * 31;
        FlightsInformationPriceMatchPromise flightsInformationPriceMatchPromise = this.flightsInformationPriceMatchPromise;
        return iHashCode10 + (flightsInformationPriceMatchPromise != null ? flightsInformationPriceMatchPromise.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final PriceSummary getPriceSummary() {
        return this.priceSummary;
    }

    /* renamed from: j, reason: from getter */
    public final SeparateTicketBanner getSeparateTicketBanner() {
        return this.separateTicketBanner;
    }

    /* renamed from: k, reason: from getter */
    public final ServerErrorMessaging getServerErrorMessaging() {
        return this.serverErrorMessaging;
    }

    @NotNull
    public String toString() {
        return "FlightsInformationResponse(pageTitle=" + this.pageTitle + ", brandPolicies=" + this.brandPolicies + ", banners=" + this.banners + ", messagingCards=" + this.messagingCards + ", priceSummary=" + this.priceSummary + ", flightsSelectedJourneyDetails=" + this.flightsSelectedJourneyDetails + ", freeCancellation=" + this.freeCancellation + ", separateTicketBanner=" + this.separateTicketBanner + ", serverErrorMessaging=" + this.serverErrorMessaging + ", hygieneAmenitiesPresentation=" + this.hygieneAmenitiesPresentation + ", flightsInformationPriceMatchPromise=" + this.flightsInformationPriceMatchPromise + ")";
    }
}
