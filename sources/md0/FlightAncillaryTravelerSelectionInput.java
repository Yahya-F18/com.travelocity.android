package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightAncillaryTravelerSelectionInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u001a"}, m122960d2 = {"Lmd0/vx0;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "combinedAncillaryIndex", "", "Lmd0/tx0;", "b", "Ljava/util/List;", "()Ljava/util/List;", "flightAncillaryBagSelections", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "travelerIndex", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.vx0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightAncillaryTravelerSelectionInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> combinedAncillaryIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightAncillaryBagSelectionInput> flightAncillaryBagSelections;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int travelerIndex;

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<Integer> m161443a() {
        return this.combinedAncillaryIndex;
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightAncillaryBagSelectionInput> m161444b() {
        return this.flightAncillaryBagSelections;
    }

    /* renamed from: c, reason: from getter */
    public final int getTravelerIndex() {
        return this.travelerIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightAncillaryTravelerSelectionInput)) {
            return false;
        }
        FlightAncillaryTravelerSelectionInput flightAncillaryTravelerSelectionInput = (FlightAncillaryTravelerSelectionInput) other;
        return Intrinsics.m123810e(this.combinedAncillaryIndex, flightAncillaryTravelerSelectionInput.combinedAncillaryIndex) && Intrinsics.m123810e(this.flightAncillaryBagSelections, flightAncillaryTravelerSelectionInput.flightAncillaryBagSelections) && this.travelerIndex == flightAncillaryTravelerSelectionInput.travelerIndex;
    }

    public int hashCode() {
        return (((this.combinedAncillaryIndex.hashCode() * 31) + this.flightAncillaryBagSelections.hashCode()) * 31) + Integer.hashCode(this.travelerIndex);
    }

    @NotNull
    public String toString() {
        return "FlightAncillaryTravelerSelectionInput(combinedAncillaryIndex=" + this.combinedAncillaryIndex + ", flightAncillaryBagSelections=" + this.flightAncillaryBagSelections + ", travelerIndex=" + this.travelerIndex + ")";
    }
}
