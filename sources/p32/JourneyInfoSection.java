package p32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneyDetails.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lp32/x;", "", "Lp32/c;", "airLineInfo", "Lp32/d0;", "timeLineInfo", "<init>", "(Lp32/c;Lp32/d0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lp32/c;", "()Lp32/c;", "b", "Lp32/d0;", "()Lp32/d0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.x, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class JourneyInfoSection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AirLineInfo airLineInfo;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TimeLineInfo timeLineInfo;

    public JourneyInfoSection(@NotNull AirLineInfo airLineInfo, @NotNull TimeLineInfo timeLineInfo) {
        Intrinsics.checkNotNullParameter(airLineInfo, "airLineInfo");
        Intrinsics.checkNotNullParameter(timeLineInfo, "timeLineInfo");
        this.airLineInfo = airLineInfo;
        this.timeLineInfo = timeLineInfo;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AirLineInfo getAirLineInfo() {
        return this.airLineInfo;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TimeLineInfo getTimeLineInfo() {
        return this.timeLineInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyInfoSection)) {
            return false;
        }
        JourneyInfoSection journeyInfoSection = (JourneyInfoSection) other;
        return Intrinsics.m123810e(this.airLineInfo, journeyInfoSection.airLineInfo) && Intrinsics.m123810e(this.timeLineInfo, journeyInfoSection.timeLineInfo);
    }

    public int hashCode() {
        return (this.airLineInfo.hashCode() * 31) + this.timeLineInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "JourneyInfoSection(airLineInfo=" + this.airLineInfo + ", timeLineInfo=" + this.timeLineInfo + ")";
    }
}
