package com.expedia.bookings.deeplink;

import com.expedia.bookings.data.flights.FlightSearchParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: FlightDeepLink.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR.\u0010\u001d\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001e\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\"\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001a\u0010%\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\u001a\u0010-\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00100\"\u0004\b4\u00102R\u001c\u00105\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0007\"\u0004\b7\u0010\tR\u001c\u00108\u001a\u0004\u0018\u000109X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006?"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/FlightDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "<init>", "()V", "origin", "", "getOrigin", "()Ljava/lang/String;", "setOrigin", "(Ljava/lang/String;)V", "destination", "getDestination", "setDestination", "departureDate", "Lorg/joda/time/LocalDate;", "getDepartureDate", "()Lorg/joda/time/LocalDate;", "setDepartureDate", "(Lorg/joda/time/LocalDate;)V", "returnDate", "getReturnDate", "setReturnDate", "children", "", "", "getChildren", "()Ljava/util/List;", "setChildren", "(Ljava/util/List;)V", "queryParams", "Lkotlin/Pair;", "getQueryParams", "setQueryParams", "queryLegs", "Lcom/expedia/bookings/deeplink/FlightDeepLink$QueryLeg;", "getQueryLegs", "setQueryLegs", "numAdults", "getNumAdults", "()I", "setNumAdults", "(I)V", "numSeniors", "getNumSeniors", "setNumSeniors", "infantSeatingInLap", "", "getInfantSeatingInLap", "()Z", "setInfantSeatingInLap", "(Z)V", "isBaseURL", "setBaseURL", "cabinClass", "getCabinClass", "setCabinClass", "tripType", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "getTripType", "()Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "setTripType", "(Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;)V", "QueryLeg", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public class FlightDeepLink implements DeepLink {
    private String cabinClass;

    @NotNull
    private List<Integer> children = C41063f.m123527n();
    private LocalDate departureDate;
    private String destination;
    private boolean infantSeatingInLap;
    private boolean isBaseURL;
    private int numAdults;
    private int numSeniors;
    private String origin;
    private List<QueryLeg> queryLegs;
    private List<Pair<String, String>> queryParams;
    private LocalDate returnDate;
    private FlightSearchParams.TripType tripType;

    /* compiled from: FlightDeepLink.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/FlightDeepLink$QueryLeg;", "", "origin", "", "destination", "departureDate", "Lorg/joda/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/LocalDate;)V", "getOrigin", "()Ljava/lang/String;", "setOrigin", "(Ljava/lang/String;)V", "getDestination", "setDestination", "getDepartureDate", "()Lorg/joda/time/LocalDate;", "setDepartureDate", "(Lorg/joda/time/LocalDate;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class QueryLeg {
        private LocalDate departureDate;
        private String destination;
        private String origin;

        public QueryLeg(String str, String str2, LocalDate localDate) {
            this.origin = str;
            this.destination = str2;
            this.departureDate = localDate;
        }

        public static /* synthetic */ QueryLeg copy$default(QueryLeg queryLeg, String str, String str2, LocalDate localDate, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = queryLeg.origin;
            }
            if ((i14 & 2) != 0) {
                str2 = queryLeg.destination;
            }
            if ((i14 & 4) != 0) {
                localDate = queryLeg.departureDate;
            }
            return queryLeg.copy(str, str2, localDate);
        }

        /* renamed from: component1, reason: from getter */
        public final String getOrigin() {
            return this.origin;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDestination() {
            return this.destination;
        }

        /* renamed from: component3, reason: from getter */
        public final LocalDate getDepartureDate() {
            return this.departureDate;
        }

        @NotNull
        public final QueryLeg copy(String origin, String destination, LocalDate departureDate) {
            return new QueryLeg(origin, destination, departureDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryLeg)) {
                return false;
            }
            QueryLeg queryLeg = (QueryLeg) other;
            return Intrinsics.m123810e(this.origin, queryLeg.origin) && Intrinsics.m123810e(this.destination, queryLeg.destination) && Intrinsics.m123810e(this.departureDate, queryLeg.departureDate);
        }

        public final LocalDate getDepartureDate() {
            return this.departureDate;
        }

        public final String getDestination() {
            return this.destination;
        }

        public final String getOrigin() {
            return this.origin;
        }

        public int hashCode() {
            String str = this.origin;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.destination;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            LocalDate localDate = this.departureDate;
            return iHashCode2 + (localDate != null ? localDate.hashCode() : 0);
        }

        public final void setDepartureDate(LocalDate localDate) {
            this.departureDate = localDate;
        }

        public final void setDestination(String str) {
            this.destination = str;
        }

        public final void setOrigin(String str) {
            this.origin = str;
        }

        @NotNull
        public String toString() {
            return "QueryLeg(origin=" + this.origin + ", destination=" + this.destination + ", departureDate=" + this.departureDate + ")";
        }
    }

    public final String getCabinClass() {
        return this.cabinClass;
    }

    @NotNull
    public final List<Integer> getChildren() {
        return this.children;
    }

    public final LocalDate getDepartureDate() {
        return this.departureDate;
    }

    public final String getDestination() {
        return this.destination;
    }

    public final boolean getInfantSeatingInLap() {
        return this.infantSeatingInLap;
    }

    public final int getNumAdults() {
        return this.numAdults;
    }

    public final int getNumSeniors() {
        return this.numSeniors;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final List<QueryLeg> getQueryLegs() {
        return this.queryLegs;
    }

    public final List<Pair<String, String>> getQueryParams() {
        return this.queryParams;
    }

    public final LocalDate getReturnDate() {
        return this.returnDate;
    }

    public FlightSearchParams.TripType getTripType() {
        return this.tripType;
    }

    /* renamed from: isBaseURL, reason: from getter */
    public final boolean getIsBaseURL() {
        return this.isBaseURL;
    }

    public final void setBaseURL(boolean z14) {
        this.isBaseURL = z14;
    }

    public final void setCabinClass(String str) {
        this.cabinClass = str;
    }

    public final void setChildren(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.children = list;
    }

    public final void setDepartureDate(LocalDate localDate) {
        this.departureDate = localDate;
    }

    public final void setDestination(String str) {
        this.destination = str;
    }

    public final void setInfantSeatingInLap(boolean z14) {
        this.infantSeatingInLap = z14;
    }

    public final void setNumAdults(int i14) {
        this.numAdults = i14;
    }

    public final void setNumSeniors(int i14) {
        this.numSeniors = i14;
    }

    public final void setOrigin(String str) {
        this.origin = str;
    }

    public final void setQueryLegs(List<QueryLeg> list) {
        this.queryLegs = list;
    }

    public final void setQueryParams(List<Pair<String, String>> list) {
        this.queryParams = list;
    }

    public final void setReturnDate(LocalDate localDate) {
        this.returnDate = localDate;
    }

    public void setTripType(FlightSearchParams.TripType tripType) {
        this.tripType = tripType;
    }
}
