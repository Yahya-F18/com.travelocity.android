package com.expedia.hotels.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;

/* compiled from: HotelSortAndFilterManager.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, m122960d2 = {"Lcom/expedia/hotels/utils/SortAndFilterData;", "", "Lzj/cb;", "sortAndFilter", "Lmd0/ge3;", "criteriaInput", "", "regionId", "<init>", "(Lzj/cb;Lmd0/ge3;Ljava/lang/String;)V", "component1", "()Lzj/cb;", "component2", "()Lmd0/ge3;", "component3", "()Ljava/lang/String;", "copy", "(Lzj/cb;Lmd0/ge3;Ljava/lang/String;)Lcom/expedia/hotels/utils/SortAndFilterData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lzj/cb;", "getSortAndFilter", "Lmd0/ge3;", "getCriteriaInput", "Ljava/lang/String;", "getRegionId", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SortAndFilterData {
    public static final int $stable = 8;
    private final ShoppingSearchCriteriaInput criteriaInput;
    private final String regionId;
    private final ShoppingSortAndFilters sortAndFilter;

    public SortAndFilterData(ShoppingSortAndFilters shoppingSortAndFilters, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, String str) {
        this.sortAndFilter = shoppingSortAndFilters;
        this.criteriaInput = shoppingSearchCriteriaInput;
        this.regionId = str;
    }

    public static /* synthetic */ SortAndFilterData copy$default(SortAndFilterData sortAndFilterData, ShoppingSortAndFilters shoppingSortAndFilters, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            shoppingSortAndFilters = sortAndFilterData.sortAndFilter;
        }
        if ((i14 & 2) != 0) {
            shoppingSearchCriteriaInput = sortAndFilterData.criteriaInput;
        }
        if ((i14 & 4) != 0) {
            str = sortAndFilterData.regionId;
        }
        return sortAndFilterData.copy(shoppingSortAndFilters, shoppingSearchCriteriaInput, str);
    }

    /* renamed from: component1, reason: from getter */
    public final ShoppingSortAndFilters getSortAndFilter() {
        return this.sortAndFilter;
    }

    /* renamed from: component2, reason: from getter */
    public final ShoppingSearchCriteriaInput getCriteriaInput() {
        return this.criteriaInput;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final SortAndFilterData copy(ShoppingSortAndFilters sortAndFilter, ShoppingSearchCriteriaInput criteriaInput, String regionId) {
        return new SortAndFilterData(sortAndFilter, criteriaInput, regionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SortAndFilterData)) {
            return false;
        }
        SortAndFilterData sortAndFilterData = (SortAndFilterData) other;
        return Intrinsics.m123810e(this.sortAndFilter, sortAndFilterData.sortAndFilter) && Intrinsics.m123810e(this.criteriaInput, sortAndFilterData.criteriaInput) && Intrinsics.m123810e(this.regionId, sortAndFilterData.regionId);
    }

    public final ShoppingSearchCriteriaInput getCriteriaInput() {
        return this.criteriaInput;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final ShoppingSortAndFilters getSortAndFilter() {
        return this.sortAndFilter;
    }

    public int hashCode() {
        ShoppingSortAndFilters shoppingSortAndFilters = this.sortAndFilter;
        int iHashCode = (shoppingSortAndFilters == null ? 0 : shoppingSortAndFilters.hashCode()) * 31;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.criteriaInput;
        int iHashCode2 = (iHashCode + (shoppingSearchCriteriaInput == null ? 0 : shoppingSearchCriteriaInput.hashCode())) * 31;
        String str = this.regionId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SortAndFilterData(sortAndFilter=" + this.sortAndFilter + ", criteriaInput=" + this.criteriaInput + ", regionId=" + this.regionId + ")";
    }
}
