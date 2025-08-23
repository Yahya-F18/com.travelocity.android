package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JourneyFlightSelectionInput.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\t¨\u0006\u0014"}, m122960d2 = {"Lmd0/hx1;", "", "", "journeyIndex", "", "offerIdentifier", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/String;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.hx1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class JourneyFlightSelectionInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int journeyIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String offerIdentifier;

    public JourneyFlightSelectionInput(int i14, @NotNull String offerIdentifier) {
        Intrinsics.checkNotNullParameter(offerIdentifier, "offerIdentifier");
        this.journeyIndex = i14;
        this.offerIdentifier = offerIdentifier;
    }

    /* renamed from: a, reason: from getter */
    public final int getJourneyIndex() {
        return this.journeyIndex;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getOfferIdentifier() {
        return this.offerIdentifier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyFlightSelectionInput)) {
            return false;
        }
        JourneyFlightSelectionInput journeyFlightSelectionInput = (JourneyFlightSelectionInput) other;
        return this.journeyIndex == journeyFlightSelectionInput.journeyIndex && Intrinsics.m123810e(this.offerIdentifier, journeyFlightSelectionInput.offerIdentifier);
    }

    public int hashCode() {
        return (Integer.hashCode(this.journeyIndex) * 31) + this.offerIdentifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "JourneyFlightSelectionInput(journeyIndex=" + this.journeyIndex + ", offerIdentifier=" + this.offerIdentifier + ")";
    }
}
