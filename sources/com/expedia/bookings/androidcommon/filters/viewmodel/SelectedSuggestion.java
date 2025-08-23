package com.expedia.bookings.androidcommon.filters.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterSectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/SelectedSuggestion;", "", "filterOptions", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "value", "", "<init>", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;Ljava/lang/String;)V", "getFilterOptions", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SelectedSuggestion {
    public static final int $stable = 8;

    @NotNull
    private final FilterOptions filterOptions;

    @NotNull
    private final String value;

    public SelectedSuggestion(@NotNull FilterOptions filterOptions, @NotNull String value) {
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        Intrinsics.checkNotNullParameter(value, "value");
        this.filterOptions = filterOptions;
        this.value = value;
    }

    public static /* synthetic */ SelectedSuggestion copy$default(SelectedSuggestion selectedSuggestion, FilterOptions filterOptions, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            filterOptions = selectedSuggestion.filterOptions;
        }
        if ((i14 & 2) != 0) {
            str = selectedSuggestion.value;
        }
        return selectedSuggestion.copy(filterOptions, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final FilterOptions getFilterOptions() {
        return this.filterOptions;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final SelectedSuggestion copy(@NotNull FilterOptions filterOptions, @NotNull String value) {
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        Intrinsics.checkNotNullParameter(value, "value");
        return new SelectedSuggestion(filterOptions, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedSuggestion)) {
            return false;
        }
        SelectedSuggestion selectedSuggestion = (SelectedSuggestion) other;
        return Intrinsics.m123810e(this.filterOptions, selectedSuggestion.filterOptions) && Intrinsics.m123810e(this.value, selectedSuggestion.value);
    }

    @NotNull
    public final FilterOptions getFilterOptions() {
        return this.filterOptions;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.filterOptions.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "SelectedSuggestion(filterOptions=" + this.filterOptions + ", value=" + this.value + ")";
    }
}
