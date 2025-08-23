package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.trips.C9867R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinPricingRewardsSubtotalWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final View divider;

    @NonNull
    public final TextView rewardPointsUsedText;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView subtotalDeductionText;

    @NonNull
    public final TextView subtotalPrice;

    @NonNull
    public final TextView subtotalText;

    @NonNull
    public final TextView taxesAndFeesLabel;

    @NonNull
    public final TextView taxesAndFeesPrice;

    private ItinPricingRewardsSubtotalWidgetBinding(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.rootView = constraintLayout;
        this.divider = view;
        this.rewardPointsUsedText = textView;
        this.subtotalDeductionText = textView2;
        this.subtotalPrice = textView3;
        this.subtotalText = textView4;
        this.taxesAndFeesLabel = textView5;
        this.taxesAndFeesPrice = textView6;
    }

    @NonNull
    public static ItinPricingRewardsSubtotalWidgetBinding bind(@NonNull View view) {
        int i14 = C9867R.id.divider;
        View viewM86554a = C29071b.m86554a(view, i14);
        if (viewM86554a != null) {
            i14 = C9867R.id.reward_points_used_text;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9867R.id.subtotal_deduction_text;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C9867R.id.subtotal_price;
                    TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                    if (textView3 != null) {
                        i14 = C9867R.id.subtotal_text;
                        TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                        if (textView4 != null) {
                            i14 = C9867R.id.taxes_and_fees_label;
                            TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                            if (textView5 != null) {
                                i14 = C9867R.id.taxes_and_fees_price;
                                TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                                if (textView6 != null) {
                                    return new ItinPricingRewardsSubtotalWidgetBinding((ConstraintLayout) view, viewM86554a, textView, textView2, textView3, textView4, textView5, textView6);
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
    public static ItinPricingRewardsSubtotalWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinPricingRewardsSubtotalWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_pricing_rewards_subtotal_widget, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
