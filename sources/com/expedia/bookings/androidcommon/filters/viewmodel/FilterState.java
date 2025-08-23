package com.expedia.bookings.androidcommon.filters.viewmodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterSectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterState;", "", "sectionsPassedThrough", "", "", "filter", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "state", "", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;Z)V", "getSectionsPassedThrough", "()Ljava/util/List;", "getFilter", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "getState", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class FilterState {
    public static final int $stable = 8;

    @NotNull
    private final Option filter;

    @NotNull
    private final List<Integer> sectionsPassedThrough;
    private final boolean state;

    public FilterState(@NotNull List<Integer> sectionsPassedThrough, @NotNull Option filter, boolean z14) {
        Intrinsics.checkNotNullParameter(sectionsPassedThrough, "sectionsPassedThrough");
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.sectionsPassedThrough = sectionsPassedThrough;
        this.filter = filter;
        this.state = z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilterState copy$default(FilterState filterState, List list, Option option, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = filterState.sectionsPassedThrough;
        }
        if ((i14 & 2) != 0) {
            option = filterState.filter;
        }
        if ((i14 & 4) != 0) {
            z14 = filterState.state;
        }
        return filterState.copy(list, option, z14);
    }

    @NotNull
    public final List<Integer> component1() {
        return this.sectionsPassedThrough;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Option getFilter() {
        return this.filter;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getState() {
        return this.state;
    }

    @NotNull
    public final FilterState copy(@NotNull List<Integer> sectionsPassedThrough, @NotNull Option filter, boolean state) {
        Intrinsics.checkNotNullParameter(sectionsPassedThrough, "sectionsPassedThrough");
        Intrinsics.checkNotNullParameter(filter, "filter");
        return new FilterState(sectionsPassedThrough, filter, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterState)) {
            return false;
        }
        FilterState filterState = (FilterState) other;
        return Intrinsics.m123810e(this.sectionsPassedThrough, filterState.sectionsPassedThrough) && Intrinsics.m123810e(this.filter, filterState.filter) && this.state == filterState.state;
    }

    @NotNull
    public final Option getFilter() {
        return this.filter;
    }

    @NotNull
    public final List<Integer> getSectionsPassedThrough() {
        return this.sectionsPassedThrough;
    }

    public final boolean getState() {
        return this.state;
    }

    public int hashCode() {
        return (((this.sectionsPassedThrough.hashCode() * 31) + this.filter.hashCode()) * 31) + Boolean.hashCode(this.state);
    }

    @NotNull
    public String toString() {
        return "FilterState(sectionsPassedThrough=" + this.sectionsPassedThrough + ", filter=" + this.filter + ", state=" + this.state + ")";
    }
}
