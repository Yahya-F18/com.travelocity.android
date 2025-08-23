package w32;

import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaggageSteppedAncillaryAction.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lw32/q;", "", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "Lw32/o;", "state", "<init>", "(ILw32/o;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILw32/o;)Lw32/q;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lw32/o;", "d", "()Lw32/o;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w32.q, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class WeightSelectionData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int selectedIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC78823o state;

    public WeightSelectionData(int i14, @NotNull EnumC78823o state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.selectedIndex = i14;
        this.state = state;
    }

    /* renamed from: b */
    public static /* synthetic */ WeightSelectionData m247543b(WeightSelectionData weightSelectionData, int i14, EnumC78823o enumC78823o, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = weightSelectionData.selectedIndex;
        }
        if ((i15 & 2) != 0) {
            enumC78823o = weightSelectionData.state;
        }
        return weightSelectionData.m247544a(i14, enumC78823o);
    }

    @NotNull
    /* renamed from: a */
    public final WeightSelectionData m247544a(int selectedIndex, @NotNull EnumC78823o state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new WeightSelectionData(selectedIndex, state);
    }

    /* renamed from: c, reason: from getter */
    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC78823o getState() {
        return this.state;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeightSelectionData)) {
            return false;
        }
        WeightSelectionData weightSelectionData = (WeightSelectionData) other;
        return this.selectedIndex == weightSelectionData.selectedIndex && this.state == weightSelectionData.state;
    }

    public int hashCode() {
        return (Integer.hashCode(this.selectedIndex) * 31) + this.state.hashCode();
    }

    @NotNull
    public String toString() {
        return "WeightSelectionData(selectedIndex=" + this.selectedIndex + ", state=" + this.state + ")";
    }
}
