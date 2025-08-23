package com.expedia.bookings.itin.car.pricingRewards;

import com.expedia.bookings.itin.common.TripProductItemViewModel;
import com.expedia.bookings.itin.common.cancelledmessage.CancelledMessageWidgetViewModel;
import com.expedia.bookings.itin.common.pricing.AbstractItinPricingRewardsActivityViewModel;
import com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel;
import com.expedia.bookings.itin.scopes.TripDetailsScope;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarItinPricingRewardsActivityViewModelImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingRewardsActivityViewModelImpl;", "Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingRewardsActivityViewModel;", "Lcom/expedia/bookings/itin/common/pricing/AbstractItinPricingRewardsActivityViewModel;", "carPricingScope", "Lcom/expedia/bookings/itin/scopes/TripDetailsScope;", "carItinPriceSummaryWidgetViewModel", "Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryViewModel;", "carItinPricingRewardsToolbarViewModel", "Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "carItinCancelledMessageWidgetViewModel", "Lcom/expedia/bookings/itin/common/cancelledmessage/CancelledMessageWidgetViewModel;", "<init>", "(Lcom/expedia/bookings/itin/scopes/TripDetailsScope;Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryViewModel;Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;Lcom/expedia/bookings/itin/common/cancelledmessage/CancelledMessageWidgetViewModel;)V", "getCarItinPriceSummaryWidgetViewModel", "()Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryViewModel;", "getCarItinCancelledMessageWidgetViewModel", "()Lcom/expedia/bookings/itin/common/cancelledmessage/CancelledMessageWidgetViewModel;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarItinPricingRewardsActivityViewModelImpl extends AbstractItinPricingRewardsActivityViewModel implements CarItinPricingRewardsActivityViewModel {
    public static final int $stable = 0;

    @NotNull
    private final CancelledMessageWidgetViewModel carItinCancelledMessageWidgetViewModel;

    @NotNull
    private final CarItinPricingSummaryViewModel carItinPriceSummaryWidgetViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarItinPricingRewardsActivityViewModelImpl(@NotNull TripDetailsScope carPricingScope, @NotNull CarItinPricingSummaryViewModel carItinPriceSummaryWidgetViewModel, @NotNull ItinToolbarViewModel carItinPricingRewardsToolbarViewModel, @NotNull CancelledMessageWidgetViewModel carItinCancelledMessageWidgetViewModel) {
        super(carPricingScope);
        Intrinsics.checkNotNullParameter(carPricingScope, "carPricingScope");
        Intrinsics.checkNotNullParameter(carItinPriceSummaryWidgetViewModel, "carItinPriceSummaryWidgetViewModel");
        Intrinsics.checkNotNullParameter(carItinPricingRewardsToolbarViewModel, "carItinPricingRewardsToolbarViewModel");
        Intrinsics.checkNotNullParameter(carItinCancelledMessageWidgetViewModel, "carItinCancelledMessageWidgetViewModel");
        this.carItinPriceSummaryWidgetViewModel = carItinPriceSummaryWidgetViewModel;
        this.carItinCancelledMessageWidgetViewModel = carItinCancelledMessageWidgetViewModel;
        setToolbarViewModel(carItinPricingRewardsToolbarViewModel);
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingRewardsActivityViewModel
    @NotNull
    public CancelledMessageWidgetViewModel getCarItinCancelledMessageWidgetViewModel() {
        return this.carItinCancelledMessageWidgetViewModel;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingRewardsActivityViewModel
    @NotNull
    public CarItinPricingSummaryViewModel getCarItinPriceSummaryWidgetViewModel() {
        return this.carItinPriceSummaryWidgetViewModel;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingRewardsActivityViewModel
    public /* bridge */ /* synthetic */ TripProductItemViewModel getPastWidgetViewModel() {
        return getPastWidgetViewModel();
    }
}
