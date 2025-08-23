package mk2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsCardData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lmk2/d;", "Ljava/io/Serializable;", "Lmk2/i;", "flightsSummaryInfo", "Lmk2/g;", "flightsJourneyDetails", "Lmk2/b;", "flightsDetailsSection", "<init>", "(Lmk2/i;Lmk2/g;Lmk2/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmk2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmk2/i;", "e", "Lmk2/g;", "b", "()Lmk2/g;", PhoneLaunchActivity.TAG, "Lmk2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmk2/b;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk2.d, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FlightsCardData implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsJourneySummaryInfoData flightsSummaryInfo;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsJourneyDetailsData flightsJourneyDetails;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FlightDetailsSectionData flightsDetailsSection;

    public FlightsCardData(FlightsJourneySummaryInfoData flightsJourneySummaryInfoData, FlightsJourneyDetailsData flightsJourneyDetailsData, FlightDetailsSectionData flightDetailsSectionData) {
        this.flightsSummaryInfo = flightsJourneySummaryInfoData;
        this.flightsJourneyDetails = flightsJourneyDetailsData;
        this.flightsDetailsSection = flightDetailsSectionData;
    }

    /* renamed from: a, reason: from getter */
    public final FlightDetailsSectionData getFlightsDetailsSection() {
        return this.flightsDetailsSection;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsJourneyDetailsData getFlightsJourneyDetails() {
        return this.flightsJourneyDetails;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsJourneySummaryInfoData getFlightsSummaryInfo() {
        return this.flightsSummaryInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsCardData)) {
            return false;
        }
        FlightsCardData flightsCardData = (FlightsCardData) other;
        return Intrinsics.m123810e(this.flightsSummaryInfo, flightsCardData.flightsSummaryInfo) && Intrinsics.m123810e(this.flightsJourneyDetails, flightsCardData.flightsJourneyDetails) && Intrinsics.m123810e(this.flightsDetailsSection, flightsCardData.flightsDetailsSection);
    }

    public int hashCode() {
        FlightsJourneySummaryInfoData flightsJourneySummaryInfoData = this.flightsSummaryInfo;
        int iHashCode = (flightsJourneySummaryInfoData == null ? 0 : flightsJourneySummaryInfoData.hashCode()) * 31;
        FlightsJourneyDetailsData flightsJourneyDetailsData = this.flightsJourneyDetails;
        int iHashCode2 = (iHashCode + (flightsJourneyDetailsData == null ? 0 : flightsJourneyDetailsData.hashCode())) * 31;
        FlightDetailsSectionData flightDetailsSectionData = this.flightsDetailsSection;
        return iHashCode2 + (flightDetailsSectionData != null ? flightDetailsSectionData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsCardData(flightsSummaryInfo=" + this.flightsSummaryInfo + ", flightsJourneyDetails=" + this.flightsJourneyDetails + ", flightsDetailsSection=" + this.flightsDetailsSection + ")";
    }
}
