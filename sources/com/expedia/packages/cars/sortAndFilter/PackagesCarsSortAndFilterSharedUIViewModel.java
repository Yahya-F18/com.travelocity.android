package com.expedia.packages.cars.sortAndFilter;

import com.expedia.cars.shared.CarSearchResultsSharedViewModel;
import com.expedia.cars.sortAndFilter.CarsSortAndFilterSharedUIViewModel;
import com.expedia.cars.sortAndFilter.tracking.CarsSortAndFilterTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesCarsSortAndFilterSharedUIViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/packages/cars/sortAndFilter/PackagesCarsSortAndFilterSharedUIViewModel;", "Lcom/expedia/cars/sortAndFilter/CarsSortAndFilterSharedUIViewModel;", "trackingProvider", "Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTracking;", "sharedViewModel", "Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;", "<init>", "(Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTracking;Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;)V", "getTrackingProvider", "()Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTracking;", "getSharedViewModel", "()Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;", "isSortAndFilterSharedUIEnabled", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesCarsSortAndFilterSharedUIViewModel extends CarsSortAndFilterSharedUIViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CarSearchResultsSharedViewModel sharedViewModel;

    @NotNull
    private final CarsSortAndFilterTracking trackingProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesCarsSortAndFilterSharedUIViewModel(@NotNull CarsSortAndFilterTracking trackingProvider, @NotNull CarSearchResultsSharedViewModel sharedViewModel) {
        super(trackingProvider, sharedViewModel);
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        this.trackingProvider = trackingProvider;
        this.sharedViewModel = sharedViewModel;
    }

    @NotNull
    public final CarSearchResultsSharedViewModel getSharedViewModel() {
        return this.sharedViewModel;
    }

    @Override // com.expedia.cars.sortAndFilter.CarsSortAndFilterSharedUIViewModel, com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public boolean isSortAndFilterSharedUIEnabled() {
        return true;
    }

    @Override // com.expedia.cars.sortAndFilter.CarsSortAndFilterSharedUIViewModel, com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public CarsSortAndFilterTracking getTrackingProvider() {
        return this.trackingProvider;
    }
}
