package com.expedia.flights.results.quickFilters.presentation.viewmodel;

import kotlin.AbstractC32877w0;
import kotlin.Metadata;
import kotlin.QuickAccessFilterPillData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsQuickFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/results/quickFilters/presentation/viewmodel/FlightsQuickFilterViewModel;", "", "Lhr2/s0;", "getQuickAccessFilters", "()Lhr2/s0;", "Lkotlin/Function1;", "Lhr2/w0;", "", "getQuickAccessFilterInteractionHandler", "()Lkotlin/jvm/functions/Function1;", "Lmd0/ge3;", "getShoppingSearchCriteriaInput", "()Lmd0/ge3;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsQuickFilterViewModel {
    @NotNull
    Function1<AbstractC32877w0, Unit> getQuickAccessFilterInteractionHandler();

    @NotNull
    QuickAccessFilterPillData getQuickAccessFilters();

    @NotNull
    ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput();
}
