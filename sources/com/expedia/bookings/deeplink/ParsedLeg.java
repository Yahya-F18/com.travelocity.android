package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LegParser.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/ParsedLeg;", "", "originAirport", "", "destinationAirport", "departureDate", "Lorg/joda/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/LocalDate;)V", "getOriginAirport", "()Ljava/lang/String;", "getDestinationAirport", "getDepartureDate", "()Lorg/joda/time/LocalDate;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ParsedLeg {
    private final LocalDate departureDate;
    private final String destinationAirport;
    private final String originAirport;

    public ParsedLeg(String str, String str2, LocalDate localDate) {
        this.originAirport = str;
        this.destinationAirport = str2;
        this.departureDate = localDate;
    }

    public static /* synthetic */ ParsedLeg copy$default(ParsedLeg parsedLeg, String str, String str2, LocalDate localDate, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = parsedLeg.originAirport;
        }
        if ((i14 & 2) != 0) {
            str2 = parsedLeg.destinationAirport;
        }
        if ((i14 & 4) != 0) {
            localDate = parsedLeg.departureDate;
        }
        return parsedLeg.copy(str, str2, localDate);
    }

    /* renamed from: component1, reason: from getter */
    public final String getOriginAirport() {
        return this.originAirport;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDestinationAirport() {
        return this.destinationAirport;
    }

    /* renamed from: component3, reason: from getter */
    public final LocalDate getDepartureDate() {
        return this.departureDate;
    }

    @NotNull
    public final ParsedLeg copy(String originAirport, String destinationAirport, LocalDate departureDate) {
        return new ParsedLeg(originAirport, destinationAirport, departureDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParsedLeg)) {
            return false;
        }
        ParsedLeg parsedLeg = (ParsedLeg) other;
        return Intrinsics.m123810e(this.originAirport, parsedLeg.originAirport) && Intrinsics.m123810e(this.destinationAirport, parsedLeg.destinationAirport) && Intrinsics.m123810e(this.departureDate, parsedLeg.departureDate);
    }

    public final LocalDate getDepartureDate() {
        return this.departureDate;
    }

    public final String getDestinationAirport() {
        return this.destinationAirport;
    }

    public final String getOriginAirport() {
        return this.originAirport;
    }

    public int hashCode() {
        String str = this.originAirport;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.destinationAirport;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalDate localDate = this.departureDate;
        return iHashCode2 + (localDate != null ? localDate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParsedLeg(originAirport=" + this.originAirport + ", destinationAirport=" + this.destinationAirport + ", departureDate=" + this.departureDate + ")";
    }
}
