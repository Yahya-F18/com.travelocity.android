package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.UDSBadge;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class NewMerchHotelCardBinding implements InterfaceC29070a {

    @NonNull
    public final TextView dateRange;

    @NonNull
    public final ImageView dealsBackground;

    @NonNull
    public final CardView dealsCardview;

    @NonNull
    public final TextView dealsPrice;

    @NonNull
    public final TextView dealsStrikeThroughPrice;

    @NonNull
    public final UDSBadge discountBadge;

    @NonNull
    public final TextView hotelName;

    @NonNull
    public final TextView location;

    @NonNull
    public final TextView priceQualifier;

    @NonNull
    public final TextView rating;

    @NonNull
    public final TextView ratingQualifier;

    @NonNull
    public final TextView reviews;

    @NonNull
    private final CardView rootView;

    @NonNull
    public final UDSBadge vipBadge;

    private NewMerchHotelCardBinding(@NonNull CardView cardView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull CardView cardView2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull UDSBadge uDSBadge, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull UDSBadge uDSBadge2) {
        this.rootView = cardView;
        this.dateRange = textView;
        this.dealsBackground = imageView;
        this.dealsCardview = cardView2;
        this.dealsPrice = textView2;
        this.dealsStrikeThroughPrice = textView3;
        this.discountBadge = uDSBadge;
        this.hotelName = textView4;
        this.location = textView5;
        this.priceQualifier = textView6;
        this.rating = textView7;
        this.ratingQualifier = textView8;
        this.reviews = textView9;
        this.vipBadge = uDSBadge2;
    }

    @NonNull
    public static NewMerchHotelCardBinding bind(@NonNull View view) {
        int i14 = C9869R.id.date_range;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.deals_background;
            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
            if (imageView != null) {
                CardView cardView = (CardView) view;
                i14 = C9869R.id.deals_price;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C9869R.id.deals_strike_through_price;
                    TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                    if (textView3 != null) {
                        i14 = C9869R.id.discount_badge;
                        UDSBadge uDSBadge = (UDSBadge) C29071b.m86554a(view, i14);
                        if (uDSBadge != null) {
                            i14 = C9869R.id.hotel_name;
                            TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                            if (textView4 != null) {
                                i14 = C9869R.id.location;
                                TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                                if (textView5 != null) {
                                    i14 = C9869R.id.price_qualifier;
                                    TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                                    if (textView6 != null) {
                                        i14 = C9869R.id.rating;
                                        TextView textView7 = (TextView) C29071b.m86554a(view, i14);
                                        if (textView7 != null) {
                                            i14 = C9869R.id.rating_qualifier;
                                            TextView textView8 = (TextView) C29071b.m86554a(view, i14);
                                            if (textView8 != null) {
                                                i14 = C9869R.id.reviews;
                                                TextView textView9 = (TextView) C29071b.m86554a(view, i14);
                                                if (textView9 != null) {
                                                    i14 = C9869R.id.vip_badge;
                                                    UDSBadge uDSBadge2 = (UDSBadge) C29071b.m86554a(view, i14);
                                                    if (uDSBadge2 != null) {
                                                        return new NewMerchHotelCardBinding(cardView, textView, imageView, cardView, textView2, textView3, uDSBadge, textView4, textView5, textView6, textView7, textView8, textView9, uDSBadge2);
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
    public static NewMerchHotelCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NewMerchHotelCardBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.new_merch_hotel_card, viewGroup, false);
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
