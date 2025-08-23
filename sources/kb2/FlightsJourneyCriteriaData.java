package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import za2.DateData;

/* compiled from: FlightSearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010\u001e¨\u0006!"}, m122960d2 = {"Lkb2/r;", "", "Lza2/f;", "arrivalDate", "departureDate", "", "destination", "Lkb2/a;", "destinationAirportLocationType", "origin", "originAirportLocationType", "<init>", "(Lza2/f;Lza2/f;Ljava/lang/String;Lkb2/a;Ljava/lang/String;Lkb2/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lza2/f;", "()Lza2/f;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Lkb2/a;", "()Lkb2/a;", "e", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.r, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsJourneyCriteriaData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final DateData arrivalDate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateData departureDate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String destination;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EnumC39042a destinationAirportLocationType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String origin;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EnumC39042a originAirportLocationType;

    public FlightsJourneyCriteriaData(DateData dateData, @NotNull DateData departureDate, @NotNull String destination, EnumC39042a enumC39042a, @NotNull String origin, EnumC39042a enumC39042a2) {
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.arrivalDate = dateData;
        this.departureDate = departureDate;
        this.destination = destination;
        this.destinationAirportLocationType = enumC39042a;
        this.origin = origin;
        this.originAirportLocationType = enumC39042a2;
    }

    /* renamed from: a, reason: from getter */
    public final DateData getArrivalDate() {
        return this.arrivalDate;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DateData getDepartureDate() {
        return this.departureDate;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    /* renamed from: d, reason: from getter */
    public final EnumC39042a getDestinationAirportLocationType() {
        return this.destinationAirportLocationType;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneyCriteriaData)) {
            return false;
        }
        FlightsJourneyCriteriaData flightsJourneyCriteriaData = (FlightsJourneyCriteriaData) other;
        return Intrinsics.m123810e(this.arrivalDate, flightsJourneyCriteriaData.arrivalDate) && Intrinsics.m123810e(this.departureDate, flightsJourneyCriteriaData.departureDate) && Intrinsics.m123810e(this.destination, flightsJourneyCriteriaData.destination) && this.destinationAirportLocationType == flightsJourneyCriteriaData.destinationAirportLocationType && Intrinsics.m123810e(this.origin, flightsJourneyCriteriaData.origin) && this.originAirportLocationType == flightsJourneyCriteriaData.originAirportLocationType;
    }

    /* renamed from: f, reason: from getter */
    public final EnumC39042a getOriginAirportLocationType() {
        return this.originAirportLocationType;
    }

    public int hashCode() {
        DateData dateData = this.arrivalDate;
        int iHashCode = (((((dateData == null ? 0 : dateData.hashCode()) * 31) + this.departureDate.hashCode()) * 31) + this.destination.hashCode()) * 31;
        EnumC39042a enumC39042a = this.destinationAirportLocationType;
        int iHashCode2 = (((iHashCode + (enumC39042a == null ? 0 : enumC39042a.hashCode())) * 31) + this.origin.hashCode()) * 31;
        EnumC39042a enumC39042a2 = this.originAirportLocationType;
        return iHashCode2 + (enumC39042a2 != null ? enumC39042a2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsJourneyCriteriaData(arrivalDate=" + this.arrivalDate + ", departureDate=" + this.departureDate + ", destination=" + this.destination + ", destinationAirportLocationType=" + this.destinationAirportLocationType + ", origin=" + this.origin + ", originAirportLocationType=" + this.originAirportLocationType + ")";
    }
}
