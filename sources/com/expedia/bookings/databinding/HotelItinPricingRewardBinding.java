package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.trips.databinding.ItinPriceSummaryItemViewBinding;
import com.expedia.android.trips.databinding.PricingRewardAdditionalInfoButtonBinding;
import com.expedia.android.trips.databinding.TripProductListItemBinding;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.itin.common.ItinToolbar;
import com.expedia.bookings.itin.common.cancelledmessage.CancelledMessageWidget;
import com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceView;
import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleView;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingSummaryRewardsView;
import com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptWidget;
import com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView;
import com.expedia.bookings.widget.ScrollView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class HotelItinPricingRewardBinding implements InterfaceC29070a {

    @NonNull
    public final TextView agencyDisclaimerText;

    @NonNull
    public final ItinActiveInsuranceView hotelItinActiveInsuranceWidget;

    @NonNull
    public final LinearLayout hotelItinFeesContainer;

    @NonNull
    public final ScrollView hotelItinPricingScrollView;

    @NonNull
    public final PricingRewardAdditionalInfoButtonBinding hotelItinPricingSummaryAdditionalPricingInfoButton;

    @NonNull
    public final ItinPriceSummaryItemViewBinding hotelItinPricingSummaryCouponsView;

    @NonNull
    public final TextView hotelItinPricingSummaryCurrencyDisclaimer;

    @NonNull
    public final View hotelItinPricingSummaryDivider;

    @NonNull
    public final ItinPriceSummaryItemViewBinding hotelItinPricingSummaryInsurancePayLaterView;

    @NonNull
    public final ItinPriceSummaryItemViewBinding hotelItinPricingSummaryInsuranceView;

    @NonNull
    public final ItinPriceSummaryItemViewBinding hotelItinPricingSummaryMultipleGuestView;

    @NonNull
    public final ItinPriceSummaryItemViewBinding hotelItinPricingSummaryPointsView;

    @NonNull
    public final LinearLayout hotelItinPricingSummaryPriceBreakdownContainer;

    @NonNull
    public final ItinPricingSummaryRewardsView hotelItinPricingSummaryRewardsView;

    @NonNull
    public final View hotelItinPricingSummarySubtotalWPointsDivider;

    @NonNull
    public final ItinPriceSummaryItemViewBinding hotelItinPricingSummarySubtotalWPointsView;

    @NonNull
    public final ItinPriceSummaryItemViewBinding hotelItinPricingSummaryTaxesFeesView;

    @NonNull
    public final ItinPriceSummaryItemViewBinding hotelItinPricingSummaryTotalPaidToBrand;

    @NonNull
    public final ItinPriceSummaryItemViewBinding hotelItinPricingSummaryTotalPaidToHotel;

    @NonNull
    public final ItinPriceSummaryItemViewBinding hotelItinPricingSummaryTotalPrice;

    @NonNull
    public final ItinPriceSummaryItemViewBinding hotelItinPricingSummaryTotalPricePosCurrency;

    @NonNull
    public final HotelItinPricingSummaryView hotelItinPricingSummaryView;

    @NonNull
    public final ItinPricingBundleView itinPricingBundleDescriptionView;

    @NonNull
    public final LinearLayout payNowFeeContainer;

    @NonNull
    public final LinearLayout payNowHotelItinFeesContainer;

    @NonNull
    public final ItinPriceSummaryItemViewBinding payNowHotelItinPricingSummarySubtotalWPointsView;

    @NonNull
    public final ItinPriceSummaryItemViewBinding payNowHotelItinPricingSummaryTotalPaidToBrand;

    @NonNull
    public final ItinPriceSummaryItemViewBinding payNowHotelItinPricingSummaryTotalPaidToHotel;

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

    private HotelItinPricingRewardBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ItinActiveInsuranceView itinActiveInsuranceView, @NonNull LinearLayout linearLayout2, @NonNull ScrollView scrollView, @NonNull PricingRewardAdditionalInfoButtonBinding pricingRewardAdditionalInfoButtonBinding, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding, @NonNull TextView textView2, @NonNull View view, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding2, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding3, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding4, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding5, @NonNull LinearLayout linearLayout3, @NonNull ItinPricingSummaryRewardsView itinPricingSummaryRewardsView, @NonNull View view2, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding6, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding7, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding8, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding9, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding10, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding11, @NonNull HotelItinPricingSummaryView hotelItinPricingSummaryView, @NonNull ItinPricingBundleView itinPricingBundleView, @NonNull LinearLayout linearLayout4, @NonNull LinearLayout linearLayout5, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding12, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding13, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding14, @NonNull CancelledMessageWidget cancelledMessageWidget, @NonNull TripProductListItemBinding tripProductListItemBinding, @NonNull ItinToolbar itinToolbar, @NonNull ItinViewReceiptWidget itinViewReceiptWidget) {
        this.rootView = linearLayout;
        this.agencyDisclaimerText = textView;
        this.hotelItinActiveInsuranceWidget = itinActiveInsuranceView;
        this.hotelItinFeesContainer = linearLayout2;
        this.hotelItinPricingScrollView = scrollView;
        this.hotelItinPricingSummaryAdditionalPricingInfoButton = pricingRewardAdditionalInfoButtonBinding;
        this.hotelItinPricingSummaryCouponsView = itinPriceSummaryItemViewBinding;
        this.hotelItinPricingSummaryCurrencyDisclaimer = textView2;
        this.hotelItinPricingSummaryDivider = view;
        this.hotelItinPricingSummaryInsurancePayLaterView = itinPriceSummaryItemViewBinding2;
        this.hotelItinPricingSummaryInsuranceView = itinPriceSummaryItemViewBinding3;
        this.hotelItinPricingSummaryMultipleGuestView = itinPriceSummaryItemViewBinding4;
        this.hotelItinPricingSummaryPointsView = itinPriceSummaryItemViewBinding5;
        this.hotelItinPricingSummaryPriceBreakdownContainer = linearLayout3;
        this.hotelItinPricingSummaryRewardsView = itinPricingSummaryRewardsView;
        this.hotelItinPricingSummarySubtotalWPointsDivider = view2;
        this.hotelItinPricingSummarySubtotalWPointsView = itinPriceSummaryItemViewBinding6;
        this.hotelItinPricingSummaryTaxesFeesView = itinPriceSummaryItemViewBinding7;
        this.hotelItinPricingSummaryTotalPaidToBrand = itinPriceSummaryItemViewBinding8;
        this.hotelItinPricingSummaryTotalPaidToHotel = itinPriceSummaryItemViewBinding9;
        this.hotelItinPricingSummaryTotalPrice = itinPriceSummaryItemViewBinding10;
        this.hotelItinPricingSummaryTotalPricePosCurrency = itinPriceSummaryItemViewBinding11;
        this.hotelItinPricingSummaryView = hotelItinPricingSummaryView;
        this.itinPricingBundleDescriptionView = itinPricingBundleView;
        this.payNowFeeContainer = linearLayout4;
        this.payNowHotelItinFeesContainer = linearLayout5;
        this.payNowHotelItinPricingSummarySubtotalWPointsView = itinPriceSummaryItemViewBinding12;
        this.payNowHotelItinPricingSummaryTotalPaidToBrand = itinPriceSummaryItemViewBinding13;
        this.payNowHotelItinPricingSummaryTotalPaidToHotel = itinPriceSummaryItemViewBinding14;
        this.tripFolderCancelledReservationMessage = cancelledMessageWidget;
        this.tripFolderPastProductWidget = tripProductListItemBinding;
        this.widgetItinToolbar = itinToolbar;
        this.widgetItinViewReceipt = itinViewReceiptWidget;
    }

    @NonNull
    public static HotelItinPricingRewardBinding bind(@NonNull View view) {
        View viewM86554a;
        View viewM86554a2;
        View viewM86554a3;
        View viewM86554a4;
        View viewM86554a5;
        View viewM86554a6;
        View viewM86554a7;
        int i14 = C9869R.id.agency_disclaimer_text;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.hotel_itin_active_insurance_widget;
            ItinActiveInsuranceView itinActiveInsuranceView = (ItinActiveInsuranceView) C29071b.m86554a(view, i14);
            if (itinActiveInsuranceView != null) {
                i14 = C9869R.id.hotel_itin_fees_container;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    i14 = C9869R.id.hotel_itin_pricing_scroll_view;
                    ScrollView scrollView = (ScrollView) C29071b.m86554a(view, i14);
                    if (scrollView != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9869R.id.hotel_itin_pricing_summary_additional_pricing_info_button))) != null) {
                        PricingRewardAdditionalInfoButtonBinding pricingRewardAdditionalInfoButtonBindingBind = PricingRewardAdditionalInfoButtonBinding.bind(viewM86554a);
                        i14 = C9869R.id.hotel_itin_pricing_summary_coupons_view;
                        View viewM86554a8 = C29071b.m86554a(view, i14);
                        if (viewM86554a8 != null) {
                            ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind = ItinPriceSummaryItemViewBinding.bind(viewM86554a8);
                            i14 = C9869R.id.hotel_itin_pricing_summary_currency_disclaimer;
                            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                            if (textView2 != null && (viewM86554a2 = C29071b.m86554a(view, (i14 = C9869R.id.hotel_itin_pricing_summary_divider))) != null && (viewM86554a3 = C29071b.m86554a(view, (i14 = C9869R.id.hotel_itin_pricing_summary_insurance_pay_later_view))) != null) {
                                ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind2 = ItinPriceSummaryItemViewBinding.bind(viewM86554a3);
                                i14 = C9869R.id.hotel_itin_pricing_summary_insurance_view;
                                View viewM86554a9 = C29071b.m86554a(view, i14);
                                if (viewM86554a9 != null) {
                                    ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind3 = ItinPriceSummaryItemViewBinding.bind(viewM86554a9);
                                    i14 = C9869R.id.hotel_itin_pricing_summary_multiple_guest_view;
                                    View viewM86554a10 = C29071b.m86554a(view, i14);
                                    if (viewM86554a10 != null) {
                                        ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind4 = ItinPriceSummaryItemViewBinding.bind(viewM86554a10);
                                        i14 = C9869R.id.hotel_itin_pricing_summary_points_view;
                                        View viewM86554a11 = C29071b.m86554a(view, i14);
                                        if (viewM86554a11 != null) {
                                            ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind5 = ItinPriceSummaryItemViewBinding.bind(viewM86554a11);
                                            i14 = C9869R.id.hotel_itin_pricing_summary_price_breakdown_container;
                                            LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                                            if (linearLayout2 != null) {
                                                i14 = C9869R.id.hotel_itin_pricing_summary_rewards_view;
                                                ItinPricingSummaryRewardsView itinPricingSummaryRewardsView = (ItinPricingSummaryRewardsView) C29071b.m86554a(view, i14);
                                                if (itinPricingSummaryRewardsView != null && (viewM86554a4 = C29071b.m86554a(view, (i14 = C9869R.id.hotel_itin_pricing_summary_subtotal_w_points_divider))) != null && (viewM86554a5 = C29071b.m86554a(view, (i14 = C9869R.id.hotel_itin_pricing_summary_subtotal_w_points_view))) != null) {
                                                    ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind6 = ItinPriceSummaryItemViewBinding.bind(viewM86554a5);
                                                    i14 = C9869R.id.hotel_itin_pricing_summary_taxes_fees_view;
                                                    View viewM86554a12 = C29071b.m86554a(view, i14);
                                                    if (viewM86554a12 != null) {
                                                        ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind7 = ItinPriceSummaryItemViewBinding.bind(viewM86554a12);
                                                        i14 = C9869R.id.hotel_itin_pricing_summary_total_paid_to_brand;
                                                        View viewM86554a13 = C29071b.m86554a(view, i14);
                                                        if (viewM86554a13 != null) {
                                                            ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind8 = ItinPriceSummaryItemViewBinding.bind(viewM86554a13);
                                                            i14 = C9869R.id.hotel_itin_pricing_summary_total_paid_to_hotel;
                                                            View viewM86554a14 = C29071b.m86554a(view, i14);
                                                            if (viewM86554a14 != null) {
                                                                ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind9 = ItinPriceSummaryItemViewBinding.bind(viewM86554a14);
                                                                i14 = C9869R.id.hotel_itin_pricing_summary_total_price;
                                                                View viewM86554a15 = C29071b.m86554a(view, i14);
                                                                if (viewM86554a15 != null) {
                                                                    ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind10 = ItinPriceSummaryItemViewBinding.bind(viewM86554a15);
                                                                    i14 = C9869R.id.hotel_itin_pricing_summary_total_price_pos_currency;
                                                                    View viewM86554a16 = C29071b.m86554a(view, i14);
                                                                    if (viewM86554a16 != null) {
                                                                        ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind11 = ItinPriceSummaryItemViewBinding.bind(viewM86554a16);
                                                                        i14 = C9869R.id.hotel_itin_pricing_summary_view;
                                                                        HotelItinPricingSummaryView hotelItinPricingSummaryView = (HotelItinPricingSummaryView) C29071b.m86554a(view, i14);
                                                                        if (hotelItinPricingSummaryView != null) {
                                                                            i14 = C9869R.id.itin_pricing_bundle_description_view;
                                                                            ItinPricingBundleView itinPricingBundleView = (ItinPricingBundleView) C29071b.m86554a(view, i14);
                                                                            if (itinPricingBundleView != null) {
                                                                                i14 = C9869R.id.pay_now_fee_container;
                                                                                LinearLayout linearLayout3 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                                if (linearLayout3 != null) {
                                                                                    i14 = C9869R.id.pay_now_hotel_itin_fees_container;
                                                                                    LinearLayout linearLayout4 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                                    if (linearLayout4 != null && (viewM86554a6 = C29071b.m86554a(view, (i14 = C9869R.id.pay_now_hotel_itin_pricing_summary_subtotal_w_points_view))) != null) {
                                                                                        ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind12 = ItinPriceSummaryItemViewBinding.bind(viewM86554a6);
                                                                                        i14 = C9869R.id.pay_now_hotel_itin_pricing_summary_total_paid_to_brand;
                                                                                        View viewM86554a17 = C29071b.m86554a(view, i14);
                                                                                        if (viewM86554a17 != null) {
                                                                                            ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind13 = ItinPriceSummaryItemViewBinding.bind(viewM86554a17);
                                                                                            i14 = C9869R.id.pay_now_hotel_itin_pricing_summary_total_paid_to_hotel;
                                                                                            View viewM86554a18 = C29071b.m86554a(view, i14);
                                                                                            if (viewM86554a18 != null) {
                                                                                                ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind14 = ItinPriceSummaryItemViewBinding.bind(viewM86554a18);
                                                                                                i14 = C9869R.id.trip_folder_cancelled_reservation_message;
                                                                                                CancelledMessageWidget cancelledMessageWidget = (CancelledMessageWidget) C29071b.m86554a(view, i14);
                                                                                                if (cancelledMessageWidget != null && (viewM86554a7 = C29071b.m86554a(view, (i14 = C9869R.id.trip_folder_past_product_widget))) != null) {
                                                                                                    TripProductListItemBinding tripProductListItemBindingBind = TripProductListItemBinding.bind(viewM86554a7);
                                                                                                    i14 = C9869R.id.widget_itin_toolbar;
                                                                                                    ItinToolbar itinToolbar = (ItinToolbar) C29071b.m86554a(view, i14);
                                                                                                    if (itinToolbar != null) {
                                                                                                        i14 = C9869R.id.widget_itin_view_receipt;
                                                                                                        ItinViewReceiptWidget itinViewReceiptWidget = (ItinViewReceiptWidget) C29071b.m86554a(view, i14);
                                                                                                        if (itinViewReceiptWidget != null) {
                                                                                                            return new HotelItinPricingRewardBinding((LinearLayout) view, textView, itinActiveInsuranceView, linearLayout, scrollView, pricingRewardAdditionalInfoButtonBindingBind, itinPriceSummaryItemViewBindingBind, textView2, viewM86554a2, itinPriceSummaryItemViewBindingBind2, itinPriceSummaryItemViewBindingBind3, itinPriceSummaryItemViewBindingBind4, itinPriceSummaryItemViewBindingBind5, linearLayout2, itinPricingSummaryRewardsView, viewM86554a4, itinPriceSummaryItemViewBindingBind6, itinPriceSummaryItemViewBindingBind7, itinPriceSummaryItemViewBindingBind8, itinPriceSummaryItemViewBindingBind9, itinPriceSummaryItemViewBindingBind10, itinPriceSummaryItemViewBindingBind11, hotelItinPricingSummaryView, itinPricingBundleView, linearLayout3, linearLayout4, itinPriceSummaryItemViewBindingBind12, itinPriceSummaryItemViewBindingBind13, itinPriceSummaryItemViewBindingBind14, cancelledMessageWidget, tripProductListItemBindingBind, itinToolbar, itinViewReceiptWidget);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelItinPricingRewardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelItinPricingRewardBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.hotel_itin_pricing_reward, viewGroup, false);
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
