package com.expedia.bookings.itin.car.pricingRewards;

import com.expedia.bookings.itin.common.TripProductItemViewModel;
import com.expedia.bookings.itin.common.cancelledmessage.CancelledMessageWidgetViewModel;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel;
import com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: CarItinPricingRewardsActivityViewModel.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingRewardsActivityViewModel;", "", "Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "getToolbarViewModel", "()Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "toolbarViewModel", "Lvt3/b;", "", "getFinishActivitySubject", "()Lvt3/b;", "finishActivitySubject", "Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryViewModel;", "getCarItinPriceSummaryWidgetViewModel", "()Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryViewModel;", "carItinPriceSummaryWidgetViewModel", "Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsViewModel;", "getRewardsViewModel", "()Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsViewModel;", "rewardsViewModel", "Lcom/expedia/bookings/itin/common/cancelledmessage/CancelledMessageWidgetViewModel;", "getCarItinCancelledMessageWidgetViewModel", "()Lcom/expedia/bookings/itin/common/cancelledmessage/CancelledMessageWidgetViewModel;", "carItinCancelledMessageWidgetViewModel", "Lcom/expedia/bookings/itin/common/TripProductItemViewModel;", "getPastWidgetViewModel", "()Lcom/expedia/bookings/itin/common/TripProductItemViewModel;", "pastWidgetViewModel", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CarItinPricingRewardsActivityViewModel {
    @NotNull
    CancelledMessageWidgetViewModel getCarItinCancelledMessageWidgetViewModel();

    @NotNull
    CarItinPricingSummaryViewModel getCarItinPriceSummaryWidgetViewModel();

    @NotNull
    C78332b<Unit> getFinishActivitySubject();

    @NotNull
    TripProductItemViewModel getPastWidgetViewModel();

    @NotNull
    ItinPricingRewardsViewModel getRewardsViewModel();

    @NotNull
    ItinToolbarViewModel getToolbarViewModel();
}
