package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.common.PriceSummaryItemView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinPriceSummaryItemViewBinding implements InterfaceC29070a {

    @NonNull
    public final TextView itinLineItemViewLabelText;

    @NonNull
    public final TextView itinLineItemViewPriceText;

    @NonNull
    private final PriceSummaryItemView rootView;

    private ItinPriceSummaryItemViewBinding(@NonNull PriceSummaryItemView priceSummaryItemView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = priceSummaryItemView;
        this.itinLineItemViewLabelText = textView;
        this.itinLineItemViewPriceText = textView2;
    }

    @NonNull
    public static ItinPriceSummaryItemViewBinding bind(@NonNull View view) {
        int i14 = C9867R.id.itin_line_item_view_label_text;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9867R.id.itin_line_item_view_price_text;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                return new ItinPriceSummaryItemViewBinding((PriceSummaryItemView) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinPriceSummaryItemViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinPriceSummaryItemViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_price_summary_item_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public PriceSummaryItemView getRoot() {
        return this.rootView;
    }
}
