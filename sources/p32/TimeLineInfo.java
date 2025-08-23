package p32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneyDetails.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lp32/d0;", "", "Lp32/e;", "arrival", "departure", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "durationAccessibilityMessage", "<init>", "(Lp32/e;Lp32/e;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lp32/e;", "()Lp32/e;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.d0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TimeLineInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AirportDetails arrival;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AirportDetails departure;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String duration;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String durationAccessibilityMessage;

    public TimeLineInfo(@NotNull AirportDetails arrival, @NotNull AirportDetails departure, @NotNull String duration, String str) {
        Intrinsics.checkNotNullParameter(arrival, "arrival");
        Intrinsics.checkNotNullParameter(departure, "departure");
        Intrinsics.checkNotNullParameter(duration, "duration");
        this.arrival = arrival;
        this.departure = departure;
        this.duration = duration;
        this.durationAccessibilityMessage = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AirportDetails getArrival() {
        return this.arrival;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AirportDetails getDeparture() {
        return this.departure;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    /* renamed from: d, reason: from getter */
    public final String getDurationAccessibilityMessage() {
        return this.durationAccessibilityMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeLineInfo)) {
            return false;
        }
        TimeLineInfo timeLineInfo = (TimeLineInfo) other;
        return Intrinsics.m123810e(this.arrival, timeLineInfo.arrival) && Intrinsics.m123810e(this.departure, timeLineInfo.departure) && Intrinsics.m123810e(this.duration, timeLineInfo.duration) && Intrinsics.m123810e(this.durationAccessibilityMessage, timeLineInfo.durationAccessibilityMessage);
    }

    public int hashCode() {
        int iHashCode = ((((this.arrival.hashCode() * 31) + this.departure.hashCode()) * 31) + this.duration.hashCode()) * 31;
        String str = this.durationAccessibilityMessage;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "TimeLineInfo(arrival=" + this.arrival + ", departure=" + this.departure + ", duration=" + this.duration + ", durationAccessibilityMessage=" + this.durationAccessibilityMessage + ")";
    }
}
