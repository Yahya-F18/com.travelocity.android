package com.expedia.flights.rateDetails;

import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsFareInformationCard;
import p714wr.FlightsStandardOffer;

/* compiled from: FlightsRateDetailsCachedData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJV\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u000fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b)\u0010\u000f¨\u0006*"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/JourneyDetails;", "", "", "header", "journeyDate", "subHeading", "", "Lwr/cf$b;", "airlines", "Lwr/l7$b;", Constants.HOTEL_FILTER_AMENITIES_KEY, "collapsedLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lwr/l7$b;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "()Lwr/l7$b;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lwr/l7$b;Ljava/lang/String;)Lcom/expedia/flights/rateDetails/JourneyDetails;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeader", "getJourneyDate", "getSubHeading", "Ljava/util/List;", "getAirlines", "Lwr/l7$b;", "getAmenities", "getCollapsedLabel", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyDetails {
    public static final int $stable = 8;

    @NotNull
    private final List<FlightsStandardOffer.Airline> airlines;
    private final FlightsFareInformationCard.Amenities amenities;
    private final String collapsedLabel;

    @NotNull
    private final String header;

    @NotNull
    private final String journeyDate;

    @NotNull
    private final String subHeading;

    public JourneyDetails(@NotNull String header, @NotNull String journeyDate, @NotNull String subHeading, @NotNull List<FlightsStandardOffer.Airline> airlines, FlightsFareInformationCard.Amenities bVar, String str) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(journeyDate, "journeyDate");
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        Intrinsics.checkNotNullParameter(airlines, "airlines");
        this.header = header;
        this.journeyDate = journeyDate;
        this.subHeading = subHeading;
        this.airlines = airlines;
        this.amenities = bVar;
        this.collapsedLabel = str;
    }

    public static /* synthetic */ JourneyDetails copy$default(JourneyDetails journeyDetails, String str, String str2, String str3, List list, FlightsFareInformationCard.Amenities bVar, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = journeyDetails.header;
        }
        if ((i14 & 2) != 0) {
            str2 = journeyDetails.journeyDate;
        }
        if ((i14 & 4) != 0) {
            str3 = journeyDetails.subHeading;
        }
        if ((i14 & 8) != 0) {
            list = journeyDetails.airlines;
        }
        if ((i14 & 16) != 0) {
            bVar = journeyDetails.amenities;
        }
        if ((i14 & 32) != 0) {
            str4 = journeyDetails.collapsedLabel;
        }
        FlightsFareInformationCard.Amenities bVar2 = bVar;
        String str5 = str4;
        return journeyDetails.copy(str, str2, str3, list, bVar2, str5);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getJourneyDate() {
        return this.journeyDate;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSubHeading() {
        return this.subHeading;
    }

    @NotNull
    public final List<FlightsStandardOffer.Airline> component4() {
        return this.airlines;
    }

    /* renamed from: component5, reason: from getter */
    public final FlightsFareInformationCard.Amenities getAmenities() {
        return this.amenities;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCollapsedLabel() {
        return this.collapsedLabel;
    }

    @NotNull
    public final JourneyDetails copy(@NotNull String header, @NotNull String journeyDate, @NotNull String subHeading, @NotNull List<FlightsStandardOffer.Airline> airlines, FlightsFareInformationCard.Amenities amenities, String collapsedLabel) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(journeyDate, "journeyDate");
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        Intrinsics.checkNotNullParameter(airlines, "airlines");
        return new JourneyDetails(header, journeyDate, subHeading, airlines, amenities, collapsedLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyDetails)) {
            return false;
        }
        JourneyDetails journeyDetails = (JourneyDetails) other;
        return Intrinsics.m123810e(this.header, journeyDetails.header) && Intrinsics.m123810e(this.journeyDate, journeyDetails.journeyDate) && Intrinsics.m123810e(this.subHeading, journeyDetails.subHeading) && Intrinsics.m123810e(this.airlines, journeyDetails.airlines) && Intrinsics.m123810e(this.amenities, journeyDetails.amenities) && Intrinsics.m123810e(this.collapsedLabel, journeyDetails.collapsedLabel);
    }

    @NotNull
    public final List<FlightsStandardOffer.Airline> getAirlines() {
        return this.airlines;
    }

    public final FlightsFareInformationCard.Amenities getAmenities() {
        return this.amenities;
    }

    public final String getCollapsedLabel() {
        return this.collapsedLabel;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final String getJourneyDate() {
        return this.journeyDate;
    }

    @NotNull
    public final String getSubHeading() {
        return this.subHeading;
    }

    public int hashCode() {
        int iHashCode = ((((((this.header.hashCode() * 31) + this.journeyDate.hashCode()) * 31) + this.subHeading.hashCode()) * 31) + this.airlines.hashCode()) * 31;
        FlightsFareInformationCard.Amenities bVar = this.amenities;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str = this.collapsedLabel;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "JourneyDetails(header=" + this.header + ", journeyDate=" + this.journeyDate + ", subHeading=" + this.subHeading + ", airlines=" + this.airlines + ", amenities=" + this.amenities + ", collapsedLabel=" + this.collapsedLabel + ")";
    }

    public /* synthetic */ JourneyDetails(String str, String str2, String str3, List list, FlightsFareInformationCard.Amenities bVar, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, list, (i14 & 16) != 0 ? null : bVar, (i14 & 32) != 0 ? null : str4);
    }
}
