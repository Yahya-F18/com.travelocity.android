package f42;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSeatMapDataExtension.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0014\u0010\u0015R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lf42/t0;", "", "", "currentLegIndex", "", "Lf42/b;", "currentSeatMap", "<init>", "(ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)V", "b", "Ljava/util/List;", "()Ljava/util/List;", "setCurrentSeatMap", "(Ljava/util/List;)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f42.t0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SeatMapSelectionState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int currentLegIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public List<RouteLevelState> currentSeatMap;

    /* JADX WARN: Multi-variable type inference failed */
    public SeatMapSelectionState() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final int getCurrentLegIndex() {
        return this.currentLegIndex;
    }

    /* renamed from: b */
    public final List<RouteLevelState> m78377b() {
        return this.currentSeatMap;
    }

    /* renamed from: c */
    public final void m78378c(int i14) {
        this.currentLegIndex = i14;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatMapSelectionState)) {
            return false;
        }
        SeatMapSelectionState seatMapSelectionState = (SeatMapSelectionState) other;
        return this.currentLegIndex == seatMapSelectionState.currentLegIndex && Intrinsics.m123810e(this.currentSeatMap, seatMapSelectionState.currentSeatMap);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.currentLegIndex) * 31;
        List<RouteLevelState> list = this.currentSeatMap;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "SeatMapSelectionState(currentLegIndex=" + this.currentLegIndex + ", currentSeatMap=" + this.currentSeatMap + ")";
    }

    public SeatMapSelectionState(int i14, List<RouteLevelState> list) {
        this.currentLegIndex = i14;
        this.currentSeatMap = list;
    }

    public /* synthetic */ SeatMapSelectionState(int i14, List list, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14, (i15 & 2) != 0 ? null : list);
    }
}
