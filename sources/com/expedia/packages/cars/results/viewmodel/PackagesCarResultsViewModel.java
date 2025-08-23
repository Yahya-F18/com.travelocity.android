package com.expedia.packages.cars.results.viewmodel;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.cars.search.CarSearchResultsEffect;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.sortAndFilter.CarsSortAndFilterSharedUIViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p401l7.C43175l0;
import p579rl.CarsSearchResultsQuery;

/* compiled from: PackagesCarResultsViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00050\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/packages/cars/results/viewmodel/PackagesCarResultsViewModel;", "", "Lcom/expedia/cars/sortAndFilter/CarsSortAndFilterSharedUIViewModel;", "getCarSortAndFilterVM", "()Lcom/expedia/cars/sortAndFilter/CarsSortAndFilterSharedUIViewModel;", "", "setLoadingScreenTracker", "()V", "Law3/s0;", "Lcom/expedia/packages/cars/results/viewmodel/PackageCarSearchResultViewState;", "getViewState", "()Law3/s0;", "viewState", "Law3/i;", "Ll7/l0;", "Lrl/g$j;", "getSearchResults", "()Law3/i;", "searchResults", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "getAction", "()Lkotlin/jvm/functions/Function1;", "action", "Lcom/expedia/cars/search/CarSearchResultsEffect;", "getEffect", "effect", "", "getShouldShowAppShellMotion", "()Z", "shouldShowAppShellMotion", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesCarResultsViewModel {
    @NotNull
    Function1<CarSearchResultsEvent, Unit> getAction();

    @NotNull
    CarsSortAndFilterSharedUIViewModel getCarSortAndFilterVM();

    @NotNull
    InterfaceC5604i<CarSearchResultsEffect> getEffect();

    @NotNull
    InterfaceC5604i<C43175l0<CarsSearchResultsQuery.CarSearchListing>> getSearchResults();

    boolean getShouldShowAppShellMotion();

    @NotNull
    InterfaceC5625s0<PackageCarSearchResultViewState> getViewState();

    void setLoadingScreenTracker();
}
