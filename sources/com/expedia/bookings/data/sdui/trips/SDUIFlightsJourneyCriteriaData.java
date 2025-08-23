package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIDate;
import com.expedia.bookings.data.sdui.SDUIDate$$serializer;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;

/* compiled from: SDUIFlightSearchCriteriaData.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000276B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fBW\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b#\u0010\"JR\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u001cJ\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b/\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b1\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b2\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b4\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b5\u0010\"¨\u00068"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData;", "", "", "origin", "destination", "Lcom/expedia/bookings/data/sdui/SDUIDate;", "arrivalDate", "departureDate", "Lcom/expedia/bookings/data/sdui/trips/SDUIAirportLocationTypeEnum;", "originAirportLocationType", "destinationAirportLocationType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIDate;Lcom/expedia/bookings/data/sdui/SDUIDate;Lcom/expedia/bookings/data/sdui/trips/SDUIAirportLocationTypeEnum;Lcom/expedia/bookings/data/sdui/trips/SDUIAirportLocationTypeEnum;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIDate;Lcom/expedia/bookings/data/sdui/SDUIDate;Lcom/expedia/bookings/data/sdui/trips/SDUIAirportLocationTypeEnum;Lcom/expedia/bookings/data/sdui/trips/SDUIAirportLocationTypeEnum;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/expedia/bookings/data/sdui/SDUIDate;", "component4", "component5", "()Lcom/expedia/bookings/data/sdui/trips/SDUIAirportLocationTypeEnum;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIDate;Lcom/expedia/bookings/data/sdui/SDUIDate;Lcom/expedia/bookings/data/sdui/trips/SDUIAirportLocationTypeEnum;Lcom/expedia/bookings/data/sdui/trips/SDUIAirportLocationTypeEnum;)Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOrigin", "getDestination", "Lcom/expedia/bookings/data/sdui/SDUIDate;", "getArrivalDate", "getDepartureDate", "Lcom/expedia/bookings/data/sdui/trips/SDUIAirportLocationTypeEnum;", "getOriginAirportLocationType", "getDestinationAirportLocationType", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIFlightsJourneyCriteriaData {
    private final SDUIDate arrivalDate;

    @NotNull
    private final SDUIDate departureDate;

    @NotNull
    private final String destination;
    private final SDUIAirportLocationTypeEnum destinationAirportLocationType;

    @NotNull
    private final String origin;
    private final SDUIAirportLocationTypeEnum originAirportLocationType;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, null, null, C66234j0.m207739b("com.expedia.bookings.data.sdui.trips.SDUIAirportLocationTypeEnum", SDUIAirportLocationTypeEnum.values()), C66234j0.m207739b("com.expedia.bookings.data.sdui.trips.SDUIAirportLocationTypeEnum", SDUIAirportLocationTypeEnum.values())};

    /* compiled from: SDUIFlightSearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIFlightsJourneyCriteriaData> serializer() {
            return SDUIFlightsJourneyCriteriaData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIFlightsJourneyCriteriaData(int i14, String str, String str2, SDUIDate sDUIDate, SDUIDate sDUIDate2, SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum, SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum2, C66281s2 c66281s2) {
        if (63 != (i14 & 63)) {
            C66206d2.m207664a(i14, 63, SDUIFlightsJourneyCriteriaData$$serializer.INSTANCE.getDescriptor());
        }
        this.origin = str;
        this.destination = str2;
        this.arrivalDate = sDUIDate;
        this.departureDate = sDUIDate2;
        this.originAirportLocationType = sDUIAirportLocationTypeEnum;
        this.destinationAirportLocationType = sDUIAirportLocationTypeEnum2;
    }

    public static /* synthetic */ SDUIFlightsJourneyCriteriaData copy$default(SDUIFlightsJourneyCriteriaData sDUIFlightsJourneyCriteriaData, String str, String str2, SDUIDate sDUIDate, SDUIDate sDUIDate2, SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum, SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIFlightsJourneyCriteriaData.origin;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUIFlightsJourneyCriteriaData.destination;
        }
        if ((i14 & 4) != 0) {
            sDUIDate = sDUIFlightsJourneyCriteriaData.arrivalDate;
        }
        if ((i14 & 8) != 0) {
            sDUIDate2 = sDUIFlightsJourneyCriteriaData.departureDate;
        }
        if ((i14 & 16) != 0) {
            sDUIAirportLocationTypeEnum = sDUIFlightsJourneyCriteriaData.originAirportLocationType;
        }
        if ((i14 & 32) != 0) {
            sDUIAirportLocationTypeEnum2 = sDUIFlightsJourneyCriteriaData.destinationAirportLocationType;
        }
        SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum3 = sDUIAirportLocationTypeEnum;
        SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum4 = sDUIAirportLocationTypeEnum2;
        return sDUIFlightsJourneyCriteriaData.copy(str, str2, sDUIDate, sDUIDate2, sDUIAirportLocationTypeEnum3, sDUIAirportLocationTypeEnum4);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIFlightsJourneyCriteriaData self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.origin);
        output.mo196984w(serialDesc, 1, self.destination);
        SDUIDate$$serializer sDUIDate$$serializer = SDUIDate$$serializer.INSTANCE;
        output.mo196987z(serialDesc, 2, sDUIDate$$serializer, self.arrivalDate);
        output.mo196976o(serialDesc, 3, sDUIDate$$serializer, self.departureDate);
        output.mo196987z(serialDesc, 4, interfaceC56343dArr[4], self.originAirportLocationType);
        output.mo196987z(serialDesc, 5, interfaceC56343dArr[5], self.destinationAirportLocationType);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUIDate getArrivalDate() {
        return this.arrivalDate;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final SDUIDate getDepartureDate() {
        return this.departureDate;
    }

    /* renamed from: component5, reason: from getter */
    public final SDUIAirportLocationTypeEnum getOriginAirportLocationType() {
        return this.originAirportLocationType;
    }

    /* renamed from: component6, reason: from getter */
    public final SDUIAirportLocationTypeEnum getDestinationAirportLocationType() {
        return this.destinationAirportLocationType;
    }

    @NotNull
    public final SDUIFlightsJourneyCriteriaData copy(@NotNull String origin, @NotNull String destination, SDUIDate arrivalDate, @NotNull SDUIDate departureDate, SDUIAirportLocationTypeEnum originAirportLocationType, SDUIAirportLocationTypeEnum destinationAirportLocationType) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        return new SDUIFlightsJourneyCriteriaData(origin, destination, arrivalDate, departureDate, originAirportLocationType, destinationAirportLocationType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIFlightsJourneyCriteriaData)) {
            return false;
        }
        SDUIFlightsJourneyCriteriaData sDUIFlightsJourneyCriteriaData = (SDUIFlightsJourneyCriteriaData) other;
        return Intrinsics.m123810e(this.origin, sDUIFlightsJourneyCriteriaData.origin) && Intrinsics.m123810e(this.destination, sDUIFlightsJourneyCriteriaData.destination) && Intrinsics.m123810e(this.arrivalDate, sDUIFlightsJourneyCriteriaData.arrivalDate) && Intrinsics.m123810e(this.departureDate, sDUIFlightsJourneyCriteriaData.departureDate) && this.originAirportLocationType == sDUIFlightsJourneyCriteriaData.originAirportLocationType && this.destinationAirportLocationType == sDUIFlightsJourneyCriteriaData.destinationAirportLocationType;
    }

    public final SDUIDate getArrivalDate() {
        return this.arrivalDate;
    }

    @NotNull
    public final SDUIDate getDepartureDate() {
        return this.departureDate;
    }

    @NotNull
    public final String getDestination() {
        return this.destination;
    }

    public final SDUIAirportLocationTypeEnum getDestinationAirportLocationType() {
        return this.destinationAirportLocationType;
    }

    @NotNull
    public final String getOrigin() {
        return this.origin;
    }

    public final SDUIAirportLocationTypeEnum getOriginAirportLocationType() {
        return this.originAirportLocationType;
    }

    public int hashCode() {
        int iHashCode = ((this.origin.hashCode() * 31) + this.destination.hashCode()) * 31;
        SDUIDate sDUIDate = this.arrivalDate;
        int iHashCode2 = (((iHashCode + (sDUIDate == null ? 0 : sDUIDate.hashCode())) * 31) + this.departureDate.hashCode()) * 31;
        SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum = this.originAirportLocationType;
        int iHashCode3 = (iHashCode2 + (sDUIAirportLocationTypeEnum == null ? 0 : sDUIAirportLocationTypeEnum.hashCode())) * 31;
        SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum2 = this.destinationAirportLocationType;
        return iHashCode3 + (sDUIAirportLocationTypeEnum2 != null ? sDUIAirportLocationTypeEnum2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIFlightsJourneyCriteriaData(origin=" + this.origin + ", destination=" + this.destination + ", arrivalDate=" + this.arrivalDate + ", departureDate=" + this.departureDate + ", originAirportLocationType=" + this.originAirportLocationType + ", destinationAirportLocationType=" + this.destinationAirportLocationType + ")";
    }

    public SDUIFlightsJourneyCriteriaData(@NotNull String origin, @NotNull String destination, SDUIDate sDUIDate, @NotNull SDUIDate departureDate, SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum, SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum2) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        this.origin = origin;
        this.destination = destination;
        this.arrivalDate = sDUIDate;
        this.departureDate = departureDate;
        this.originAirportLocationType = sDUIAirportLocationTypeEnum;
        this.destinationAirportLocationType = sDUIAirportLocationTypeEnum2;
    }
}
