package com.expedia.bookings.itin.common.pricing.rewards.activity;

import com.expedia.bookings.itin.common.TripProductItemViewModel;
import com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceViewModel;
import com.expedia.bookings.itin.common.pricing.AbstractItinPricingRewardsActivityViewModel;
import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleDescriptionViewModel;
import com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel;
import com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoWidgetViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidgetViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidgetViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.totalPrice.FlightItinPricingRewardsTotalPriceWidgetViewModel;
import com.expedia.bookings.itin.scopes.TripDetailsScope;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightItinPricingRewardsActivityViewModelImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BW\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/pricing/rewards/activity/FlightItinPricingRewardsActivityViewModelImpl;", "Lcom/expedia/bookings/itin/common/pricing/rewards/activity/FlightItinPricingRewardsActivityViewModel;", "Lcom/expedia/bookings/itin/common/pricing/AbstractItinPricingRewardsActivityViewModel;", "flightPricingScope", "Lcom/expedia/bookings/itin/scopes/TripDetailsScope;", "flightItinPriceSummaryWidgetViewModel", "Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidgetViewModel;", "viewReceiptViewModel", "Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptViewModel;", "subtotalWidgetViewModel", "Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidgetViewModel;", "totalPriceWidgetViewModel", "Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidgetViewModel;", "additionalInfoWidgetViewModel", "Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoWidgetViewModel;", "pricingBundleDescriptionViewModel", "Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;", "flightItinPricingRewardsToolbarViewModel", "Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "itinActiveInsuranceViewModel", "Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceViewModel;", "<init>", "(Lcom/expedia/bookings/itin/scopes/TripDetailsScope;Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidgetViewModel;Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptViewModel;Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidgetViewModel;Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidgetViewModel;Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoWidgetViewModel;Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceViewModel;)V", "getFlightItinPriceSummaryWidgetViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidgetViewModel;", "getViewReceiptViewModel", "()Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptViewModel;", "getSubtotalWidgetViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidgetViewModel;", "getTotalPriceWidgetViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidgetViewModel;", "getAdditionalInfoWidgetViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoWidgetViewModel;", "getPricingBundleDescriptionViewModel", "()Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;", "getItinActiveInsuranceViewModel", "()Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceViewModel;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightItinPricingRewardsActivityViewModelImpl extends AbstractItinPricingRewardsActivityViewModel implements FlightItinPricingRewardsActivityViewModel {
    public static final int $stable = 0;

    @NotNull
    private final ItinPricingRewardsAdditionalInfoWidgetViewModel additionalInfoWidgetViewModel;

    @NotNull
    private final FlightItinPriceSummaryWidgetViewModel flightItinPriceSummaryWidgetViewModel;

    @NotNull
    private final ItinActiveInsuranceViewModel itinActiveInsuranceViewModel;

    @NotNull
    private final ItinPricingBundleDescriptionViewModel pricingBundleDescriptionViewModel;

    @NotNull
    private final ItinPricingRewardsSubtotalWidgetViewModel subtotalWidgetViewModel;

    @NotNull
    private final FlightItinPricingRewardsTotalPriceWidgetViewModel totalPriceWidgetViewModel;

    @NotNull
    private final ItinViewReceiptViewModel viewReceiptViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightItinPricingRewardsActivityViewModelImpl(@NotNull TripDetailsScope flightPricingScope, @NotNull FlightItinPriceSummaryWidgetViewModel flightItinPriceSummaryWidgetViewModel, @NotNull ItinViewReceiptViewModel viewReceiptViewModel, @NotNull ItinPricingRewardsSubtotalWidgetViewModel subtotalWidgetViewModel, @NotNull FlightItinPricingRewardsTotalPriceWidgetViewModel totalPriceWidgetViewModel, @NotNull ItinPricingRewardsAdditionalInfoWidgetViewModel additionalInfoWidgetViewModel, @NotNull ItinPricingBundleDescriptionViewModel pricingBundleDescriptionViewModel, @NotNull ItinToolbarViewModel flightItinPricingRewardsToolbarViewModel, @NotNull ItinActiveInsuranceViewModel itinActiveInsuranceViewModel) {
        super(flightPricingScope);
        Intrinsics.checkNotNullParameter(flightPricingScope, "flightPricingScope");
        Intrinsics.checkNotNullParameter(flightItinPriceSummaryWidgetViewModel, "flightItinPriceSummaryWidgetViewModel");
        Intrinsics.checkNotNullParameter(viewReceiptViewModel, "viewReceiptViewModel");
        Intrinsics.checkNotNullParameter(subtotalWidgetViewModel, "subtotalWidgetViewModel");
        Intrinsics.checkNotNullParameter(totalPriceWidgetViewModel, "totalPriceWidgetViewModel");
        Intrinsics.checkNotNullParameter(additionalInfoWidgetViewModel, "additionalInfoWidgetViewModel");
        Intrinsics.checkNotNullParameter(pricingBundleDescriptionViewModel, "pricingBundleDescriptionViewModel");
        Intrinsics.checkNotNullParameter(flightItinPricingRewardsToolbarViewModel, "flightItinPricingRewardsToolbarViewModel");
        Intrinsics.checkNotNullParameter(itinActiveInsuranceViewModel, "itinActiveInsuranceViewModel");
        this.flightItinPriceSummaryWidgetViewModel = flightItinPriceSummaryWidgetViewModel;
        this.viewReceiptViewModel = viewReceiptViewModel;
        this.subtotalWidgetViewModel = subtotalWidgetViewModel;
        this.totalPriceWidgetViewModel = totalPriceWidgetViewModel;
        this.additionalInfoWidgetViewModel = additionalInfoWidgetViewModel;
        this.pricingBundleDescriptionViewModel = pricingBundleDescriptionViewModel;
        this.itinActiveInsuranceViewModel = itinActiveInsuranceViewModel;
        setToolbarViewModel(flightItinPricingRewardsToolbarViewModel);
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivityViewModel
    @NotNull
    public ItinPricingRewardsAdditionalInfoWidgetViewModel getAdditionalInfoWidgetViewModel() {
        return this.additionalInfoWidgetViewModel;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivityViewModel
    @NotNull
    public FlightItinPriceSummaryWidgetViewModel getFlightItinPriceSummaryWidgetViewModel() {
        return this.flightItinPriceSummaryWidgetViewModel;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivityViewModel
    @NotNull
    public ItinActiveInsuranceViewModel getItinActiveInsuranceViewModel() {
        return this.itinActiveInsuranceViewModel;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivityViewModel
    public /* bridge */ /* synthetic */ TripProductItemViewModel getPastWidgetViewModel() {
        return getPastWidgetViewModel();
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivityViewModel
    @NotNull
    public ItinPricingBundleDescriptionViewModel getPricingBundleDescriptionViewModel() {
        return this.pricingBundleDescriptionViewModel;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivityViewModel
    @NotNull
    public ItinPricingRewardsSubtotalWidgetViewModel getSubtotalWidgetViewModel() {
        return this.subtotalWidgetViewModel;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivityViewModel
    @NotNull
    public FlightItinPricingRewardsTotalPriceWidgetViewModel getTotalPriceWidgetViewModel() {
        return this.totalPriceWidgetViewModel;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivityViewModel
    @NotNull
    public ItinViewReceiptViewModel getViewReceiptViewModel() {
        return this.viewReceiptViewModel;
    }
}
