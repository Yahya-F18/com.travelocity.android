package com.expedia.flights.searchresults.utils;

import com.expedia.flights.searchresults.domain.FlightSearchComponentIdentifier;
import com.expedia.flights.searchresults.presentation.items.samples.CustomerNotificationViewFactory;
import com.expedia.flights.searchresults.presentation.items.samples.FlexGridContainerViewFactory;
import com.expedia.flights.searchresults.presentation.items.samples.FlexGridViewFactory;
import com.expedia.flights.searchresults.presentation.items.samples.OneKeyBannerViewFactory;
import com.expedia.flights.searchresults.presentation.items.samples.PriceInsightsViewFactory;
import com.expedia.flights.searchresults.presentation.items.samples.SearchResultsContainerViewFactory;
import com.expedia.flights.searchresults.presentation.items.samples.SortFilterContainerViewFactory;
import com.expedia.flights.searchresults.presentation.items.samples.SortFilterViewFactory;
import com.expedia.flights.searchresults.utils.FlightsSearchResultsComponentRegistryProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchResultsComponentRegistryProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/flights/searchresults/utils/FlightsSearchResultsComponentRegistryProvider;", "", "<init>", "()V", "factory", "Lcom/expedia/flights/searchresults/utils/ComposableItemViewRegistry;", "getFactory$search_results_release", "()Lcom/expedia/flights/searchresults/utils/ComposableItemViewRegistry;", "factory$delegate", "Lkotlin/Lazy;", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsSearchResultsComponentRegistryProvider {

    @NotNull
    public static final FlightsSearchResultsComponentRegistryProvider INSTANCE = new FlightsSearchResultsComponentRegistryProvider();

    /* renamed from: factory$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy factory = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: p73.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FlightsSearchResultsComponentRegistryProvider.factory_delegate$lambda$1();
        }
    });
    public static final int $stable = 8;

    private FlightsSearchResultsComponentRegistryProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComposableItemViewRegistry factory_delegate$lambda$1() {
        ComposableItemViewRegistry composableItemViewRegistry = new ComposableItemViewRegistry();
        composableItemViewRegistry.register(FlightSearchComponentIdentifier.FLEX_GRID_SECTION, new FlexGridContainerViewFactory());
        composableItemViewRegistry.register(FlightSearchComponentIdentifier.FLEX_GRID, new FlexGridViewFactory());
        composableItemViewRegistry.register(FlightSearchComponentIdentifier.RESULT_CONTAINER, new SearchResultsContainerViewFactory());
        composableItemViewRegistry.register(FlightSearchComponentIdentifier.SORT_FILTER, new SortFilterViewFactory());
        composableItemViewRegistry.register(FlightSearchComponentIdentifier.ONE_KEY_BANNER, new OneKeyBannerViewFactory());
        composableItemViewRegistry.register(FlightSearchComponentIdentifier.PRICE_INSIGHTS, new PriceInsightsViewFactory());
        composableItemViewRegistry.register(FlightSearchComponentIdentifier.CUSTOMER_NOTIFICATION, new CustomerNotificationViewFactory());
        composableItemViewRegistry.register(FlightSearchComponentIdentifier.SORT_FILTER_SECTION, new SortFilterContainerViewFactory());
        return composableItemViewRegistry;
    }

    @NotNull
    public final ComposableItemViewRegistry getFactory$search_results_release() {
        return (ComposableItemViewRegistry) factory.getValue();
    }
}
