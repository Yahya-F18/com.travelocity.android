package com.expedia.productsearchresults.presentation.components.lodging;

import br2.InterfaceC6925j;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.DestinationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p254fz.PropertySearchResultCountQuery;
import p813zj.ShoppingSortAndFilterFooter;
import td2.LodgingPropertiesInputState;

/* compiled from: LodgingPropertySearchFooterProvider.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u0004\u0018\u00010\u000b\"\b\b\u0000\u0010\t*\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000f\u001a\u0004\u0018\u00010\u000e\"\b\b\u0000\u0010\t*\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\b\b\u0000\u0010\t*\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingPropertySearchFooterProvider;", "Lbr2/j;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Ltd2/b;", "inputQuery", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Ltd2/b;)V", "Lma/y0$a;", "D", "data", "Lfz/b$b;", "extractSortAndFilter", "(Lma/y0$a;)Lfz/b$b;", "Lzj/fa;", "extractSortAndFilterFooter", "(Lma/y0$a;)Lzj/fa;", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lma/y0;", "updateQuery", "(Lmd0/ge3;)Lma/y0;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Ltd2/b;", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LodgingPropertySearchFooterProvider implements InterfaceC6925j {
    public static final int $stable = 8;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final LodgingPropertiesInputState inputQuery;

    public LodgingPropertySearchFooterProvider(@NotNull BexApiContextInputProvider contextInputProvider, @NotNull LodgingPropertiesInputState inputQuery) {
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(inputQuery, "inputQuery");
        this.contextInputProvider = contextInputProvider;
        this.inputQuery = inputQuery;
    }

    @Override // br2.InterfaceC6925j
    public <D extends InterfaceC46510y0.a> PropertySearchResultCountQuery.Data extractSortAndFilter(D data) {
        if (data instanceof PropertySearchResultCountQuery.Data) {
            return (PropertySearchResultCountQuery.Data) data;
        }
        return null;
    }

    @Override // br2.InterfaceC6925j
    public <D extends InterfaceC46510y0.a> ShoppingSortAndFilterFooter extractSortAndFilterFooter(D data) {
        PropertySearchResultCountQuery.PropertySearch gVarM85003a;
        PropertySearchResultCountQuery.UniversalSortAndFilter jVarM85015b;
        PropertySearchResultCountQuery.Data bVar = data instanceof PropertySearchResultCountQuery.Data ? (PropertySearchResultCountQuery.Data) data : null;
        if (bVar == null || (gVarM85003a = bVar.getPropertySearch()) == null || (jVarM85015b = gVarM85003a.getUniversalSortAndFilter()) == null) {
            return null;
        }
        return jVarM85015b.getShoppingSortAndFilterFooter();
    }

    @Override // br2.InterfaceC6925j
    @NotNull
    public <D extends InterfaceC46510y0.a> InterfaceC46510y0<D> updateQuery(@NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        PrimaryPropertyCriteriaInput primary;
        DestinationInput destination;
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
        ContextInput contextInput = this.contextInputProvider.getContextInput();
        PropertySearchCriteriaInput propertySearchCriteriaInputM225343g = this.inputQuery.getPropertySearchCriteria();
        DestinationInput destinationInput = (propertySearchCriteriaInputM225343g == null || (primary = propertySearchCriteriaInputM225343g.getPrimary()) == null || (destination = primary.getDestination()) == null) ? new DestinationInput(null, null, null, null, null, null, null, 127, null) : destination;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(this.inputQuery.getShoppingContext());
        PropertySearchCriteriaInput propertySearchCriteriaInputM225343g2 = this.inputQuery.getPropertySearchCriteria();
        return new PropertySearchResultCountQuery(contextInput, companion.m146519c(propertySearchCriteriaInputM225343g2 != null ? PropertySearchCriteriaInput.m161534b(propertySearchCriteriaInputM225343g2, null, companion.m146519c(shoppingSearchCriteriaInput), 1, null) : null), abstractC46506w0M146519c, destinationInput, null, null, 48, null);
    }
}
