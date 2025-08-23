package com.expedia.bookings.data.flights;

import com.expedia.bookings.data.SuggestionV4;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: FlightMultiDestinationSearchParam.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightMultiDestinationSearchParam;", "", "arrivalAirport", "Lcom/expedia/bookings/data/SuggestionV4;", "departureAirport", "departureDate", "Lorg/joda/time/LocalDate;", "<init>", "(Lcom/expedia/bookings/data/SuggestionV4;Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;)V", "getArrivalAirport", "()Lcom/expedia/bookings/data/SuggestionV4;", "getDepartureAirport", "getDepartureDate", "()Lorg/joda/time/LocalDate;", "multiDestinationSearchParamMap", "", "", "equals", "", "other", "hashCode", "", "Builder", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightMultiDestinationSearchParam {

    @NotNull
    private final SuggestionV4 arrivalAirport;

    @NotNull
    private final SuggestionV4 departureAirport;

    @NotNull
    private final LocalDate departureDate;

    /* compiled from: FlightMultiDestinationSearchParam.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u000fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightMultiDestinationSearchParam$Builder;", "", "<init>", "()V", "arrivalAirport", "Lcom/expedia/bookings/data/SuggestionV4;", "departureAirport", "departureDate", "Lorg/joda/time/LocalDate;", "city", "hasArrivalAirport", "", "hasDepartureAirport", "hasDepartureDate", "build", "Lcom/expedia/bookings/data/flights/FlightMultiDestinationSearchParam;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {
        private SuggestionV4 arrivalAirport;
        private SuggestionV4 departureAirport;
        private LocalDate departureDate;

        @NotNull
        public final Builder arrivalAirport(SuggestionV4 city) {
            this.arrivalAirport = city;
            return this;
        }

        @NotNull
        public final FlightMultiDestinationSearchParam build() {
            SuggestionV4 suggestionV4 = this.arrivalAirport;
            if (suggestionV4 == null) {
                throw new IllegalArgumentException();
            }
            SuggestionV4 suggestionV42 = this.departureAirport;
            if (suggestionV42 == null) {
                throw new IllegalArgumentException();
            }
            LocalDate localDate = this.departureDate;
            if (localDate != null) {
                return new FlightMultiDestinationSearchParam(suggestionV4, suggestionV42, localDate);
            }
            throw new IllegalArgumentException();
        }

        @NotNull
        public final Builder departureAirport(SuggestionV4 city) {
            this.departureAirport = city;
            return this;
        }

        @NotNull
        public final Builder departureDate(@NotNull LocalDate departureDate) {
            Intrinsics.checkNotNullParameter(departureDate, "departureDate");
            this.departureDate = departureDate;
            return this;
        }

        public final boolean hasArrivalAirport() {
            return this.arrivalAirport != null;
        }

        public final boolean hasDepartureAirport() {
            return this.departureAirport != null;
        }

        public final boolean hasDepartureDate() {
            return this.departureDate != null;
        }
    }

    public FlightMultiDestinationSearchParam(@NotNull SuggestionV4 arrivalAirport, @NotNull SuggestionV4 departureAirport, @NotNull LocalDate departureDate) {
        Intrinsics.checkNotNullParameter(arrivalAirport, "arrivalAirport");
        Intrinsics.checkNotNullParameter(departureAirport, "departureAirport");
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        this.arrivalAirport = arrivalAirport;
        this.departureAirport = departureAirport;
        this.departureDate = departureDate;
    }

    public boolean equals(Object other) {
        if (other == null || !(other instanceof FlightMultiDestinationSearchParam)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        FlightMultiDestinationSearchParam flightMultiDestinationSearchParam = (FlightMultiDestinationSearchParam) other;
        return Intrinsics.m123810e(this.departureAirport, flightMultiDestinationSearchParam.departureAirport) && Intrinsics.m123810e(this.arrivalAirport, flightMultiDestinationSearchParam.arrivalAirport) && Intrinsics.m123810e(this.departureDate, flightMultiDestinationSearchParam.departureDate);
    }

    @NotNull
    public final SuggestionV4 getArrivalAirport() {
        return this.arrivalAirport;
    }

    @NotNull
    public final SuggestionV4 getDepartureAirport() {
        return this.departureAirport;
    }

    @NotNull
    public final LocalDate getDepartureDate() {
        return this.departureDate;
    }

    public int hashCode() {
        return (((this.arrivalAirport.hashCode() * 31) + this.departureAirport.hashCode()) * 31) + this.departureDate.hashCode();
    }

    @NotNull
    public final Map<String, Object> multiDestinationSearchParamMap() {
        SuggestionV4.Airport airport;
        SuggestionV4.Airport airport2;
        HashMap map = new HashMap();
        SuggestionV4.HierarchyInfo hierarchyInfo = this.arrivalAirport.hierarchyInfo;
        String str = null;
        map.put("arrivalAirport", (hierarchyInfo == null || (airport2 = hierarchyInfo.airport) == null) ? null : airport2.airportCode);
        SuggestionV4.HierarchyInfo hierarchyInfo2 = this.departureAirport.hierarchyInfo;
        if (hierarchyInfo2 != null && (airport = hierarchyInfo2.airport) != null) {
            str = airport.airportCode;
        }
        map.put("departureAirport", str);
        map.put("departureDate", this.departureDate.toString());
        return map;
    }
}
