package c52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightJourneyDetailsFragment;
import p714wr.JourneyDetailsExpandableFragment;

/* compiled from: FlightsJourneySummaryLoadedData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lc52/i;", "", "", "Lwr/th$c;", "displayAnalytics", "Lwr/w2$b;", "badge", "<init>", "(Ljava/util/List;Lwr/w2$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Lwr/w2$b;", "()Lwr/w2$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c52.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsSustainabilityBadge {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<JourneyDetailsExpandableFragment.DisplayAnalytic> displayAnalytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FlightJourneyDetailsFragment.Badge badge;

    public FlightsSustainabilityBadge(List<JourneyDetailsExpandableFragment.DisplayAnalytic> list, FlightJourneyDetailsFragment.Badge badge) {
        this.displayAnalytics = list;
        this.badge = badge;
    }

    /* renamed from: a, reason: from getter */
    public final FlightJourneyDetailsFragment.Badge getBadge() {
        return this.badge;
    }

    /* renamed from: b */
    public final List<JourneyDetailsExpandableFragment.DisplayAnalytic> m31508b() {
        return this.displayAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSustainabilityBadge)) {
            return false;
        }
        FlightsSustainabilityBadge flightsSustainabilityBadge = (FlightsSustainabilityBadge) other;
        return Intrinsics.m123810e(this.displayAnalytics, flightsSustainabilityBadge.displayAnalytics) && Intrinsics.m123810e(this.badge, flightsSustainabilityBadge.badge);
    }

    public int hashCode() {
        List<JourneyDetailsExpandableFragment.DisplayAnalytic> list = this.displayAnalytics;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        FlightJourneyDetailsFragment.Badge badge = this.badge;
        return iHashCode + (badge != null ? badge.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsSustainabilityBadge(displayAnalytics=" + this.displayAnalytics + ", badge=" + this.badge + ")";
    }
}
