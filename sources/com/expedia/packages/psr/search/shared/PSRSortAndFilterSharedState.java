package com.expedia.packages.psr.search.shared;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;

/* compiled from: PSRSortAndFilterSharedState.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, m122960d2 = {"Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedState;", "", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lzj/cb;", "sortAndFilters", "", "fetchResults", "<init>", "(Lmd0/ge3;Lzj/cb;Z)V", "component1", "()Lmd0/ge3;", "component2", "()Lzj/cb;", "component3", "()Z", "copy", "(Lmd0/ge3;Lzj/cb;Z)Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/ge3;", "getShoppingSearchCriteriaInput", "Lzj/cb;", "getSortAndFilters", "Z", "getFetchResults", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PSRSortAndFilterSharedState {
    public static final int $stable = 0;
    private final boolean fetchResults;
    private final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;
    private final ShoppingSortAndFilters sortAndFilters;

    public PSRSortAndFilterSharedState() {
        this(null, null, false, 7, null);
    }

    public static /* synthetic */ PSRSortAndFilterSharedState copy$default(PSRSortAndFilterSharedState pSRSortAndFilterSharedState, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            shoppingSearchCriteriaInput = pSRSortAndFilterSharedState.shoppingSearchCriteriaInput;
        }
        if ((i14 & 2) != 0) {
            shoppingSortAndFilters = pSRSortAndFilterSharedState.sortAndFilters;
        }
        if ((i14 & 4) != 0) {
            z14 = pSRSortAndFilterSharedState.fetchResults;
        }
        return pSRSortAndFilterSharedState.copy(shoppingSearchCriteriaInput, shoppingSortAndFilters, z14);
    }

    /* renamed from: component1, reason: from getter */
    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        return this.shoppingSearchCriteriaInput;
    }

    /* renamed from: component2, reason: from getter */
    public final ShoppingSortAndFilters getSortAndFilters() {
        return this.sortAndFilters;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getFetchResults() {
        return this.fetchResults;
    }

    @NotNull
    public final PSRSortAndFilterSharedState copy(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters sortAndFilters, boolean fetchResults) {
        return new PSRSortAndFilterSharedState(shoppingSearchCriteriaInput, sortAndFilters, fetchResults);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PSRSortAndFilterSharedState)) {
            return false;
        }
        PSRSortAndFilterSharedState pSRSortAndFilterSharedState = (PSRSortAndFilterSharedState) other;
        return Intrinsics.m123810e(this.shoppingSearchCriteriaInput, pSRSortAndFilterSharedState.shoppingSearchCriteriaInput) && Intrinsics.m123810e(this.sortAndFilters, pSRSortAndFilterSharedState.sortAndFilters) && this.fetchResults == pSRSortAndFilterSharedState.fetchResults;
    }

    public final boolean getFetchResults() {
        return this.fetchResults;
    }

    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        return this.shoppingSearchCriteriaInput;
    }

    public final ShoppingSortAndFilters getSortAndFilters() {
        return this.sortAndFilters;
    }

    public int hashCode() {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.shoppingSearchCriteriaInput;
        int iHashCode = (shoppingSearchCriteriaInput == null ? 0 : shoppingSearchCriteriaInput.hashCode()) * 31;
        ShoppingSortAndFilters shoppingSortAndFilters = this.sortAndFilters;
        return ((iHashCode + (shoppingSortAndFilters != null ? shoppingSortAndFilters.hashCode() : 0)) * 31) + Boolean.hashCode(this.fetchResults);
    }

    @NotNull
    public String toString() {
        return "PSRSortAndFilterSharedState(shoppingSearchCriteriaInput=" + this.shoppingSearchCriteriaInput + ", sortAndFilters=" + this.sortAndFilters + ", fetchResults=" + this.fetchResults + ")";
    }

    public PSRSortAndFilterSharedState(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, boolean z14) {
        this.shoppingSearchCriteriaInput = shoppingSearchCriteriaInput;
        this.sortAndFilters = shoppingSortAndFilters;
        this.fetchResults = z14;
    }

    public /* synthetic */ PSRSortAndFilterSharedState(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : shoppingSearchCriteriaInput, (i14 & 2) != 0 ? null : shoppingSortAndFilters, (i14 & 4) != 0 ? false : z14);
    }
}
