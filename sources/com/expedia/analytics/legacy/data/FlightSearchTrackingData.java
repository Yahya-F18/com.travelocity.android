package com.expedia.analytics.legacy.data;

import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightLeg;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: FlightSearchTrackingData.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010(\"\u0004\b3\u0010*R \u00104\u001a\b\u0012\u0004\u0012\u0002050\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001f\"\u0004\b7\u0010!¨\u00068"}, m122960d2 = {"Lcom/expedia/analytics/legacy/data/FlightSearchTrackingData;", "Lcom/expedia/analytics/legacy/data/AbstractSearchTrackingData;", "<init>", "()V", "departureAirport", "Lcom/expedia/bookings/data/SuggestionV4;", "getDepartureAirport", "()Lcom/expedia/bookings/data/SuggestionV4;", "setDepartureAirport", "(Lcom/expedia/bookings/data/SuggestionV4;)V", "arrivalAirport", "getArrivalAirport", "setArrivalAirport", "departureDate", "Lorg/joda/time/LocalDate;", "getDepartureDate", "()Lorg/joda/time/LocalDate;", "setDepartureDate", "(Lorg/joda/time/LocalDate;)V", "returnDate", "getReturnDate", "setReturnDate", "adults", "", "getAdults", "()I", "setAdults", "(I)V", "children", "", "getChildren", "()Ljava/util/List;", "setChildren", "(Ljava/util/List;)V", "guests", "getGuests", "setGuests", "infantSeatingInLap", "", "getInfantSeatingInLap", "()Z", "setInfantSeatingInLap", "(Z)V", "flightCabinClass", "", "getFlightCabinClass", "()Ljava/lang/String;", "setFlightCabinClass", "(Ljava/lang/String;)V", "resultsReturned", "getResultsReturned", "setResultsReturned", "flightLegList", "Lcom/expedia/bookings/data/flights/FlightLeg;", "getFlightLegList", "setFlightLegList", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FlightSearchTrackingData extends AbstractSearchTrackingData {
    private int adults = 1;
    private SuggestionV4 arrivalAirport;

    @NotNull
    private List<Integer> children;
    private SuggestionV4 departureAirport;
    private LocalDate departureDate;
    private String flightCabinClass;

    @NotNull
    private List<? extends FlightLeg> flightLegList;
    private int guests;
    private boolean infantSeatingInLap;
    private boolean resultsReturned;
    private LocalDate returnDate;

    public FlightSearchTrackingData() {
        List<Integer> listM123527n = C41063f.m123527n();
        this.children = listM123527n;
        this.guests = listM123527n.size() + this.adults;
        this.flightLegList = C41063f.m123527n();
    }

    public final int getAdults() {
        return this.adults;
    }

    public final SuggestionV4 getArrivalAirport() {
        return this.arrivalAirport;
    }

    @NotNull
    public final List<Integer> getChildren() {
        return this.children;
    }

    public final SuggestionV4 getDepartureAirport() {
        return this.departureAirport;
    }

    public final LocalDate getDepartureDate() {
        return this.departureDate;
    }

    public final String getFlightCabinClass() {
        return this.flightCabinClass;
    }

    @NotNull
    public final List<FlightLeg> getFlightLegList() {
        return this.flightLegList;
    }

    public final int getGuests() {
        return this.guests;
    }

    public final boolean getInfantSeatingInLap() {
        return this.infantSeatingInLap;
    }

    public final boolean getResultsReturned() {
        return this.resultsReturned;
    }

    public final LocalDate getReturnDate() {
        return this.returnDate;
    }

    public final void setAdults(int i14) {
        this.adults = i14;
    }

    public final void setArrivalAirport(SuggestionV4 suggestionV4) {
        this.arrivalAirport = suggestionV4;
    }

    public final void setChildren(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.children = list;
    }

    public final void setDepartureAirport(SuggestionV4 suggestionV4) {
        this.departureAirport = suggestionV4;
    }

    public final void setDepartureDate(LocalDate localDate) {
        this.departureDate = localDate;
    }

    public final void setFlightCabinClass(String str) {
        this.flightCabinClass = str;
    }

    public final void setFlightLegList(@NotNull List<? extends FlightLeg> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.flightLegList = list;
    }

    public final void setGuests(int i14) {
        this.guests = i14;
    }

    public final void setInfantSeatingInLap(boolean z14) {
        this.infantSeatingInLap = z14;
    }

    public final void setResultsReturned(boolean z14) {
        this.resultsReturned = z14;
    }

    public final void setReturnDate(LocalDate localDate) {
        this.returnDate = localDate;
    }
}
