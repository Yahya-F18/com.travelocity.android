package com.expedia.cars.sortAndFilter;

import androidx.view.AbstractC4086d1;
import br2.InterfaceC6925j;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.navigation.NavigationSource;
import com.expedia.cars.shared.CarSearchResultsSharedViewModel;
import com.expedia.cars.sortAndFilter.tracking.CarsSortAndFilterTracking;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;
import vt3.C78332b;

/* compiled from: CarsSortAndFilterSharedUIViewModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010!¨\u0006$"}, m122960d2 = {"Lcom/expedia/cars/sortAndFilter/CarsSortAndFilterSharedUIViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTracking;", "trackingProvider", "Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;", "sharedViewModel", "<init>", "(Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTracking;Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;)V", "Lmd0/ge3;", "newSearchCriteria", "", "filtersApplied", "(Lmd0/ge3;)V", "Lzj/cb;", "getSortAndFilters", "()Lzj/cb;", "getSearchCriteria", "()Lmd0/ge3;", "trackFilterPageLoad", "()V", "", "isSortAndFilterSharedUIEnabled", "()Z", "navigateBack", "Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTracking;", "getTrackingProvider", "()Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTracking;", "Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;", "Lvt3/b;", "doneClicked", "Lvt3/b;", "getDoneClicked", "()Lvt3/b;", "getNavigationBackPressed", "navigationBackPressed", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public class CarsSortAndFilterSharedUIViewModel extends AbstractC4086d1 implements SortAndFilterSharedUIViewModel {
    public static final int $stable = 8;
    private final C78332b<Unit> doneClicked;

    @NotNull
    private final CarSearchResultsSharedViewModel sharedViewModel;

    @NotNull
    private final CarsSortAndFilterTracking trackingProvider;

    public CarsSortAndFilterSharedUIViewModel(@NotNull CarsSortAndFilterTracking trackingProvider, @NotNull CarSearchResultsSharedViewModel sharedViewModel) {
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        this.trackingProvider = trackingProvider;
        this.sharedViewModel = sharedViewModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0232  */
    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void filtersApplied(md0.ShoppingSearchCriteriaInput r27) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.sortAndFilter.CarsSortAndFilterSharedUIViewModel.filtersApplied(md0.ge3):void");
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public C78332b<Unit> getDoneClicked() {
        return this.doneClicked;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public InterfaceC6925j getDynamicFooterProvider() {
        return SortAndFilterSharedUIViewModel.DefaultImpls.getDynamicFooterProvider(this);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public C78332b<Unit> getNavigationBackPressed() {
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public ProductShoppingCriteriaInput getProductShoppingSearchCriteriaInput() {
        return SortAndFilterSharedUIViewModel.DefaultImpls.getProductShoppingSearchCriteriaInput(this);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        return SortAndFilterSharedUIViewModel.DefaultImpls.getPropertySearchCriteriaInput(this);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public ShoppingSearchCriteriaInput getSearchCriteria() {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.sharedViewModel.getViewState().getValue().getShoppingSearchCriteriaInput();
        if (shoppingSearchCriteriaInput != null) {
            return shoppingSearchCriteriaInput;
        }
        return new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public ShoppingSortAndFilters getSortAndFilters() {
        return this.sharedViewModel.getViewState().getValue().getSortAndFilters();
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public boolean isSortAndFilterSharedUIEnabled() {
        return true;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void setNavigationSource(@NotNull NavigationSource navigationSource) {
        SortAndFilterSharedUIViewModel.DefaultImpls.setNavigationSource(this, navigationSource);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void trackFilterPageLoad() {
        getTrackingProvider().trackSortAndFilterPageLoad(getSortAndFilters());
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public CarsSortAndFilterTracking getTrackingProvider() {
        return this.trackingProvider;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void navigateBack() {
    }
}
