package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightAncillaryJourneySelectionInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0007¨\u0006\u001e"}, m122960d2 = {"Lmd0/ux0;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "applySameAncillaryForAllTravellers", "Lma/w0;", "b", "Lma/w0;", "()Lma/w0;", "checkedBagIncluded", "", "Lmd0/vx0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "flightAncillaryTravelerSelections", "d", "I", "journeyIndex", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ux0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightAncillaryJourneySelectionInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean applySameAncillaryForAllTravellers;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> checkedBagIncluded;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightAncillaryTravelerSelectionInput> flightAncillaryTravelerSelections;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int journeyIndex;

    /* renamed from: a, reason: from getter */
    public final boolean getApplySameAncillaryForAllTravellers() {
        return this.applySameAncillaryForAllTravellers;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Integer> m159418b() {
        return this.checkedBagIncluded;
    }

    @NotNull
    /* renamed from: c */
    public final List<FlightAncillaryTravelerSelectionInput> m159419c() {
        return this.flightAncillaryTravelerSelections;
    }

    /* renamed from: d, reason: from getter */
    public final int getJourneyIndex() {
        return this.journeyIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightAncillaryJourneySelectionInput)) {
            return false;
        }
        FlightAncillaryJourneySelectionInput flightAncillaryJourneySelectionInput = (FlightAncillaryJourneySelectionInput) other;
        return this.applySameAncillaryForAllTravellers == flightAncillaryJourneySelectionInput.applySameAncillaryForAllTravellers && Intrinsics.m123810e(this.checkedBagIncluded, flightAncillaryJourneySelectionInput.checkedBagIncluded) && Intrinsics.m123810e(this.flightAncillaryTravelerSelections, flightAncillaryJourneySelectionInput.flightAncillaryTravelerSelections) && this.journeyIndex == flightAncillaryJourneySelectionInput.journeyIndex;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.applySameAncillaryForAllTravellers) * 31) + this.checkedBagIncluded.hashCode()) * 31) + this.flightAncillaryTravelerSelections.hashCode()) * 31) + Integer.hashCode(this.journeyIndex);
    }

    @NotNull
    public String toString() {
        return "FlightAncillaryJourneySelectionInput(applySameAncillaryForAllTravellers=" + this.applySameAncillaryForAllTravellers + ", checkedBagIncluded=" + this.checkedBagIncluded + ", flightAncillaryTravelerSelections=" + this.flightAncillaryTravelerSelections + ", journeyIndex=" + this.journeyIndex + ")";
    }
}
