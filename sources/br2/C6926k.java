package br2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.DestinationInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import or2.C58282h;
import org.jetbrains.annotations.NotNull;
import p254fz.PropertySearchResultCountQuery;
import p325iv.PropertySearchUniversalFiltersQuery;
import p813zj.QuickAccessFiltersOnShoppingSortAndFilters;
import p813zj.ShoppingSortAndFilterFooter;
import p813zj.ShoppingSortAndFilters;

/* compiled from: SortAndFilterFooterProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\t*\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u0004\u0018\u00010\u0010\"\b\b\u0000\u0010\t*\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\u0004\u0018\u00010\u0013\"\b\b\u0000\u0010\t*\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lbr2/k;", "Lbr2/j;", "Lor2/h;", "sortAndFilterViewModel", "Lmd0/u40;", "context", "<init>", "(Lor2/h;Lmd0/u40;)V", "Lma/y0$a;", "D", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lma/y0;", "updateQuery", "(Lmd0/ge3;)Lma/y0;", "data", "Lzj/fa;", "extractSortAndFilterFooter", "(Lma/y0$a;)Lzj/fa;", "Lfz/b$b;", "extractSortAndFilter", "(Lma/y0$a;)Lfz/b$b;", "Liv/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liv/c;", "getResultsCountQuery", "()Liv/c;", "setResultsCountQuery", "(Liv/c;)V", "resultsCountQuery", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: br2.k */
/* loaded from: classes2.dex */
public final class C6926k implements InterfaceC6925j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public PropertySearchUniversalFiltersQuery resultsCountQuery;

    public C6926k(@NotNull C58282h sortAndFilterViewModel, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(sortAndFilterViewModel, "sortAndFilterViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        DestinationInput destinationInputM182364T3 = sortAndFilterViewModel.m182364T3();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        this.resultsCountQuery = new PropertySearchUniversalFiltersQuery(context, destinationInputM182364T3, null, companion.m146519c(sortAndFilterViewModel.getProductShoppingCriteriaInput()), null, null, companion.m146519c(sortAndFilterViewModel.getPropertySearchCriteriaInput()), null, null, null, null, 1972, null);
    }

    @Override // br2.InterfaceC6925j
    public <D extends InterfaceC46510y0.a> PropertySearchResultCountQuery.Data extractSortAndFilter(D data) {
        return null;
    }

    @Override // br2.InterfaceC6925j
    public <D extends InterfaceC46510y0.a> ShoppingSortAndFilterFooter extractSortAndFilterFooter(D data) {
        ShoppingSortAndFilters shoppingSortAndFilters;
        QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters;
        ShoppingSortAndFilterFooter shoppingSortAndFilterFooter;
        PropertySearchUniversalFiltersQuery.PropertySearch propertySearch;
        PropertySearchUniversalFiltersQuery.Data data2 = data instanceof PropertySearchUniversalFiltersQuery.Data ? (PropertySearchUniversalFiltersQuery.Data) data : null;
        PropertySearchUniversalFiltersQuery.UniversalSortAndFilter universalSortAndFilter = (data2 == null || (propertySearch = data2.getPropertySearch()) == null) ? null : propertySearch.getUniversalSortAndFilter();
        if (universalSortAndFilter != null && (shoppingSortAndFilters = universalSortAndFilter.getShoppingSortAndFilters()) != null && (quickAccessFiltersOnShoppingSortAndFilters = shoppingSortAndFilters.getQuickAccessFiltersOnShoppingSortAndFilters()) != null && (shoppingSortAndFilterFooter = quickAccessFiltersOnShoppingSortAndFilters.getShoppingSortAndFilterFooter()) != null) {
            return shoppingSortAndFilterFooter;
        }
        if (universalSortAndFilter != null) {
            return universalSortAndFilter.getShoppingSortAndFilterFooter();
        }
        return null;
    }

    @Override // br2.InterfaceC6925j
    @NotNull
    public <D extends InterfaceC46510y0.a> InterfaceC46510y0<D> updateQuery(@NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
        PropertySearchUniversalFiltersQuery propertySearchUniversalFiltersQuery = this.resultsCountQuery;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = propertySearchUniversalFiltersQuery.m106633d().m146515a();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(propertySearchCriteriaInputM146515a != null ? PropertySearchCriteriaInput.m161534b(propertySearchCriteriaInputM146515a, null, companion.m146519c(shoppingSearchCriteriaInput), 1, null) : null);
        ProductShoppingCriteriaInput productShoppingCriteriaInputM146515a = this.resultsCountQuery.m106639j().m146515a();
        PropertySearchUniversalFiltersQuery propertySearchUniversalFiltersQueryM106630b = PropertySearchUniversalFiltersQuery.m106630b(propertySearchUniversalFiltersQuery, null, null, null, companion.m146519c(productShoppingCriteriaInputM146515a != null ? ProductShoppingCriteriaInput.m158842b(productShoppingCriteriaInputM146515a, null, companion.m146519c(shoppingSearchCriteriaInput), 1, null) : null), null, null, abstractC46506w0M146519c, null, null, null, null, 1975, null);
        this.resultsCountQuery = propertySearchUniversalFiltersQueryM106630b;
        Intrinsics.m123813h(propertySearchUniversalFiltersQueryM106630b, "null cannot be cast to non-null type com.apollographql.apollo.api.Query<D of com.eg.shareduicomponents.sortandfilter.dynamicfooter.SortAndFilterFooterProviderImpl.updateQuery>");
        return propertySearchUniversalFiltersQueryM106630b;
    }
}
