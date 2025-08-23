package u90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUICreateTripItineraryTemplatePrimer.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lu90/d0;", "Lma/m0;", "", "tripId", "", "pollingInterval", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Integer;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.d0, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUICreateTripItineraryTemplatePrimer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer pollingInterval;

    public TripsUICreateTripItineraryTemplatePrimer(@NotNull String tripId, Integer num) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.tripId = tripId;
        this.pollingInterval = num;
    }

    /* renamed from: a, reason: from getter */
    public final Integer getPollingInterval() {
        return this.pollingInterval;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUICreateTripItineraryTemplatePrimer)) {
            return false;
        }
        TripsUICreateTripItineraryTemplatePrimer tripsUICreateTripItineraryTemplatePrimer = (TripsUICreateTripItineraryTemplatePrimer) other;
        return Intrinsics.m123810e(this.tripId, tripsUICreateTripItineraryTemplatePrimer.tripId) && Intrinsics.m123810e(this.pollingInterval, tripsUICreateTripItineraryTemplatePrimer.pollingInterval);
    }

    public int hashCode() {
        int iHashCode = this.tripId.hashCode() * 31;
        Integer num = this.pollingInterval;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsUICreateTripItineraryTemplatePrimer(tripId=" + this.tripId + ", pollingInterval=" + this.pollingInterval + ")";
    }
}
