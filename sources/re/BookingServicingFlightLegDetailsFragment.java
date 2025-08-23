package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBadge;
import ge.EgdsGraphicText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingFlightLegDetailsFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001d!#BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001f\u0010'R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b$\u0010\u0012R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b%\u0010\u0012R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b(\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\"\u0010-¨\u0006."}, m122960d2 = {"Lre/o5;", "Lma/m0;", "Lre/o5$a;", "badge", "", "departureDate", "departureTime", "departureTimeAccessibilityMessage", "Lre/o5$b;", "flightInfo", "originAndDestination", "originAndDestinationAccessibilityMessage", "stopOverDetails", "Lre/o5$c;", "flightsDetailedJourneyInformation", "<init>", "(Lre/o5$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lre/o5$b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lre/o5$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/o5$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/o5$a;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "Lre/o5$b;", "()Lre/o5$b;", "i", "j", "k", "l", "Lre/o5$c;", "()Lre/o5$c;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.o5, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingFlightLegDetailsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Badge badge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String departureDate;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String departureTime;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String departureTimeAccessibilityMessage;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightInfo flightInfo;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String originAndDestination;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String originAndDestinationAccessibilityMessage;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String stopOverDetails;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final FlightsDetailedJourneyInformation flightsDetailedJourneyInformation;

    /* compiled from: BookingServicingFlightLegDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/o5$a;", "", "", "__typename", "Lge/s;", "egdsBadge", "<init>", "(Ljava/lang/String;Lge/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/s;", "()Lge/s;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.o5$a, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBadge egdsBadge;

        public Badge(@NotNull String __typename, @NotNull EgdsBadge egdsBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBadge, "egdsBadge");
            this.__typename = __typename;
            this.egdsBadge = egdsBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBadge getEgdsBadge() {
            return this.egdsBadge;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.egdsBadge, badge.egdsBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", egdsBadge=" + this.egdsBadge + ")";
        }
    }

    /* compiled from: BookingServicingFlightLegDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/o5$b;", "", "", "__typename", "Lge/c4;", "egdsGraphicText", "<init>", "(Ljava/lang/String;Lge/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c4;", "()Lge/c4;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.o5$b, reason: from toString */
    public static final /* data */ class FlightInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsGraphicText egdsGraphicText;

        public FlightInfo(@NotNull String __typename, @NotNull EgdsGraphicText egdsGraphicText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsGraphicText, "egdsGraphicText");
            this.__typename = __typename;
            this.egdsGraphicText = egdsGraphicText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsGraphicText getEgdsGraphicText() {
            return this.egdsGraphicText;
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
            if (!(other instanceof FlightInfo)) {
                return false;
            }
            FlightInfo flightInfo = (FlightInfo) other;
            return Intrinsics.m123810e(this.__typename, flightInfo.__typename) && Intrinsics.m123810e(this.egdsGraphicText, flightInfo.egdsGraphicText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsGraphicText.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightInfo(__typename=" + this.__typename + ", egdsGraphicText=" + this.egdsGraphicText + ")";
        }
    }

    /* compiled from: BookingServicingFlightLegDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/o5$c;", "", "", "__typename", "Lre/q8;", "bookingServicingJourneyDetailsExpandableFragment", "<init>", "(Ljava/lang/String;Lre/q8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/q8;", "()Lre/q8;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.o5$c, reason: from toString */
    public static final /* data */ class FlightsDetailedJourneyInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingJourneyDetailsExpandableFragment bookingServicingJourneyDetailsExpandableFragment;

        public FlightsDetailedJourneyInformation(@NotNull String __typename, @NotNull BookingServicingJourneyDetailsExpandableFragment bookingServicingJourneyDetailsExpandableFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingJourneyDetailsExpandableFragment, "bookingServicingJourneyDetailsExpandableFragment");
            this.__typename = __typename;
            this.bookingServicingJourneyDetailsExpandableFragment = bookingServicingJourneyDetailsExpandableFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingJourneyDetailsExpandableFragment getBookingServicingJourneyDetailsExpandableFragment() {
            return this.bookingServicingJourneyDetailsExpandableFragment;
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
            if (!(other instanceof FlightsDetailedJourneyInformation)) {
                return false;
            }
            FlightsDetailedJourneyInformation flightsDetailedJourneyInformation = (FlightsDetailedJourneyInformation) other;
            return Intrinsics.m123810e(this.__typename, flightsDetailedJourneyInformation.__typename) && Intrinsics.m123810e(this.bookingServicingJourneyDetailsExpandableFragment, flightsDetailedJourneyInformation.bookingServicingJourneyDetailsExpandableFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingJourneyDetailsExpandableFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsDetailedJourneyInformation(__typename=" + this.__typename + ", bookingServicingJourneyDetailsExpandableFragment=" + this.bookingServicingJourneyDetailsExpandableFragment + ")";
        }
    }

    public BookingServicingFlightLegDetailsFragment(Badge badge, @NotNull String departureDate, @NotNull String departureTime, @NotNull String departureTimeAccessibilityMessage, @NotNull FlightInfo flightInfo, @NotNull String originAndDestination, String str, String str2, FlightsDetailedJourneyInformation flightsDetailedJourneyInformation) {
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        Intrinsics.checkNotNullParameter(departureTime, "departureTime");
        Intrinsics.checkNotNullParameter(departureTimeAccessibilityMessage, "departureTimeAccessibilityMessage");
        Intrinsics.checkNotNullParameter(flightInfo, "flightInfo");
        Intrinsics.checkNotNullParameter(originAndDestination, "originAndDestination");
        this.badge = badge;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.departureTimeAccessibilityMessage = departureTimeAccessibilityMessage;
        this.flightInfo = flightInfo;
        this.originAndDestination = originAndDestination;
        this.originAndDestinationAccessibilityMessage = str;
        this.stopOverDetails = str2;
        this.flightsDetailedJourneyInformation = flightsDetailedJourneyInformation;
    }

    /* renamed from: a, reason: from getter */
    public final Badge getBadge() {
        return this.badge;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDepartureDate() {
        return this.departureDate;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDepartureTime() {
        return this.departureTime;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getDepartureTimeAccessibilityMessage() {
        return this.departureTimeAccessibilityMessage;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final FlightInfo getFlightInfo() {
        return this.flightInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingFlightLegDetailsFragment)) {
            return false;
        }
        BookingServicingFlightLegDetailsFragment bookingServicingFlightLegDetailsFragment = (BookingServicingFlightLegDetailsFragment) other;
        return Intrinsics.m123810e(this.badge, bookingServicingFlightLegDetailsFragment.badge) && Intrinsics.m123810e(this.departureDate, bookingServicingFlightLegDetailsFragment.departureDate) && Intrinsics.m123810e(this.departureTime, bookingServicingFlightLegDetailsFragment.departureTime) && Intrinsics.m123810e(this.departureTimeAccessibilityMessage, bookingServicingFlightLegDetailsFragment.departureTimeAccessibilityMessage) && Intrinsics.m123810e(this.flightInfo, bookingServicingFlightLegDetailsFragment.flightInfo) && Intrinsics.m123810e(this.originAndDestination, bookingServicingFlightLegDetailsFragment.originAndDestination) && Intrinsics.m123810e(this.originAndDestinationAccessibilityMessage, bookingServicingFlightLegDetailsFragment.originAndDestinationAccessibilityMessage) && Intrinsics.m123810e(this.stopOverDetails, bookingServicingFlightLegDetailsFragment.stopOverDetails) && Intrinsics.m123810e(this.flightsDetailedJourneyInformation, bookingServicingFlightLegDetailsFragment.flightsDetailedJourneyInformation);
    }

    /* renamed from: f, reason: from getter */
    public final FlightsDetailedJourneyInformation getFlightsDetailedJourneyInformation() {
        return this.flightsDetailedJourneyInformation;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getOriginAndDestination() {
        return this.originAndDestination;
    }

    /* renamed from: h, reason: from getter */
    public final String getOriginAndDestinationAccessibilityMessage() {
        return this.originAndDestinationAccessibilityMessage;
    }

    public int hashCode() {
        Badge badge = this.badge;
        int iHashCode = (((((((((((badge == null ? 0 : badge.hashCode()) * 31) + this.departureDate.hashCode()) * 31) + this.departureTime.hashCode()) * 31) + this.departureTimeAccessibilityMessage.hashCode()) * 31) + this.flightInfo.hashCode()) * 31) + this.originAndDestination.hashCode()) * 31;
        String str = this.originAndDestinationAccessibilityMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.stopOverDetails;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        FlightsDetailedJourneyInformation flightsDetailedJourneyInformation = this.flightsDetailedJourneyInformation;
        return iHashCode3 + (flightsDetailedJourneyInformation != null ? flightsDetailedJourneyInformation.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getStopOverDetails() {
        return this.stopOverDetails;
    }

    @NotNull
    public String toString() {
        return "BookingServicingFlightLegDetailsFragment(badge=" + this.badge + ", departureDate=" + this.departureDate + ", departureTime=" + this.departureTime + ", departureTimeAccessibilityMessage=" + this.departureTimeAccessibilityMessage + ", flightInfo=" + this.flightInfo + ", originAndDestination=" + this.originAndDestination + ", originAndDestinationAccessibilityMessage=" + this.originAndDestinationAccessibilityMessage + ", stopOverDetails=" + this.stopOverDetails + ", flightsDetailedJourneyInformation=" + this.flightsDetailedJourneyInformation + ")";
    }
}
