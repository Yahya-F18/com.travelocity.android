package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryRewardsView;
import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView;
import com.expedia.bookings.itin.common.ItinToolbar;
import com.expedia.bookings.itin.common.cancelledmessage.CancelledMessageWidget;
import com.expedia.bookings.widget.ScrollView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class CarItinPricingRewardBinding implements InterfaceC29070a {

    @NonNull
    public final ScrollView carItinPricingScrollView;

    @NonNull
    public final CarItinPricingSummaryRewardsView carItinPricingSummaryRewardsView;

    @NonNull
    public final CarItinPricingSummaryView carItinPricingSummaryView;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final CancelledMessageWidget tripFolderCancelledReservationMessage;

    @NonNull
    public final TripProductListItemBinding tripFolderPastProductWidget;

    @NonNull
    public final ItinToolbar widgetItinToolbar;

    private CarItinPricingRewardBinding(@NonNull LinearLayout linearLayout, @NonNull ScrollView scrollView, @NonNull CarItinPricingSummaryRewardsView carItinPricingSummaryRewardsView, @NonNull CarItinPricingSummaryView carItinPricingSummaryView, @NonNull CancelledMessageWidget cancelledMessageWidget, @NonNull TripProductListItemBinding tripProductListItemBinding, @NonNull ItinToolbar itinToolbar) {
        this.rootView = linearLayout;
        this.carItinPricingScrollView = scrollView;
        this.carItinPricingSummaryRewardsView = carItinPricingSummaryRewardsView;
        this.carItinPricingSummaryView = carItinPricingSummaryView;
        this.tripFolderCancelledReservationMessage = cancelledMessageWidget;
        this.tripFolderPastProductWidget = tripProductListItemBinding;
        this.widgetItinToolbar = itinToolbar;
    }

    @NonNull
    public static CarItinPricingRewardBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C9867R.id.car_itin_pricing_scroll_view;
        ScrollView scrollView = (ScrollView) C29071b.m86554a(view, i14);
        if (scrollView != null) {
            i14 = C9867R.id.car_itin_pricing_summary_rewards_view;
            CarItinPricingSummaryRewardsView carItinPricingSummaryRewardsView = (CarItinPricingSummaryRewardsView) C29071b.m86554a(view, i14);
            if (carItinPricingSummaryRewardsView != null) {
                i14 = C9867R.id.car_itin_pricing_summary_view;
                CarItinPricingSummaryView carItinPricingSummaryView = (CarItinPricingSummaryView) C29071b.m86554a(view, i14);
                if (carItinPricingSummaryView != null) {
                    i14 = C9867R.id.trip_folder_cancelled_reservation_message;
                    CancelledMessageWidget cancelledMessageWidget = (CancelledMessageWidget) C29071b.m86554a(view, i14);
                    if (cancelledMessageWidget != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9867R.id.trip_folder_past_product_widget))) != null) {
                        TripProductListItemBinding tripProductListItemBindingBind = TripProductListItemBinding.bind(viewM86554a);
                        i14 = C9867R.id.widget_itin_toolbar;
                        ItinToolbar itinToolbar = (ItinToolbar) C29071b.m86554a(view, i14);
                        if (itinToolbar != null) {
                            return new CarItinPricingRewardBinding((LinearLayout) view, scrollView, carItinPricingSummaryRewardsView, carItinPricingSummaryView, cancelledMessageWidget, tripProductListItemBindingBind, itinToolbar);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static CarItinPricingRewardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CarItinPricingRewardBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.car_itin_pricing_reward, viewGroup, false);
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
