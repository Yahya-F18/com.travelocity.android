package c52;

import c32.FlightEGDSImageRemoteData;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneySummaryHeadingData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b \u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u000fR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001c\u0010\u000f¨\u0006\""}, m122960d2 = {"Lc52/d;", "", "", "heading", "journeyDate", "flightsJourneySubheading", "Lc32/b;", "journeySubheadingIconData", "journeyDurationAndStopsSubheading", "journeyDurationAndStopsSubheadingContentDescription", "collapsedLabel", "headingAccessibilityMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc32/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "e", "d", "Lc32/b;", "h", "()Lc32/b;", PhoneLaunchActivity.TAG, "g", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c52.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsJourneySummaryHeadingData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String journeyDate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String flightsJourneySubheading;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightEGDSImageRemoteData journeySubheadingIconData;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String journeyDurationAndStopsSubheading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String journeyDurationAndStopsSubheadingContentDescription;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String collapsedLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String headingAccessibilityMessage;

    public FlightsJourneySummaryHeadingData() {
        this(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getCollapsedLabel() {
        return this.collapsedLabel;
    }

    /* renamed from: b, reason: from getter */
    public final String getFlightsJourneySubheading() {
        return this.flightsJourneySubheading;
    }

    /* renamed from: c, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: d, reason: from getter */
    public final String getHeadingAccessibilityMessage() {
        return this.headingAccessibilityMessage;
    }

    /* renamed from: e, reason: from getter */
    public final String getJourneyDate() {
        return this.journeyDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneySummaryHeadingData)) {
            return false;
        }
        FlightsJourneySummaryHeadingData flightsJourneySummaryHeadingData = (FlightsJourneySummaryHeadingData) other;
        return Intrinsics.m123810e(this.heading, flightsJourneySummaryHeadingData.heading) && Intrinsics.m123810e(this.journeyDate, flightsJourneySummaryHeadingData.journeyDate) && Intrinsics.m123810e(this.flightsJourneySubheading, flightsJourneySummaryHeadingData.flightsJourneySubheading) && Intrinsics.m123810e(this.journeySubheadingIconData, flightsJourneySummaryHeadingData.journeySubheadingIconData) && Intrinsics.m123810e(this.journeyDurationAndStopsSubheading, flightsJourneySummaryHeadingData.journeyDurationAndStopsSubheading) && Intrinsics.m123810e(this.journeyDurationAndStopsSubheadingContentDescription, flightsJourneySummaryHeadingData.journeyDurationAndStopsSubheadingContentDescription) && Intrinsics.m123810e(this.collapsedLabel, flightsJourneySummaryHeadingData.collapsedLabel) && Intrinsics.m123810e(this.headingAccessibilityMessage, flightsJourneySummaryHeadingData.headingAccessibilityMessage);
    }

    /* renamed from: f, reason: from getter */
    public final String getJourneyDurationAndStopsSubheading() {
        return this.journeyDurationAndStopsSubheading;
    }

    /* renamed from: g, reason: from getter */
    public final String getJourneyDurationAndStopsSubheadingContentDescription() {
        return this.journeyDurationAndStopsSubheadingContentDescription;
    }

    /* renamed from: h, reason: from getter */
    public final FlightEGDSImageRemoteData getJourneySubheadingIconData() {
        return this.journeySubheadingIconData;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.journeyDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.flightsJourneySubheading;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FlightEGDSImageRemoteData flightEGDSImageRemoteData = this.journeySubheadingIconData;
        int iHashCode4 = (iHashCode3 + (flightEGDSImageRemoteData == null ? 0 : flightEGDSImageRemoteData.hashCode())) * 31;
        String str4 = this.journeyDurationAndStopsSubheading;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.journeyDurationAndStopsSubheadingContentDescription;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.collapsedLabel;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.headingAccessibilityMessage;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsJourneySummaryHeadingData(heading=" + this.heading + ", journeyDate=" + this.journeyDate + ", flightsJourneySubheading=" + this.flightsJourneySubheading + ", journeySubheadingIconData=" + this.journeySubheadingIconData + ", journeyDurationAndStopsSubheading=" + this.journeyDurationAndStopsSubheading + ", journeyDurationAndStopsSubheadingContentDescription=" + this.journeyDurationAndStopsSubheadingContentDescription + ", collapsedLabel=" + this.collapsedLabel + ", headingAccessibilityMessage=" + this.headingAccessibilityMessage + ")";
    }

    public FlightsJourneySummaryHeadingData(String str, String str2, String str3, FlightEGDSImageRemoteData flightEGDSImageRemoteData, String str4, String str5, String str6, String str7) {
        this.heading = str;
        this.journeyDate = str2;
        this.flightsJourneySubheading = str3;
        this.journeySubheadingIconData = flightEGDSImageRemoteData;
        this.journeyDurationAndStopsSubheading = str4;
        this.journeyDurationAndStopsSubheadingContentDescription = str5;
        this.collapsedLabel = str6;
        this.headingAccessibilityMessage = str7;
    }

    public /* synthetic */ FlightsJourneySummaryHeadingData(String str, String str2, String str3, FlightEGDSImageRemoteData flightEGDSImageRemoteData, String str4, String str5, String str6, String str7, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : flightEGDSImageRemoteData, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? null : str5, (i14 & 64) != 0 ? null : str6, (i14 & 128) != 0 ? null : str7);
    }
}
