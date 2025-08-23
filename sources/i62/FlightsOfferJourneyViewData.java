package i62;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsOfferJourney;
import p714wr.FlightsPhrase;

/* compiled from: FlightsOfferJourneyView.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b!\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u0012R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001a\u0010&R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b'\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b#\u0010\u0012¨\u0006)"}, m122960d2 = {"Li62/a;", "", "Lwr/tb;", "departureAndArrivalTime", "", "differentDayArrival", "departureAndArrivalLocations", "durationAndStops", "flightOperatedBy", "layoverInformation", "", "Lwr/bb$a;", "airlineList", "urgencyMessage", "hygieneAmenitiesMessage", "<init>", "(Lwr/tb;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwr/tb;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/tb;", "b", "Ljava/lang/String;", "d", "e", "getFlightOperatedBy", PhoneLaunchActivity.TAG, "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "i", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i62.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsOfferJourneyViewData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsPhrase departureAndArrivalTime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String differentDayArrival;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String departureAndArrivalLocations;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String durationAndStops;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String flightOperatedBy;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String layoverInformation;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsOfferJourney.AirlineList> airlineList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String urgencyMessage;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String hygieneAmenitiesMessage;

    public FlightsOfferJourneyViewData(@NotNull FlightsPhrase departureAndArrivalTime, String str, @NotNull String departureAndArrivalLocations, @NotNull String durationAndStops, String str2, String str3, @NotNull List<FlightsOfferJourney.AirlineList> airlineList, String str4, String str5) {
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
    public final List<FlightsOfferJourney.AirlineList> m99985a() {
        return this.airlineList;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDepartureAndArrivalLocations() {
        return this.departureAndArrivalLocations;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FlightsPhrase getDepartureAndArrivalTime() {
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
        if (!(other instanceof FlightsOfferJourneyViewData)) {
            return false;
        }
        FlightsOfferJourneyViewData flightsOfferJourneyViewData = (FlightsOfferJourneyViewData) other;
        return Intrinsics.m123810e(this.departureAndArrivalTime, flightsOfferJourneyViewData.departureAndArrivalTime) && Intrinsics.m123810e(this.differentDayArrival, flightsOfferJourneyViewData.differentDayArrival) && Intrinsics.m123810e(this.departureAndArrivalLocations, flightsOfferJourneyViewData.departureAndArrivalLocations) && Intrinsics.m123810e(this.durationAndStops, flightsOfferJourneyViewData.durationAndStops) && Intrinsics.m123810e(this.flightOperatedBy, flightsOfferJourneyViewData.flightOperatedBy) && Intrinsics.m123810e(this.layoverInformation, flightsOfferJourneyViewData.layoverInformation) && Intrinsics.m123810e(this.airlineList, flightsOfferJourneyViewData.airlineList) && Intrinsics.m123810e(this.urgencyMessage, flightsOfferJourneyViewData.urgencyMessage) && Intrinsics.m123810e(this.hygieneAmenitiesMessage, flightsOfferJourneyViewData.hygieneAmenitiesMessage);
    }

    /* renamed from: f, reason: from getter */
    public final String getHygieneAmenitiesMessage() {
        return this.hygieneAmenitiesMessage;
    }

    /* renamed from: g, reason: from getter */
    public final String getLayoverInformation() {
        return this.layoverInformation;
    }

    /* renamed from: h, reason: from getter */
    public final String getUrgencyMessage() {
        return this.urgencyMessage;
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

    @NotNull
    public String toString() {
        return "FlightsOfferJourneyViewData(departureAndArrivalTime=" + this.departureAndArrivalTime + ", differentDayArrival=" + this.differentDayArrival + ", departureAndArrivalLocations=" + this.departureAndArrivalLocations + ", durationAndStops=" + this.durationAndStops + ", flightOperatedBy=" + this.flightOperatedBy + ", layoverInformation=" + this.layoverInformation + ", airlineList=" + this.airlineList + ", urgencyMessage=" + this.urgencyMessage + ", hygieneAmenitiesMessage=" + this.hygieneAmenitiesMessage + ")";
    }
}
