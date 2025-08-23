package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.common.ItinToolbar;
import com.expedia.bookings.itin.common.cancelledmessage.CancelledMessageWidget;
import com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceView;
import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleView;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingSummaryRewardsView;
import com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptWidget;
import com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoWidget;
import com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidget;
import com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidget;
import com.expedia.bookings.itin.flight.pricingRewards.totalPrice.FlightItinPricingRewardsTotalPriceWidget;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class FlightItinPricingRewardBinding implements InterfaceC29070a {

    @NonNull
    public final ItinPricingRewardsAdditionalInfoWidget additionalInfoButton;

    @NonNull
    public final ItinActiveInsuranceView flightItinActiveInsuranceWidget;

    @NonNull
    public final FlightItinPriceSummaryWidget flightItinPriceSummaryWidget;

    @NonNull
    public final ItinPricingSummaryRewardsView flightItinPricingSummaryRewardsView;

    @NonNull
    public final ItinPricingBundleView itinPricingBundleDescriptionView;

    @NonNull
    public final ItinPricingRewardsSubtotalWidget pricingRewardsPayWithPointsWidget;

    @NonNull
    public final FlightItinPricingRewardsTotalPriceWidget pricingRewardsTotalWidget;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final CancelledMessageWidget tripFolderCancelledReservationMessage;

    @NonNull
    public final TripProductListItemBinding tripFolderPastProductWidget;

    @NonNull
    public final ItinToolbar widgetItinToolbar;

    @NonNull
    public final ItinViewReceiptWidget widgetItinViewReceipt;

    private FlightItinPricingRewardBinding(@NonNull LinearLayout linearLayout, @NonNull ItinPricingRewardsAdditionalInfoWidget itinPricingRewardsAdditionalInfoWidget, @NonNull ItinActiveInsuranceView itinActiveInsuranceView, @NonNull FlightItinPriceSummaryWidget flightItinPriceSummaryWidget, @NonNull ItinPricingSummaryRewardsView itinPricingSummaryRewardsView, @NonNull ItinPricingBundleView itinPricingBundleView, @NonNull ItinPricingRewardsSubtotalWidget itinPricingRewardsSubtotalWidget, @NonNull FlightItinPricingRewardsTotalPriceWidget flightItinPricingRewardsTotalPriceWidget, @NonNull CancelledMessageWidget cancelledMessageWidget, @NonNull TripProductListItemBinding tripProductListItemBinding, @NonNull ItinToolbar itinToolbar, @NonNull ItinViewReceiptWidget itinViewReceiptWidget) {
        this.rootView = linearLayout;
        this.additionalInfoButton = itinPricingRewardsAdditionalInfoWidget;
        this.flightItinActiveInsuranceWidget = itinActiveInsuranceView;
        this.flightItinPriceSummaryWidget = flightItinPriceSummaryWidget;
        this.flightItinPricingSummaryRewardsView = itinPricingSummaryRewardsView;
        this.itinPricingBundleDescriptionView = itinPricingBundleView;
        this.pricingRewardsPayWithPointsWidget = itinPricingRewardsSubtotalWidget;
        this.pricingRewardsTotalWidget = flightItinPricingRewardsTotalPriceWidget;
        this.tripFolderCancelledReservationMessage = cancelledMessageWidget;
        this.tripFolderPastProductWidget = tripProductListItemBinding;
        this.widgetItinToolbar = itinToolbar;
        this.widgetItinViewReceipt = itinViewReceiptWidget;
    }

    @NonNull
    public static FlightItinPricingRewardBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C9867R.id.additional_info_button;
        ItinPricingRewardsAdditionalInfoWidget itinPricingRewardsAdditionalInfoWidget = (ItinPricingRewardsAdditionalInfoWidget) C29071b.m86554a(view, i14);
        if (itinPricingRewardsAdditionalInfoWidget != null) {
            i14 = C9867R.id.flight_itin_active_insurance_widget;
            ItinActiveInsuranceView itinActiveInsuranceView = (ItinActiveInsuranceView) C29071b.m86554a(view, i14);
            if (itinActiveInsuranceView != null) {
                i14 = C9867R.id.flight_itin_price_summary_widget;
                FlightItinPriceSummaryWidget flightItinPriceSummaryWidget = (FlightItinPriceSummaryWidget) C29071b.m86554a(view, i14);
                if (flightItinPriceSummaryWidget != null) {
                    i14 = C9867R.id.flight_itin_pricing_summary_rewards_view;
                    ItinPricingSummaryRewardsView itinPricingSummaryRewardsView = (ItinPricingSummaryRewardsView) C29071b.m86554a(view, i14);
                    if (itinPricingSummaryRewardsView != null) {
                        i14 = C9867R.id.itin_pricing_bundle_description_view;
                        ItinPricingBundleView itinPricingBundleView = (ItinPricingBundleView) C29071b.m86554a(view, i14);
                        if (itinPricingBundleView != null) {
                            i14 = C9867R.id.pricing_rewards_pay_with_points_widget;
                            ItinPricingRewardsSubtotalWidget itinPricingRewardsSubtotalWidget = (ItinPricingRewardsSubtotalWidget) C29071b.m86554a(view, i14);
                            if (itinPricingRewardsSubtotalWidget != null) {
                                i14 = C9867R.id.pricing_rewards_total_widget;
                                FlightItinPricingRewardsTotalPriceWidget flightItinPricingRewardsTotalPriceWidget = (FlightItinPricingRewardsTotalPriceWidget) C29071b.m86554a(view, i14);
                                if (flightItinPricingRewardsTotalPriceWidget != null) {
                                    i14 = C9867R.id.trip_folder_cancelled_reservation_message;
                                    CancelledMessageWidget cancelledMessageWidget = (CancelledMessageWidget) C29071b.m86554a(view, i14);
                                    if (cancelledMessageWidget != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9867R.id.trip_folder_past_product_widget))) != null) {
                                        TripProductListItemBinding tripProductListItemBindingBind = TripProductListItemBinding.bind(viewM86554a);
                                        i14 = C9867R.id.widget_itin_toolbar;
                                        ItinToolbar itinToolbar = (ItinToolbar) C29071b.m86554a(view, i14);
                                        if (itinToolbar != null) {
                                            i14 = C9867R.id.widget_itin_view_receipt;
                                            ItinViewReceiptWidget itinViewReceiptWidget = (ItinViewReceiptWidget) C29071b.m86554a(view, i14);
                                            if (itinViewReceiptWidget != null) {
                                                return new FlightItinPricingRewardBinding((LinearLayout) view, itinPricingRewardsAdditionalInfoWidget, itinActiveInsuranceView, flightItinPriceSummaryWidget, itinPricingSummaryRewardsView, itinPricingBundleView, itinPricingRewardsSubtotalWidget, flightItinPricingRewardsTotalPriceWidget, cancelledMessageWidget, tripProductListItemBindingBind, itinToolbar, itinViewReceiptWidget);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static FlightItinPricingRewardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FlightItinPricingRewardBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.flight_itin_pricing_reward, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
