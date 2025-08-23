package w32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\"\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0004j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b`\u0006¢\u0006\u0004\b\n\u0010\u000bJf\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005`\u00062$\b\u0002\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0004j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b`\u0006HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012R3\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005`\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR3\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0004j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b`\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lw32/p;", "", "", "travellerIndex", "Ljava/util/HashMap;", "Lw32/k;", "Lkotlin/collections/HashMap;", "checkboxEnableState", "Lw32/q;", "radioButtonState", "<init>", "(ILjava/util/HashMap;Ljava/util/HashMap;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILjava/util/HashMap;Ljava/util/HashMap;)Lw32/p;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "e", "b", "Ljava/util/HashMap;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/HashMap;", "d", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w32.p, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TravelerData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int travellerIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final HashMap<Integer, EnumC78819k> checkboxEnableState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final HashMap<Integer, WeightSelectionData> radioButtonState;

    public TravelerData(int i14, @NotNull HashMap<Integer, EnumC78819k> checkboxEnableState, @NotNull HashMap<Integer, WeightSelectionData> radioButtonState) {
        Intrinsics.checkNotNullParameter(checkboxEnableState, "checkboxEnableState");
        Intrinsics.checkNotNullParameter(radioButtonState, "radioButtonState");
        this.travellerIndex = i14;
        this.checkboxEnableState = checkboxEnableState;
        this.radioButtonState = radioButtonState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ TravelerData m247538b(TravelerData travelerData, int i14, HashMap map, HashMap map2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = travelerData.travellerIndex;
        }
        if ((i15 & 2) != 0) {
            map = travelerData.checkboxEnableState;
        }
        if ((i15 & 4) != 0) {
            map2 = travelerData.radioButtonState;
        }
        return travelerData.m247539a(i14, map, map2);
    }

    @NotNull
    /* renamed from: a */
    public final TravelerData m247539a(int travellerIndex, @NotNull HashMap<Integer, EnumC78819k> checkboxEnableState, @NotNull HashMap<Integer, WeightSelectionData> radioButtonState) {
        Intrinsics.checkNotNullParameter(checkboxEnableState, "checkboxEnableState");
        Intrinsics.checkNotNullParameter(radioButtonState, "radioButtonState");
        return new TravelerData(travellerIndex, checkboxEnableState, radioButtonState);
    }

    @NotNull
    /* renamed from: c */
    public final HashMap<Integer, EnumC78819k> m247540c() {
        return this.checkboxEnableState;
    }

    @NotNull
    /* renamed from: d */
    public final HashMap<Integer, WeightSelectionData> m247541d() {
        return this.radioButtonState;
    }

    /* renamed from: e, reason: from getter */
    public final int getTravellerIndex() {
        return this.travellerIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerData)) {
            return false;
        }
        TravelerData travelerData = (TravelerData) other;
        return this.travellerIndex == travelerData.travellerIndex && Intrinsics.m123810e(this.checkboxEnableState, travelerData.checkboxEnableState) && Intrinsics.m123810e(this.radioButtonState, travelerData.radioButtonState);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.travellerIndex) * 31) + this.checkboxEnableState.hashCode()) * 31) + this.radioButtonState.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelerData(travellerIndex=" + this.travellerIndex + ", checkboxEnableState=" + this.checkboxEnableState + ", radioButtonState=" + this.radioButtonState + ")";
    }
}
