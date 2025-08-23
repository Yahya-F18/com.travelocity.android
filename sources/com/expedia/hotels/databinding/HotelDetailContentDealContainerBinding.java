package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelDetailContentDealContainerBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout hotelDetailPromoMessageContainer;

    @NonNull
    public final TextView promoText;

    @NonNull
    public final TextView regularLoyaltyApplied;

    @NonNull
    private final LinearLayout rootView;

    private HotelDetailContentDealContainerBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.hotelDetailPromoMessageContainer = linearLayout2;
        this.promoText = textView;
        this.regularLoyaltyApplied = textView2;
    }

    @NonNull
    public static HotelDetailContentDealContainerBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i14 = C15181R.id.promo_text;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C15181R.id.regular_loyalty_applied;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                return new HotelDetailContentDealContainerBinding(linearLayout, linearLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelDetailContentDealContainerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelDetailContentDealContainerBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_detail_content_deal_container, viewGroup, false);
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
