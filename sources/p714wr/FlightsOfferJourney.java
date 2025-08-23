package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsGraphicText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsOfferJourney.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\"(B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\"\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b\u001f\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b!\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b$\u0010\u0012R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b%\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b#\u0010\u0012¨\u0006,"}, m122960d2 = {"Lwr/bb;", "Lma/m0;", "Lwr/bb$b;", "departureAndArrivalTime", "", "differentDayArrival", "departureAndArrivalLocations", "durationAndStops", "flightOperatedBy", "layoverInformation", "", "Lwr/bb$a;", "airlineList", "urgencyMessage", "hygieneAmenitiesMessage", "<init>", "(Lwr/bb$b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwr/bb$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/bb$b;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "g", "h", "i", "j", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.bb, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsOfferJourney implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final DepartureAndArrivalTime departureAndArrivalTime;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String differentDayArrival;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String departureAndArrivalLocations;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String durationAndStops;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String flightOperatedBy;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String layoverInformation;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AirlineList> airlineList;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String urgencyMessage;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String hygieneAmenitiesMessage;

    /* compiled from: FlightsOfferJourney.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/bb$a;", "", "", "__typename", "Lge/c4;", "egdsGraphicText", "<init>", "(Ljava/lang/String;Lge/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c4;", "()Lge/c4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.bb$a, reason: from toString */
    public static final /* data */ class AirlineList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsGraphicText egdsGraphicText;

        public AirlineList(@NotNull String __typename, @NotNull EgdsGraphicText egdsGraphicText) {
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
            if (!(other instanceof AirlineList)) {
                return false;
            }
            AirlineList airlineList = (AirlineList) other;
            return Intrinsics.m123810e(this.__typename, airlineList.__typename) && Intrinsics.m123810e(this.egdsGraphicText, airlineList.egdsGraphicText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsGraphicText.hashCode();
        }

        @NotNull
        public String toString() {
            return "AirlineList(__typename=" + this.__typename + ", egdsGraphicText=" + this.egdsGraphicText + ")";
        }
    }

    /* compiled from: FlightsOfferJourney.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/bb$b;", "", "", "__typename", "Lwr/tb;", "flightsPhrase", "<init>", "(Ljava/lang/String;Lwr/tb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/tb;", "()Lwr/tb;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.bb$b, reason: from toString */
    public static final /* data */ class DepartureAndArrivalTime {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsPhrase flightsPhrase;

        public DepartureAndArrivalTime(@NotNull String __typename, @NotNull FlightsPhrase flightsPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsPhrase, "flightsPhrase");
            this.__typename = __typename;
            this.flightsPhrase = flightsPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsPhrase getFlightsPhrase() {
            return this.flightsPhrase;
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
            if (!(other instanceof DepartureAndArrivalTime)) {
                return false;
            }
            DepartureAndArrivalTime departureAndArrivalTime = (DepartureAndArrivalTime) other;
            return Intrinsics.m123810e(this.__typename, departureAndArrivalTime.__typename) && Intrinsics.m123810e(this.flightsPhrase, departureAndArrivalTime.flightsPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "DepartureAndArrivalTime(__typename=" + this.__typename + ", flightsPhrase=" + this.flightsPhrase + ")";
        }
    }

    public FlightsOfferJourney(@NotNull DepartureAndArrivalTime departureAndArrivalTime, String str, @NotNull String departureAndArrivalLocations, @NotNull String durationAndStops, String str2, String str3, @NotNull List<AirlineList> airlineList, String str4, String str5) {
        Intrinsics.checkNotNullParameter(departureAndArrivalTime, "departureAndArrivalTime");
        Intrinsics.checkNotNullParameter(departureAndArrivalLocations, "departureAndArrivalLocations");
        Intrinsics.checkNotNullParameter(durationAndStops, "durationAndStops");
        Intrinsics.checkNotNullParameter(airlineList, "airlineList");
        this.departureAndArrivalTime = departureAndArrivalTime;
        this.differentDayArrival = str;
        this.departureAndArrivalLocations = departureAndArrivalLocations;
        this.durationAndStops = durationAndStops;
        this.flightOperatedBy = str2;
        this.layoverInformation = str3;
        this.airlineList = airlineList;
        this.urgencyMessage = str4;
        this.hygieneAmenitiesMessage = str5;
    }

    @NotNull
    /* renamed from: a */
    public final List<AirlineList> m253753a() {
        return this.airlineList;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDepartureAndArrivalLocations() {
        return this.departureAndArrivalLocations;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DepartureAndArrivalTime getDepartureAndArrivalTime() {
        return this.departureAndArrivalTime;
    }

    /* renamed from: d, reason: from getter */
    public final String getDifferentDayArrival() {
        return this.differentDayArrival;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getDurationAndStops() {
        return this.durationAndStops;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOfferJourney)) {
            return false;
        }
        FlightsOfferJourney flightsOfferJourney = (FlightsOfferJourney) other;
        return Intrinsics.m123810e(this.departureAndArrivalTime, flightsOfferJourney.departureAndArrivalTime) && Intrinsics.m123810e(this.differentDayArrival, flightsOfferJourney.differentDayArrival) && Intrinsics.m123810e(this.departureAndArrivalLocations, flightsOfferJourney.departureAndArrivalLocations) && Intrinsics.m123810e(this.durationAndStops, flightsOfferJourney.durationAndStops) && Intrinsics.m123810e(this.flightOperatedBy, flightsOfferJourney.flightOperatedBy) && Intrinsics.m123810e(this.layoverInformation, flightsOfferJourney.layoverInformation) && Intrinsics.m123810e(this.airlineList, flightsOfferJourney.airlineList) && Intrinsics.m123810e(this.urgencyMessage, flightsOfferJourney.urgencyMessage) && Intrinsics.m123810e(this.hygieneAmenitiesMessage, flightsOfferJourney.hygieneAmenitiesMessage);
    }

    /* renamed from: f, reason: from getter */
    public final String getFlightOperatedBy() {
        return this.flightOperatedBy;
    }

    /* renamed from: g, reason: from getter */
    public final String getHygieneAmenitiesMessage() {
        return this.hygieneAmenitiesMessage;
    }

    /* renamed from: h, reason: from getter */
    public final String getLayoverInformation() {
        return this.layoverInformation;
    }

    public int hashCode() {
        int iHashCode = this.departureAndArrivalTime.hashCode() * 31;
        String str = this.differentDayArrival;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.departureAndArrivalLocations.hashCode()) * 31) + this.durationAndStops.hashCode()) * 31;
        String str2 = this.flightOperatedBy;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.layoverInformation;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.airlineList.hashCode()) * 31;
        String str4 = this.urgencyMessage;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.hygieneAmenitiesMessage;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getUrgencyMessage() {
        return this.urgencyMessage;
    }

    @NotNull
    public String toString() {
        return "FlightsOfferJourney(departureAndArrivalTime=" + this.departureAndArrivalTime + ", differentDayArrival=" + this.differentDayArrival + ", departureAndArrivalLocations=" + this.departureAndArrivalLocations + ", durationAndStops=" + this.durationAndStops + ", flightOperatedBy=" + this.flightOperatedBy + ", layoverInformation=" + this.layoverInformation + ", airlineList=" + this.airlineList + ", urgencyMessage=" + this.urgencyMessage + ", hygieneAmenitiesMessage=" + this.hygieneAmenitiesMessage + ")";
    }
}
