package com.expedia.packages.psr.search.shared;

import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;

/* compiled from: PSRSortAndFilterSharedStateHandler.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J-\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedStateHandler;", "", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lzj/cb;", "shoppingSortAndFilters", "", "fetchResults", "", "setSearchCriteria", "(Lmd0/ge3;Lzj/cb;Z)V", "Law3/s0;", "Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedState;", "getViewState", "()Law3/s0;", "viewState", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PSRSortAndFilterSharedStateHandler {

    /* compiled from: PSRSortAndFilterSharedStateHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void setSearchCriteria$default(PSRSortAndFilterSharedStateHandler pSRSortAndFilterSharedStateHandler, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSearchCriteria");
            }
            if ((i14 & 2) != 0) {
                shoppingSortAndFilters = null;
            }
            if ((i14 & 4) != 0) {
                z14 = false;
            }
            pSRSortAndFilterSharedStateHandler.setSearchCriteria(shoppingSearchCriteriaInput, shoppingSortAndFilters, z14);
        }
    }

    @NotNull
    InterfaceC5625s0<PSRSortAndFilterSharedState> getViewState();

    void setSearchCriteria(@NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, boolean fetchResults);
}
