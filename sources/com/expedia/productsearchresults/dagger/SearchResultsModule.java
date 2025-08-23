package com.expedia.productsearchresults.dagger;

import com.expedia.productsearchresults.presentation.components.QuickFiltersBar;
import com.expedia.productsearchresults.presentation.components.SearchResultsFloatingPill;
import com.expedia.productsearchresults.presentation.components.car.CarsListSearchResults;
import com.expedia.productsearchresults.presentation.components.car.CarsMapSearchResults;
import com.expedia.productsearchresults.presentation.components.car.CarsSearchFormPlayback;
import com.expedia.productsearchresults.presentation.components.lodging.LodgingListSearchResults;
import com.expedia.productsearchresults.presentation.components.lodging.LodgingMapSearchResults;
import com.expedia.productsearchresults.presentation.components.lodging.LodgingSearchFormPlayback;
import com.expedia.productsearchresults.presentation.layoutSection.BoxOverlayLayoutSection;
import com.expedia.productsearchresults.presentation.layoutSection.ColumnLayoutSection;
import com.expedia.productsearchresults.presentation.layoutSection.RowLayoutSection;
import com.expedia.productsearchresults.template.SearchResultsComponent;
import com.expedia.productsearchresults.template.SearchResultsComponentManager;
import com.expedia.productsearchresults.template.SearchResultsTemplateProvider;
import com.expedia.template.ShoppingComponentManager;
import com.expedia.template.ShoppingScreenTemplateState;
import com.expedia.template.ShoppingTemplateProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchResultsModule.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\nH'J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\fH'J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000eH'J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0010H'J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0012H'J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0014H'J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0016H'J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0018H'J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001aH'J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001cH'J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001eH'J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020 H'¨\u0006!"}, m122960d2 = {"Lcom/expedia/productsearchresults/dagger/SearchResultsModule;", "", "provideSearchResultsComponentManager", "Lcom/expedia/template/ShoppingComponentManager;", "Lcom/expedia/productsearchresults/template/SearchResultsComponent;", "impl", "Lcom/expedia/productsearchresults/template/SearchResultsComponentManager;", "provideShoppingTemplateComponentProvider", "Lcom/expedia/template/ShoppingTemplateProvider;", "Lcom/expedia/template/ShoppingScreenTemplateState$SearchResultsTemplateState;", "Lcom/expedia/productsearchresults/template/SearchResultsTemplateProvider;", "providesCarsMapSearchResultsComponent", "Lcom/expedia/productsearchresults/presentation/components/car/CarsMapSearchResults;", "providesCarsListSearchResults", "Lcom/expedia/productsearchresults/presentation/components/car/CarsListSearchResults;", "providesCarsSearchFormPlayback", "Lcom/expedia/productsearchresults/presentation/components/car/CarsSearchFormPlayback;", "providesSearchResultsFloatingPill", "Lcom/expedia/productsearchresults/presentation/components/SearchResultsFloatingPill;", "providesQuickFiltersBar", "Lcom/expedia/productsearchresults/presentation/components/QuickFiltersBar;", "providesColumnLayoutSection", "Lcom/expedia/productsearchresults/presentation/layoutSection/ColumnLayoutSection;", "providesBoxOverlayLayoutSection", "Lcom/expedia/productsearchresults/presentation/layoutSection/BoxOverlayLayoutSection;", "providesRowLayoutSection", "Lcom/expedia/productsearchresults/presentation/layoutSection/RowLayoutSection;", "providesLodgingSearchFormPlayback", "Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingSearchFormPlayback;", "providesLodgingListSearchResults", "Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingListSearchResults;", "providesLodgingMapSearchResults", "Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingMapSearchResults;", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface SearchResultsModule {
    @NotNull
    ShoppingComponentManager<SearchResultsComponent> provideSearchResultsComponentManager(@NotNull SearchResultsComponentManager impl);

    @NotNull
    ShoppingTemplateProvider<ShoppingScreenTemplateState.SearchResultsTemplateState> provideShoppingTemplateComponentProvider(@NotNull SearchResultsTemplateProvider impl);

    @NotNull
    SearchResultsComponent providesBoxOverlayLayoutSection(@NotNull BoxOverlayLayoutSection impl);

    @NotNull
    SearchResultsComponent providesCarsListSearchResults(@NotNull CarsListSearchResults impl);

    @NotNull
    SearchResultsComponent providesCarsMapSearchResultsComponent(@NotNull CarsMapSearchResults impl);

    @NotNull
    SearchResultsComponent providesCarsSearchFormPlayback(@NotNull CarsSearchFormPlayback impl);

    @NotNull
    SearchResultsComponent providesColumnLayoutSection(@NotNull ColumnLayoutSection impl);

    @NotNull
    SearchResultsComponent providesLodgingListSearchResults(@NotNull LodgingListSearchResults impl);

    @NotNull
    SearchResultsComponent providesLodgingMapSearchResults(@NotNull LodgingMapSearchResults impl);

    @NotNull
    SearchResultsComponent providesLodgingSearchFormPlayback(@NotNull LodgingSearchFormPlayback impl);

    @NotNull
    SearchResultsComponent providesQuickFiltersBar(@NotNull QuickFiltersBar impl);

    @NotNull
    SearchResultsComponent providesRowLayoutSection(@NotNull RowLayoutSection impl);

    @NotNull
    SearchResultsComponent providesSearchResultsFloatingPill(@NotNull SearchResultsFloatingPill impl);
}
