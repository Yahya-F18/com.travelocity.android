package w32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mp.FlightsClickStreamAnalyticsFragment;
import mp.FlightsEGDSBasicPill;
import org.jetbrains.annotations.NotNull;

/* compiled from: BagDetailsResult.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lw32/n;", "", "Lmp/v4;", "pill", "Lmp/s4;", "actionAnalytics", "<init>", "(Lmp/v4;Lmp/s4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmp/v4;", "b", "()Lmp/v4;", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w32.n, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class JourneyPill {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsEGDSBasicPill pill;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FlightsClickStreamAnalyticsFragment actionAnalytics;

    public JourneyPill(@NotNull FlightsEGDSBasicPill pill, FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment) {
        Intrinsics.checkNotNullParameter(pill, "pill");
        this.pill = pill;
        this.actionAnalytics = flightsClickStreamAnalyticsFragment;
    }

    /* renamed from: a, reason: from getter */
    public final FlightsClickStreamAnalyticsFragment getActionAnalytics() {
        return this.actionAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightsEGDSBasicPill getPill() {
        return this.pill;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyPill)) {
            return false;
        }
        JourneyPill journeyPill = (JourneyPill) other;
        return Intrinsics.m123810e(this.pill, journeyPill.pill) && Intrinsics.m123810e(this.actionAnalytics, journeyPill.actionAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.pill.hashCode() * 31;
        FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment = this.actionAnalytics;
        return iHashCode + (flightsClickStreamAnalyticsFragment == null ? 0 : flightsClickStreamAnalyticsFragment.hashCode());
    }

    @NotNull
    public String toString() {
        return "JourneyPill(pill=" + this.pill + ", actionAnalytics=" + this.actionAnalytics + ")";
    }
}
