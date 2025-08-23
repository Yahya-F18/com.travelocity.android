package br2;

import kotlin.Metadata;
import ma.InterfaceC46510y0;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p254fz.PropertySearchResultCountQuery;
import p813zj.ShoppingSortAndFilterFooter;

/* compiled from: SortAndFilterFooterProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u0004\u0018\u00010\n\"\b\b\u0000\u0010\u0003*\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\u0004\u0018\u00010\r\"\b\b\u0000\u0010\u0003*\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lbr2/j;", "", "Lma/y0$a;", "D", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lma/y0;", "updateQuery", "(Lmd0/ge3;)Lma/y0;", "data", "Lzj/fa;", "extractSortAndFilterFooter", "(Lma/y0$a;)Lzj/fa;", "Lfz/b$b;", "extractSortAndFilter", "(Lma/y0$a;)Lfz/b$b;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: br2.j */
/* loaded from: classes2.dex */
public interface InterfaceC6925j {
    <D extends InterfaceC46510y0.a> PropertySearchResultCountQuery.Data extractSortAndFilter(D data);

    <D extends InterfaceC46510y0.a> ShoppingSortAndFilterFooter extractSortAndFilterFooter(D data);

    @NotNull
    <D extends InterfaceC46510y0.a> InterfaceC46510y0<D> updateQuery(@NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput);
}
