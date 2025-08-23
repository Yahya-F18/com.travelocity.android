package com.expedia.productsearchresults.presentation;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSearchResultsViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/SortAndFilterState;", "", "showMapPill", "", "showFiltersOnMapMode", "showFiltersOnListMode", "<init>", "(ZZZ)V", "getShowMapPill", "()Z", "getShowFiltersOnMapMode", "getShowFiltersOnListMode", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class SortAndFilterState {
    public static final int $stable = 0;
    private final boolean showFiltersOnListMode;
    private final boolean showFiltersOnMapMode;
    private final boolean showMapPill;

    public SortAndFilterState(boolean z14, boolean z15, boolean z16) {
        this.showMapPill = z14;
        this.showFiltersOnMapMode = z15;
        this.showFiltersOnListMode = z16;
    }

    public static /* synthetic */ SortAndFilterState copy$default(SortAndFilterState sortAndFilterState, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = sortAndFilterState.showMapPill;
        }
        if ((i14 & 2) != 0) {
            z15 = sortAndFilterState.showFiltersOnMapMode;
        }
        if ((i14 & 4) != 0) {
            z16 = sortAndFilterState.showFiltersOnListMode;
        }
        return sortAndFilterState.copy(z14, z15, z16);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getShowMapPill() {
        return this.showMapPill;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getShowFiltersOnMapMode() {
        return this.showFiltersOnMapMode;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getShowFiltersOnListMode() {
        return this.showFiltersOnListMode;
    }

    @NotNull
    public final SortAndFilterState copy(boolean showMapPill, boolean showFiltersOnMapMode, boolean showFiltersOnListMode) {
        return new SortAndFilterState(showMapPill, showFiltersOnMapMode, showFiltersOnListMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SortAndFilterState)) {
            return false;
        }
        SortAndFilterState sortAndFilterState = (SortAndFilterState) other;
        return this.showMapPill == sortAndFilterState.showMapPill && this.showFiltersOnMapMode == sortAndFilterState.showFiltersOnMapMode && this.showFiltersOnListMode == sortAndFilterState.showFiltersOnListMode;
    }

    public final boolean getShowFiltersOnListMode() {
        return this.showFiltersOnListMode;
    }

    public final boolean getShowFiltersOnMapMode() {
        return this.showFiltersOnMapMode;
    }

    public final boolean getShowMapPill() {
        return this.showMapPill;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.showMapPill) * 31) + Boolean.hashCode(this.showFiltersOnMapMode)) * 31) + Boolean.hashCode(this.showFiltersOnListMode);
    }

    @NotNull
    public String toString() {
        return "SortAndFilterState(showMapPill=" + this.showMapPill + ", showFiltersOnMapMode=" + this.showFiltersOnMapMode + ", showFiltersOnListMode=" + this.showFiltersOnListMode + ")";
    }
}
