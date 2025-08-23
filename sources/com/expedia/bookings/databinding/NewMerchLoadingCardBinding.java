package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class NewMerchLoadingCardBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView backgroundImageView;

    @NonNull
    public final TextView dateRange;

    @NonNull
    public final TextView dealsPrice;

    @NonNull
    public final TextView hotelName;

    @NonNull
    public final CardView loadingCardView;

    @NonNull
    public final TextView priceQualifier;

    @NonNull
    private final CardView rootView;

    private NewMerchLoadingCardBinding(@NonNull CardView cardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull CardView cardView2, @NonNull TextView textView4) {
        this.rootView = cardView;
        this.backgroundImageView = imageView;
        this.dateRange = textView;
        this.dealsPrice = textView2;
        this.hotelName = textView3;
        this.loadingCardView = cardView2;
        this.priceQualifier = textView4;
    }

    @NonNull
    public static NewMerchLoadingCardBinding bind(@NonNull View view) {
        int i14 = C9869R.id.background_image_view;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C9869R.id.date_range;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9869R.id.deals_price;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C9869R.id.hotel_name;
                    TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                    if (textView3 != null) {
                        CardView cardView = (CardView) view;
                        i14 = C9869R.id.price_qualifier;
                        TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                        if (textView4 != null) {
                            return new NewMerchLoadingCardBinding(cardView, imageView, textView, textView2, textView3, cardView, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static NewMerchLoadingCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NewMerchLoadingCardBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.new_merch_loading_card, viewGroup, false);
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
