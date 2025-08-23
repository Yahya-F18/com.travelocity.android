package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class CarItinPricingSummarySectionViewBinding implements InterfaceC29070a {

    @NonNull
    public final PricingRewardAdditionalInfoButtonBinding carItinPricingSummaryAdditionalPricingInfoButton;

    @NonNull
    public final ItinPriceSummaryItemViewBinding carItinPricingSummaryBasePriceCounter;

    @NonNull
    public final ItinPriceSummaryItemViewBinding carItinPricingSummaryCollisionDamagePlan;

    @NonNull
    public final TextView carItinPricingSummaryCurrencyDisclaimer;

    @NonNull
    public final LinearLayout carItinPricingSummaryEquipmentBreakdownContainer;

    @NonNull
    public final ItinPriceSummaryItemViewBinding carItinPricingSummaryEstimatedTotalDueAtCounter;

    @NonNull
    public final LinearLayout carItinPricingSummaryExpediaCollectBreakdownContainer;

    @NonNull
    public final TextView carItinPricingSummaryLocalCurrencyDisclaimer;

    @NonNull
    public final ItinPriceSummaryItemViewBinding carItinPricingSummaryPointsView;

    @NonNull
    public final View carItinPricingSummarySubtotalWPointsDivider;

    @NonNull
    public final ItinPriceSummaryItemViewBinding carItinPricingSummarySubtotalWPointsView;

    @NonNull
    public final ItinPriceSummaryItemViewBinding carItinPricingSummaryTaxesAndFeesCounter;

    @NonNull
    public final ItinPriceSummaryItemViewBinding carItinPricingSummaryTaxesAndFeesSubtotalView;

    @NonNull
    public final ItinPriceSummaryItemViewBinding carItinPricingSummaryTotalPaidToExpedia;

    @NonNull
    public final ItinPriceSummaryItemViewBinding carItinPricingSummaryTotalPrice;

    @NonNull
    public final View carItinPricingSummaryTotalPriceDivider;

    @NonNull
    public final ItinPricingBundleView itinPricingBundleDescriptionView;

    @NonNull
    private final View rootView;

    private CarItinPricingSummarySectionViewBinding(@NonNull View view, @NonNull PricingRewardAdditionalInfoButtonBinding pricingRewardAdditionalInfoButtonBinding, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding2, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding3, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding4, @NonNull View view2, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding5, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding6, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding7, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding8, @NonNull ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBinding9, @NonNull View view3, @NonNull ItinPricingBundleView itinPricingBundleView) {
        this.rootView = view;
        this.carItinPricingSummaryAdditionalPricingInfoButton = pricingRewardAdditionalInfoButtonBinding;
        this.carItinPricingSummaryBasePriceCounter = itinPriceSummaryItemViewBinding;
        this.carItinPricingSummaryCollisionDamagePlan = itinPriceSummaryItemViewBinding2;
        this.carItinPricingSummaryCurrencyDisclaimer = textView;
        this.carItinPricingSummaryEquipmentBreakdownContainer = linearLayout;
        this.carItinPricingSummaryEstimatedTotalDueAtCounter = itinPriceSummaryItemViewBinding3;
        this.carItinPricingSummaryExpediaCollectBreakdownContainer = linearLayout2;
        this.carItinPricingSummaryLocalCurrencyDisclaimer = textView2;
        this.carItinPricingSummaryPointsView = itinPriceSummaryItemViewBinding4;
        this.carItinPricingSummarySubtotalWPointsDivider = view2;
        this.carItinPricingSummarySubtotalWPointsView = itinPriceSummaryItemViewBinding5;
        this.carItinPricingSummaryTaxesAndFeesCounter = itinPriceSummaryItemViewBinding6;
        this.carItinPricingSummaryTaxesAndFeesSubtotalView = itinPriceSummaryItemViewBinding7;
        this.carItinPricingSummaryTotalPaidToExpedia = itinPriceSummaryItemViewBinding8;
        this.carItinPricingSummaryTotalPrice = itinPriceSummaryItemViewBinding9;
        this.carItinPricingSummaryTotalPriceDivider = view3;
        this.itinPricingBundleDescriptionView = itinPricingBundleView;
    }

    @NonNull
    public static CarItinPricingSummarySectionViewBinding bind(@NonNull View view) {
        View viewM86554a;
        View viewM86554a2;
        View viewM86554a3;
        int i14 = C9867R.id.car_itin_pricing_summary_additional_pricing_info_button;
        View viewM86554a4 = C29071b.m86554a(view, i14);
        if (viewM86554a4 != null) {
            PricingRewardAdditionalInfoButtonBinding pricingRewardAdditionalInfoButtonBindingBind = PricingRewardAdditionalInfoButtonBinding.bind(viewM86554a4);
            i14 = C9867R.id.car_itin_pricing_summary_base_price_counter;
            View viewM86554a5 = C29071b.m86554a(view, i14);
            if (viewM86554a5 != null) {
                ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind = ItinPriceSummaryItemViewBinding.bind(viewM86554a5);
                i14 = C9867R.id.car_itin_pricing_summary_collision_damage_plan;
                View viewM86554a6 = C29071b.m86554a(view, i14);
                if (viewM86554a6 != null) {
                    ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind2 = ItinPriceSummaryItemViewBinding.bind(viewM86554a6);
                    i14 = C9867R.id.car_itin_pricing_summary_currency_disclaimer;
                    TextView textView = (TextView) C29071b.m86554a(view, i14);
                    if (textView != null) {
                        i14 = C9867R.id.car_itin_pricing_summary_equipment_breakdown_container;
                        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                        if (linearLayout != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9867R.id.car_itin_pricing_summary_estimated_total_due_at_counter))) != null) {
                            ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind3 = ItinPriceSummaryItemViewBinding.bind(viewM86554a);
                            i14 = C9867R.id.car_itin_pricing_summary_expedia_collect_breakdown_container;
                            LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                            if (linearLayout2 != null) {
                                i14 = C9867R.id.car_itin_pricing_summary_local_currency_disclaimer;
                                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                                if (textView2 != null && (viewM86554a2 = C29071b.m86554a(view, (i14 = C9867R.id.car_itin_pricing_summary_points_view))) != null) {
                                    ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind4 = ItinPriceSummaryItemViewBinding.bind(viewM86554a2);
                                    i14 = C9867R.id.car_itin_pricing_summary_subtotal_w_points_divider;
                                    View viewM86554a7 = C29071b.m86554a(view, i14);
                                    if (viewM86554a7 != null && (viewM86554a3 = C29071b.m86554a(view, (i14 = C9867R.id.car_itin_pricing_summary_subtotal_w_points_view))) != null) {
                                        ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind5 = ItinPriceSummaryItemViewBinding.bind(viewM86554a3);
                                        i14 = C9867R.id.car_itin_pricing_summary_taxes_and_fees_counter;
                                        View viewM86554a8 = C29071b.m86554a(view, i14);
                                        if (viewM86554a8 != null) {
                                            ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind6 = ItinPriceSummaryItemViewBinding.bind(viewM86554a8);
                                            i14 = C9867R.id.car_itin_pricing_summary_taxes_and_fees_subtotal_view;
                                            View viewM86554a9 = C29071b.m86554a(view, i14);
                                            if (viewM86554a9 != null) {
                                                ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind7 = ItinPriceSummaryItemViewBinding.bind(viewM86554a9);
                                                i14 = C9867R.id.car_itin_pricing_summary_total_paid_to_expedia;
                                                View viewM86554a10 = C29071b.m86554a(view, i14);
                                                if (viewM86554a10 != null) {
                                                    ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind8 = ItinPriceSummaryItemViewBinding.bind(viewM86554a10);
                                                    i14 = C9867R.id.car_itin_pricing_summary_total_price;
                                                    View viewM86554a11 = C29071b.m86554a(view, i14);
                                                    if (viewM86554a11 != null) {
                                                        ItinPriceSummaryItemViewBinding itinPriceSummaryItemViewBindingBind9 = ItinPriceSummaryItemViewBinding.bind(viewM86554a11);
                                                        i14 = C9867R.id.car_itin_pricing_summary_total_price_divider;
                                                        View viewM86554a12 = C29071b.m86554a(view, i14);
                                                        if (viewM86554a12 != null) {
                                                            i14 = C9867R.id.itin_pricing_bundle_description_view;
                                                            ItinPricingBundleView itinPricingBundleView = (ItinPricingBundleView) C29071b.m86554a(view, i14);
                                                            if (itinPricingBundleView != null) {
                                                                return new CarItinPricingSummarySectionViewBinding(view, pricingRewardAdditionalInfoButtonBindingBind, itinPriceSummaryItemViewBindingBind, itinPriceSummaryItemViewBindingBind2, textView, linearLayout, itinPriceSummaryItemViewBindingBind3, linearLayout2, textView2, itinPriceSummaryItemViewBindingBind4, viewM86554a7, itinPriceSummaryItemViewBindingBind5, itinPriceSummaryItemViewBindingBind6, itinPriceSummaryItemViewBindingBind7, itinPriceSummaryItemViewBindingBind8, itinPriceSummaryItemViewBindingBind9, viewM86554a12, itinPricingBundleView);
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
    public static CarItinPricingSummarySectionViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9867R.layout.car_itin_pricing_summary_section_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
