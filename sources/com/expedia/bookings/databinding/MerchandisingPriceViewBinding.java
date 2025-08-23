package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import com.wefika.flowlayout.FlowLayout;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class MerchandisingPriceViewBinding implements InterfaceC29070a {

    @NonNull
    public final TextView dealsPrice;

    @NonNull
    public final TextView dealsStrikeThroughPrice;

    @NonNull
    public final TextView payAtHotelFeeText;

    @NonNull
    public final TextView priceQualifier;

    @NonNull
    private final FlowLayout rootView;

    private MerchandisingPriceViewBinding(@NonNull FlowLayout flowLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.rootView = flowLayout;
        this.dealsPrice = textView;
        this.dealsStrikeThroughPrice = textView2;
        this.payAtHotelFeeText = textView3;
        this.priceQualifier = textView4;
    }

    @NonNull
    public static MerchandisingPriceViewBinding bind(@NonNull View view) {
        int i14 = C9869R.id.deals_price;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.deals_strike_through_price;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C9869R.id.pay_at_hotel_fee_text;
                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                if (textView3 != null) {
                    i14 = C9869R.id.price_qualifier;
                    TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                    if (textView4 != null) {
                        return new MerchandisingPriceViewBinding((FlowLayout) view, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static MerchandisingPriceViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MerchandisingPriceViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.merchandising_price_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FlowLayout getRoot() {
        return this.rootView;
    }
}
