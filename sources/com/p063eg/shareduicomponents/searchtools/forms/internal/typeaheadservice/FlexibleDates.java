package com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J6\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FlexibleDates;", "", "selectedFlexibleValue", "", "mustIncludeWeekend", "", "searchRanges", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "getSelectedFlexibleValue", "()Ljava/lang/String;", "getMustIncludeWeekend", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSearchRanges", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FlexibleDates;", "equals", "other", "hashCode", "", "toString", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class FlexibleDates {
    public static final int $stable = 8;
    private final Boolean mustIncludeWeekend;

    @NotNull
    private final List<String> searchRanges;
    private final String selectedFlexibleValue;

    public FlexibleDates() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlexibleDates copy$default(FlexibleDates flexibleDates, String str, Boolean bool, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flexibleDates.selectedFlexibleValue;
        }
        if ((i14 & 2) != 0) {
            bool = flexibleDates.mustIncludeWeekend;
        }
        if ((i14 & 4) != 0) {
            list = flexibleDates.searchRanges;
        }
        return flexibleDates.copy(str, bool, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSelectedFlexibleValue() {
        return this.selectedFlexibleValue;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getMustIncludeWeekend() {
        return this.mustIncludeWeekend;
    }

    @NotNull
    public final List<String> component3() {
        return this.searchRanges;
    }

    @NotNull
    public final FlexibleDates copy(String selectedFlexibleValue, Boolean mustIncludeWeekend, @NotNull List<String> searchRanges) {
        Intrinsics.checkNotNullParameter(searchRanges, "searchRanges");
        return new FlexibleDates(selectedFlexibleValue, mustIncludeWeekend, searchRanges);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlexibleDates)) {
            return false;
        }
        FlexibleDates flexibleDates = (FlexibleDates) other;
        return Intrinsics.m123810e(this.selectedFlexibleValue, flexibleDates.selectedFlexibleValue) && Intrinsics.m123810e(this.mustIncludeWeekend, flexibleDates.mustIncludeWeekend) && Intrinsics.m123810e(this.searchRanges, flexibleDates.searchRanges);
    }

    public final Boolean getMustIncludeWeekend() {
        return this.mustIncludeWeekend;
    }

    @NotNull
    public final List<String> getSearchRanges() {
        return this.searchRanges;
    }

    public final String getSelectedFlexibleValue() {
        return this.selectedFlexibleValue;
    }

    public int hashCode() {
        String str = this.selectedFlexibleValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.mustIncludeWeekend;
        return ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31) + this.searchRanges.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlexibleDates(selectedFlexibleValue=" + this.selectedFlexibleValue + ", mustIncludeWeekend=" + this.mustIncludeWeekend + ", searchRanges=" + this.searchRanges + ")";
    }

    public FlexibleDates(String str, Boolean bool, @NotNull List<String> searchRanges) {
        Intrinsics.checkNotNullParameter(searchRanges, "searchRanges");
        this.selectedFlexibleValue = str;
        this.mustIncludeWeekend = bool;
        this.searchRanges = searchRanges;
    }

    public /* synthetic */ FlexibleDates(String str, Boolean bool, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : bool, (i14 & 4) != 0 ? C41063f.m123527n() : list);
    }
}
