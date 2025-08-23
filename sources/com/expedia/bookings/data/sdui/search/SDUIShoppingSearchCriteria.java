package com.expedia.bookings.data.sdui.search;

import com.expedia.bookings.data.sdui.SDUIBooleanArg;
import com.expedia.bookings.data.sdui.SDUIDateArg;
import com.expedia.bookings.data.sdui.SDUIIntArg;
import com.expedia.bookings.data.sdui.SDUIRangeArg;
import com.expedia.bookings.data.sdui.SDUIStringArg;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIShoppingSearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0003HÆ\u0003JY\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/SDUIShoppingSearchCriteria;", "", "booleans", "", "Lcom/expedia/bookings/data/sdui/SDUIBooleanArg;", "counts", "Lcom/expedia/bookings/data/sdui/SDUIIntArg;", "dates", "Lcom/expedia/bookings/data/sdui/SDUIDateArg;", "ranges", "Lcom/expedia/bookings/data/sdui/SDUIRangeArg;", "selections", "Lcom/expedia/bookings/data/sdui/SDUIStringArg;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBooleans", "()Ljava/util/List;", "getCounts", "getDates", "getRanges", "getSelections", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIShoppingSearchCriteria {

    @NotNull
    private final List<SDUIBooleanArg> booleans;

    @NotNull
    private final List<SDUIIntArg> counts;

    @NotNull
    private final List<SDUIDateArg> dates;

    @NotNull
    private final List<SDUIRangeArg> ranges;

    @NotNull
    private final List<SDUIStringArg> selections;

    public SDUIShoppingSearchCriteria() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ SDUIShoppingSearchCriteria copy$default(SDUIShoppingSearchCriteria sDUIShoppingSearchCriteria, List list, List list2, List list3, List list4, List list5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = sDUIShoppingSearchCriteria.booleans;
        }
        if ((i14 & 2) != 0) {
            list2 = sDUIShoppingSearchCriteria.counts;
        }
        if ((i14 & 4) != 0) {
            list3 = sDUIShoppingSearchCriteria.dates;
        }
        if ((i14 & 8) != 0) {
            list4 = sDUIShoppingSearchCriteria.ranges;
        }
        if ((i14 & 16) != 0) {
            list5 = sDUIShoppingSearchCriteria.selections;
        }
        List list6 = list5;
        List list7 = list3;
        return sDUIShoppingSearchCriteria.copy(list, list2, list7, list4, list6);
    }

    @NotNull
    public final List<SDUIBooleanArg> component1() {
        return this.booleans;
    }

    @NotNull
    public final List<SDUIIntArg> component2() {
        return this.counts;
    }

    @NotNull
    public final List<SDUIDateArg> component3() {
        return this.dates;
    }

    @NotNull
    public final List<SDUIRangeArg> component4() {
        return this.ranges;
    }

    @NotNull
    public final List<SDUIStringArg> component5() {
        return this.selections;
    }

    @NotNull
    public final SDUIShoppingSearchCriteria copy(@NotNull List<SDUIBooleanArg> booleans, @NotNull List<SDUIIntArg> counts, @NotNull List<SDUIDateArg> dates, @NotNull List<SDUIRangeArg> ranges, @NotNull List<SDUIStringArg> selections) {
        Intrinsics.checkNotNullParameter(booleans, "booleans");
        Intrinsics.checkNotNullParameter(counts, "counts");
        Intrinsics.checkNotNullParameter(dates, "dates");
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        Intrinsics.checkNotNullParameter(selections, "selections");
        return new SDUIShoppingSearchCriteria(booleans, counts, dates, ranges, selections);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIShoppingSearchCriteria)) {
            return false;
        }
        SDUIShoppingSearchCriteria sDUIShoppingSearchCriteria = (SDUIShoppingSearchCriteria) other;
        return Intrinsics.m123810e(this.booleans, sDUIShoppingSearchCriteria.booleans) && Intrinsics.m123810e(this.counts, sDUIShoppingSearchCriteria.counts) && Intrinsics.m123810e(this.dates, sDUIShoppingSearchCriteria.dates) && Intrinsics.m123810e(this.ranges, sDUIShoppingSearchCriteria.ranges) && Intrinsics.m123810e(this.selections, sDUIShoppingSearchCriteria.selections);
    }

    @NotNull
    public final List<SDUIBooleanArg> getBooleans() {
        return this.booleans;
    }

    @NotNull
    public final List<SDUIIntArg> getCounts() {
        return this.counts;
    }

    @NotNull
    public final List<SDUIDateArg> getDates() {
        return this.dates;
    }

    @NotNull
    public final List<SDUIRangeArg> getRanges() {
        return this.ranges;
    }

    @NotNull
    public final List<SDUIStringArg> getSelections() {
        return this.selections;
    }

    public int hashCode() {
        return (((((((this.booleans.hashCode() * 31) + this.counts.hashCode()) * 31) + this.dates.hashCode()) * 31) + this.ranges.hashCode()) * 31) + this.selections.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIShoppingSearchCriteria(booleans=" + this.booleans + ", counts=" + this.counts + ", dates=" + this.dates + ", ranges=" + this.ranges + ", selections=" + this.selections + ")";
    }

    public SDUIShoppingSearchCriteria(@NotNull List<SDUIBooleanArg> booleans, @NotNull List<SDUIIntArg> counts, @NotNull List<SDUIDateArg> dates, @NotNull List<SDUIRangeArg> ranges, @NotNull List<SDUIStringArg> selections) {
        Intrinsics.checkNotNullParameter(booleans, "booleans");
        Intrinsics.checkNotNullParameter(counts, "counts");
        Intrinsics.checkNotNullParameter(dates, "dates");
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        Intrinsics.checkNotNullParameter(selections, "selections");
        this.booleans = booleans;
        this.counts = counts;
        this.dates = dates;
        this.ranges = ranges;
        this.selections = selections;
    }

    public /* synthetic */ SDUIShoppingSearchCriteria(List list, List list2, List list3, List list4, List list5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41063f.m123527n() : list, (i14 & 2) != 0 ? C41063f.m123527n() : list2, (i14 & 4) != 0 ? C41063f.m123527n() : list3, (i14 & 8) != 0 ? C41063f.m123527n() : list4, (i14 & 16) != 0 ? C41063f.m123527n() : list5);
    }
}
