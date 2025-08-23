package com.expedia.bookings.itin.common.pricing.rewards.activity;

import com.expedia.bookings.itin.common.TripProductItemViewModel;
import com.expedia.bookings.itin.common.cancelledmessage.CancelledMessageWidgetViewModel;
import com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceViewModel;
import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleDescriptionViewModel;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel;
import com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel;
import com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoWidgetViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidgetViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidgetViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.totalPrice.FlightItinPricingRewardsTotalPriceWidgetViewModel;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: FlightItinPricingRewardsActivityViewModel.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/pricing/rewards/activity/FlightItinPricingRewardsActivityViewModel;", "", "Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "getToolbarViewModel", "()Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "toolbarViewModel", "Lcom/expedia/bookings/itin/common/cancelledmessage/CancelledMessageWidgetViewModel;", "getCancelledMessageWidgetViewModel", "()Lcom/expedia/bookings/itin/common/cancelledmessage/CancelledMessageWidgetViewModel;", "cancelledMessageWidgetViewModel", "Lcom/expedia/bookings/itin/common/TripProductItemViewModel;", "getPastWidgetViewModel", "()Lcom/expedia/bookings/itin/common/TripProductItemViewModel;", "pastWidgetViewModel", "Lvt3/b;", "", "getFinishActivitySubject", "()Lvt3/b;", "finishActivitySubject", "Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidgetViewModel;", "getFlightItinPriceSummaryWidgetViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidgetViewModel;", "flightItinPriceSummaryWidgetViewModel", "Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptViewModel;", "getViewReceiptViewModel", "()Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptViewModel;", "viewReceiptViewModel", "Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidgetViewModel;", "getSubtotalWidgetViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidgetViewModel;", "subtotalWidgetViewModel", "Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsViewModel;", "getRewardsViewModel", "()Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsViewModel;", "rewardsViewModel", "Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidgetViewModel;", "getTotalPriceWidgetViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidgetViewModel;", "totalPriceWidgetViewModel", "Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoWidgetViewModel;", "getAdditionalInfoWidgetViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoWidgetViewModel;", "additionalInfoWidgetViewModel", "Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;", "getPricingBundleDescriptionViewModel", "()Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;", "pricingBundleDescriptionViewModel", "Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceViewModel;", "getItinActiveInsuranceViewModel", "()Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceViewModel;", "itinActiveInsuranceViewModel", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface FlightItinPricingRewardsActivityViewModel {
    @NotNull
    ItinPricingRewardsAdditionalInfoWidgetViewModel getAdditionalInfoWidgetViewModel();

    @NotNull
    CancelledMessageWidgetViewModel getCancelledMessageWidgetViewModel();

    @NotNull
    C78332b<Unit> getFinishActivitySubject();

    @NotNull
    FlightItinPriceSummaryWidgetViewModel getFlightItinPriceSummaryWidgetViewModel();

    @NotNull
    ItinActiveInsuranceViewModel getItinActiveInsuranceViewModel();

    @NotNull
    TripProductItemViewModel getPastWidgetViewModel();

    @NotNull
    ItinPricingBundleDescriptionViewModel getPricingBundleDescriptionViewModel();

    @NotNull
    ItinPricingRewardsViewModel getRewardsViewModel();

    @NotNull
    ItinPricingRewardsSubtotalWidgetViewModel getSubtotalWidgetViewModel();

    @NotNull
    ItinToolbarViewModel getToolbarViewModel();

    @NotNull
    FlightItinPricingRewardsTotalPriceWidgetViewModel getTotalPriceWidgetViewModel();

    @NotNull
    ItinViewReceiptViewModel getViewReceiptViewModel();
}
