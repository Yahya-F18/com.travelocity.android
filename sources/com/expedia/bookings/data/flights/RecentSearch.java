package com.expedia.bookings.data.flights;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearch.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0017\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010#R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RecentSearch;", "", "sourceAirportCode", "", "destinationAirportCode", "sourceSuggestion", "", "destinationSuggestion", "startDate", "endDate", "flightClass", "dateSearchedOn", "", "adultTravelerCount", "", "childTraveler", "isInfantInLap", "", "isRoundTrip", "<init>", "(Ljava/lang/String;Ljava/lang/String;[B[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;ZZ)V", "getSourceAirportCode", "()Ljava/lang/String;", "getDestinationAirportCode", "getSourceSuggestion", "()[B", "getDestinationSuggestion", "getStartDate", "getEndDate", "getFlightClass", "getDateSearchedOn", "()J", "getAdultTravelerCount", "()I", "getChildTraveler", "()Z", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public class RecentSearch {
    public static final int $stable = 8;
    private final int adultTravelerCount;

    @NotNull
    private final String childTraveler;
    private final long dateSearchedOn;

    @NotNull
    private final String destinationAirportCode;

    @NotNull
    private final byte[] destinationSuggestion;

    @NotNull
    private final String endDate;

    @NotNull
    private final String flightClass;
    private final boolean isInfantInLap;
    private final boolean isRoundTrip;

    @NotNull
    private final String sourceAirportCode;

    @NotNull
    private final byte[] sourceSuggestion;

    @NotNull
    private final String startDate;

    public RecentSearch(@NotNull String sourceAirportCode, @NotNull String destinationAirportCode, @NotNull byte[] sourceSuggestion, @NotNull byte[] destinationSuggestion, @NotNull String startDate, @NotNull String endDate, @NotNull String flightClass, long j14, int i14, @NotNull String childTraveler, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(sourceAirportCode, "sourceAirportCode");
        Intrinsics.checkNotNullParameter(destinationAirportCode, "destinationAirportCode");
        Intrinsics.checkNotNullParameter(sourceSuggestion, "sourceSuggestion");
        Intrinsics.checkNotNullParameter(destinationSuggestion, "destinationSuggestion");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(flightClass, "flightClass");
        Intrinsics.checkNotNullParameter(childTraveler, "childTraveler");
        this.sourceAirportCode = sourceAirportCode;
        this.destinationAirportCode = destinationAirportCode;
        this.sourceSuggestion = sourceSuggestion;
        this.destinationSuggestion = destinationSuggestion;
        this.startDate = startDate;
        this.endDate = endDate;
        this.flightClass = flightClass;
        this.dateSearchedOn = j14;
        this.adultTravelerCount = i14;
        this.childTraveler = childTraveler;
        this.isInfantInLap = z14;
        this.isRoundTrip = z15;
    }

    public final int getAdultTravelerCount() {
        return this.adultTravelerCount;
    }

    @NotNull
    public final String getChildTraveler() {
        return this.childTraveler;
    }

    public final long getDateSearchedOn() {
        return this.dateSearchedOn;
    }

    @NotNull
    public final String getDestinationAirportCode() {
        return this.destinationAirportCode;
    }

    @NotNull
    public final byte[] getDestinationSuggestion() {
        return this.destinationSuggestion;
    }

    @NotNull
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final String getFlightClass() {
        return this.flightClass;
    }

    @NotNull
    public final String getSourceAirportCode() {
        return this.sourceAirportCode;
    }

    @NotNull
    public final byte[] getSourceSuggestion() {
        return this.sourceSuggestion;
    }

    @NotNull
    public final String getStartDate() {
        return this.startDate;
    }

    /* renamed from: isInfantInLap, reason: from getter */
    public final boolean getIsInfantInLap() {
        return this.isInfantInLap;
    }

    /* renamed from: isRoundTrip, reason: from getter */
    public final boolean getIsRoundTrip() {
        return this.isRoundTrip;
    }
}
