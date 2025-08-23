package uw2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripLiteEntryPointSearchContext.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Luw2/d;", "", "", "selectedFlexibleValue", "", "mustIncludeWeekend", "", "searchRanges", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Ljava/util/List;", "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uw2.d, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TripLiteEntryPointLodgingFlexibleDatesContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String selectedFlexibleValue;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Boolean mustIncludeWeekend;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> searchRanges;

    public TripLiteEntryPointLodgingFlexibleDatesContext() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final Boolean getMustIncludeWeekend() {
        return this.mustIncludeWeekend;
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m240451b() {
        return this.searchRanges;
    }

    /* renamed from: c, reason: from getter */
    public final String getSelectedFlexibleValue() {
        return this.selectedFlexibleValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripLiteEntryPointLodgingFlexibleDatesContext)) {
            return false;
        }
        TripLiteEntryPointLodgingFlexibleDatesContext tripLiteEntryPointLodgingFlexibleDatesContext = (TripLiteEntryPointLodgingFlexibleDatesContext) other;
        return Intrinsics.m123810e(this.selectedFlexibleValue, tripLiteEntryPointLodgingFlexibleDatesContext.selectedFlexibleValue) && Intrinsics.m123810e(this.mustIncludeWeekend, tripLiteEntryPointLodgingFlexibleDatesContext.mustIncludeWeekend) && Intrinsics.m123810e(this.searchRanges, tripLiteEntryPointLodgingFlexibleDatesContext.searchRanges);
    }

    public int hashCode() {
        String str = this.selectedFlexibleValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.mustIncludeWeekend;
        return ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31) + this.searchRanges.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripLiteEntryPointLodgingFlexibleDatesContext(selectedFlexibleValue=" + this.selectedFlexibleValue + ", mustIncludeWeekend=" + this.mustIncludeWeekend + ", searchRanges=" + this.searchRanges + ")";
    }

    public TripLiteEntryPointLodgingFlexibleDatesContext(String str, Boolean bool, @NotNull List<String> searchRanges) {
        Intrinsics.checkNotNullParameter(searchRanges, "searchRanges");
        this.selectedFlexibleValue = str;
        this.mustIncludeWeekend = bool;
        this.searchRanges = searchRanges;
    }

    public /* synthetic */ TripLiteEntryPointLodgingFlexibleDatesContext(String str, Boolean bool, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : bool, (i14 & 4) != 0 ? C41063f.m123527n() : list);
    }
}
