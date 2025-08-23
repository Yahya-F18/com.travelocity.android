package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ButtonDestinationDealLobBinding implements InterfaceC29070a {

    @NonNull
    public final TextView dealDateRange;

    @NonNull
    public final TextView lobButtonTitle;

    @NonNull
    public final CardView lobDealButton;

    @NonNull
    private final CardView rootView;

    private ButtonDestinationDealLobBinding(@NonNull CardView cardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull CardView cardView2) {
        this.rootView = cardView;
        this.dealDateRange = textView;
        this.lobButtonTitle = textView2;
        this.lobDealButton = cardView2;
    }

    @NonNull
    public static ButtonDestinationDealLobBinding bind(@NonNull View view) {
        int i14 = C9869R.id.deal_date_range;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.lob_button_title;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                CardView cardView = (CardView) view;
                return new ButtonDestinationDealLobBinding(cardView, textView, textView2, cardView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ButtonDestinationDealLobBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ButtonDestinationDealLobBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.button_destination_deal_lob, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public CardView getRoot() {
        return this.rootView;
    }
}
