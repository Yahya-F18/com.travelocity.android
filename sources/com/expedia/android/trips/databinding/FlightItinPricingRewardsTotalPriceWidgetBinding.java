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
public final class FlightItinPricingRewardsTotalPriceWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final TextView currencyDisclaimerText;

    @NonNull
    public final View dividerOne;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView totalLabelText;

    @NonNull
    public final TextView totalPriceText;

    private FlightItinPricingRewardsTotalPriceWidgetBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull View view, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = constraintLayout;
        this.currencyDisclaimerText = textView;
        this.dividerOne = view;
        this.totalLabelText = textView2;
        this.totalPriceText = textView3;
    }

    @NonNull
    public static FlightItinPricingRewardsTotalPriceWidgetBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C9867R.id.currency_disclaimer_text;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9867R.id.divider_one))) != null) {
            i14 = C9867R.id.total_label_text;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C9867R.id.total_price_text;
                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                if (textView3 != null) {
                    return new FlightItinPricingRewardsTotalPriceWidgetBinding((ConstraintLayout) view, textView, viewM86554a, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static FlightItinPricingRewardsTotalPriceWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FlightItinPricingRewardsTotalPriceWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.flight_itin_pricing_rewards_total_price_widget, viewGroup, false);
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
