package w22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.gb1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatSelectionHelper.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0016\u0010\u0017R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lw22/l1;", "", "", "currentLegIndex", "", "Lw22/g0;", "currentSeatMap", "Lmd0/gb1;", "flightsExperience", "<init>", "(ILjava/util/List;Lmd0/gb1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)V", "b", "Ljava/util/List;", "()Ljava/util/List;", "setCurrentSeatMap", "(Ljava/util/List;)V", "Lmd0/gb1;", "getFlightsExperience", "()Lmd0/gb1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w22.l1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SeatMapUiState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int currentLegIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public List<LegLevelState> currentSeatMap;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final gb1 flightsExperience;

    public SeatMapUiState() {
        this(0, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getCurrentLegIndex() {
        return this.currentLegIndex;
    }

    /* renamed from: b */
    public final List<LegLevelState> m247379b() {
        return this.currentSeatMap;
    }

    /* renamed from: c */
    public final void m247380c(int i14) {
        this.currentLegIndex = i14;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatMapUiState)) {
            return false;
        }
        SeatMapUiState seatMapUiState = (SeatMapUiState) other;
        return this.currentLegIndex == seatMapUiState.currentLegIndex && Intrinsics.m123810e(this.currentSeatMap, seatMapUiState.currentSeatMap) && this.flightsExperience == seatMapUiState.flightsExperience;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.currentLegIndex) * 31;
        List<LegLevelState> list = this.currentSeatMap;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        gb1 gb1Var = this.flightsExperience;
        return iHashCode2 + (gb1Var != null ? gb1Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SeatMapUiState(currentLegIndex=" + this.currentLegIndex + ", currentSeatMap=" + this.currentSeatMap + ", flightsExperience=" + this.flightsExperience + ")";
    }

    public SeatMapUiState(int i14, List<LegLevelState> list, gb1 gb1Var) {
        this.currentLegIndex = i14;
        this.currentSeatMap = list;
        this.flightsExperience = gb1Var;
    }

    public /* synthetic */ SeatMapUiState(int i14, List list, gb1 gb1Var, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14, (i15 & 2) != 0 ? null : list, (i15 & 4) != 0 ? null : gb1Var);
    }
}
