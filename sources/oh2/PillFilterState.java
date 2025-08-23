package oh2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PillFilterState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0013\u0010\f¨\u0006\u001b"}, m122960d2 = {"Loh2/b;", "", "", "isAvailable", "", "Loh2/a;", "pillFilters", "", "filteredRoomsLabel", "<init>", "(ZLjava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "Ljava/util/List;", "()Ljava/util/List;", "Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oh2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PillFilterState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isAvailable;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PillFilterModel> pillFilters;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String filteredRoomsLabel;

    public PillFilterState(boolean z14, @NotNull List<PillFilterModel> pillFilters, String str) {
        Intrinsics.checkNotNullParameter(pillFilters, "pillFilters");
        this.isAvailable = z14;
        this.pillFilters = pillFilters;
        this.filteredRoomsLabel = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getFilteredRoomsLabel() {
        return this.filteredRoomsLabel;
    }

    @NotNull
    /* renamed from: b */
    public final List<PillFilterModel> m179651b() {
        return this.pillFilters;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PillFilterState)) {
            return false;
        }
        PillFilterState pillFilterState = (PillFilterState) other;
        return this.isAvailable == pillFilterState.isAvailable && Intrinsics.m123810e(this.pillFilters, pillFilterState.pillFilters) && Intrinsics.m123810e(this.filteredRoomsLabel, pillFilterState.filteredRoomsLabel);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isAvailable) * 31) + this.pillFilters.hashCode()) * 31;
        String str = this.filteredRoomsLabel;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "PillFilterState(isAvailable=" + this.isAvailable + ", pillFilters=" + this.pillFilters + ", filteredRoomsLabel=" + this.filteredRoomsLabel + ")";
    }
}
