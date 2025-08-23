package mk2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.FlightsJourneyHeadersFragment;

/* compiled from: FlightsCardData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmk2/i;", "Ljava/io/Serializable;", "Lre/bw;", "headingSection", "Lmk2/c;", "footerSection", "<init>", "(Lre/bw;Lmk2/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/bw;", "b", "()Lre/bw;", "e", "Lmk2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmk2/c;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk2.i, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FlightsJourneySummaryInfoData implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsJourneyHeadersFragment headingSection;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightFooterButtonsSection footerSection;

    public FlightsJourneySummaryInfoData(FlightsJourneyHeadersFragment flightsJourneyHeadersFragment, FlightFooterButtonsSection flightFooterButtonsSection) {
        this.headingSection = flightsJourneyHeadersFragment;
        this.footerSection = flightFooterButtonsSection;
    }

    /* renamed from: a, reason: from getter */
    public final FlightFooterButtonsSection getFooterSection() {
        return this.footerSection;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsJourneyHeadersFragment getHeadingSection() {
        return this.headingSection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneySummaryInfoData)) {
            return false;
        }
        FlightsJourneySummaryInfoData flightsJourneySummaryInfoData = (FlightsJourneySummaryInfoData) other;
        return Intrinsics.m123810e(this.headingSection, flightsJourneySummaryInfoData.headingSection) && Intrinsics.m123810e(this.footerSection, flightsJourneySummaryInfoData.footerSection);
    }

    public int hashCode() {
        FlightsJourneyHeadersFragment flightsJourneyHeadersFragment = this.headingSection;
        int iHashCode = (flightsJourneyHeadersFragment == null ? 0 : flightsJourneyHeadersFragment.hashCode()) * 31;
        FlightFooterButtonsSection flightFooterButtonsSection = this.footerSection;
        return iHashCode + (flightFooterButtonsSection != null ? flightFooterButtonsSection.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsJourneySummaryInfoData(headingSection=" + this.headingSection + ", footerSection=" + this.footerSection + ")";
    }
}
