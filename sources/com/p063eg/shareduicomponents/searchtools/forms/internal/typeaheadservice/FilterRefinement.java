package com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterRefinement;", "", "category", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterCategory;", "arrayOfValues", "", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", "searchResult", "", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterCategory;Ljava/util/List;Ljava/lang/String;)V", "getCategory", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterCategory;", "getArrayOfValues", "()Ljava/util/List;", "getSearchResult", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class FilterRefinement {
    public static final int $stable = 8;

    @NotNull
    private final List<FilterValue> arrayOfValues;

    @NotNull
    private final FilterCategory category;
    private final String searchResult;

    public FilterRefinement(@NotNull FilterCategory category, @NotNull List<FilterValue> arrayOfValues, String str) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(arrayOfValues, "arrayOfValues");
        this.category = category;
        this.arrayOfValues = arrayOfValues;
        this.searchResult = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilterRefinement copy$default(FilterRefinement filterRefinement, FilterCategory filterCategory, List list, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            filterCategory = filterRefinement.category;
        }
        if ((i14 & 2) != 0) {
            list = filterRefinement.arrayOfValues;
        }
        if ((i14 & 4) != 0) {
            str = filterRefinement.searchResult;
        }
        return filterRefinement.copy(filterCategory, list, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final FilterCategory getCategory() {
        return this.category;
    }

    @NotNull
    public final List<FilterValue> component2() {
        return this.arrayOfValues;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSearchResult() {
        return this.searchResult;
    }

    @NotNull
    public final FilterRefinement copy(@NotNull FilterCategory category, @NotNull List<FilterValue> arrayOfValues, String searchResult) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(arrayOfValues, "arrayOfValues");
        return new FilterRefinement(category, arrayOfValues, searchResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterRefinement)) {
            return false;
        }
        FilterRefinement filterRefinement = (FilterRefinement) other;
        return Intrinsics.m123810e(this.category, filterRefinement.category) && Intrinsics.m123810e(this.arrayOfValues, filterRefinement.arrayOfValues) && Intrinsics.m123810e(this.searchResult, filterRefinement.searchResult);
    }

    @NotNull
    public final List<FilterValue> getArrayOfValues() {
        return this.arrayOfValues;
    }

    @NotNull
    public final FilterCategory getCategory() {
        return this.category;
    }

    public final String getSearchResult() {
        return this.searchResult;
    }

    public int hashCode() {
        int iHashCode = ((this.category.hashCode() * 31) + this.arrayOfValues.hashCode()) * 31;
        String str = this.searchResult;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "FilterRefinement(category=" + this.category + ", arrayOfValues=" + this.arrayOfValues + ", searchResult=" + this.searchResult + ")";
    }

    public /* synthetic */ FilterRefinement(FilterCategory filterCategory, List list, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(filterCategory, list, (i14 & 4) != 0 ? null : str);
    }
}
