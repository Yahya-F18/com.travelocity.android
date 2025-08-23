package com.expedia.packages.psr.search.shared;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;

/* compiled from: PSRSortAndFilterSharedStateHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedStateHandlerImpl;", "Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedStateHandler;", "<init>", "()V", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lzj/cb;", "shoppingSortAndFilters", "", "fetchResults", "", "setSearchCriteria", "(Lmd0/ge3;Lzj/cb;Z)V", "Law3/e0;", "Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedState;", "_viewState", "Law3/e0;", "Law3/s0;", "getViewState", "()Law3/s0;", "viewState", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class PSRSortAndFilterSharedStateHandlerImpl implements PSRSortAndFilterSharedStateHandler {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<PSRSortAndFilterSharedState> _viewState = C5629u0.m25784a(new PSRSortAndFilterSharedState(null, null, false, 7, null));

    @Override // com.expedia.packages.psr.search.shared.PSRSortAndFilterSharedStateHandler
    @NotNull
    public InterfaceC5625s0<PSRSortAndFilterSharedState> getViewState() {
        return this._viewState;
    }

    @Override // com.expedia.packages.psr.search.shared.PSRSortAndFilterSharedStateHandler
    public void setSearchCriteria(@NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, boolean fetchResults) {
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
        InterfaceC5597e0<PSRSortAndFilterSharedState> interfaceC5597e0 = this._viewState;
        PSRSortAndFilterSharedState value = getViewState().getValue();
        if (shoppingSortAndFilters == null) {
            shoppingSortAndFilters = getViewState().getValue().getSortAndFilters();
        }
        interfaceC5597e0.setValue(value.copy(shoppingSearchCriteriaInput, shoppingSortAndFilters, fetchResults));
    }
}
