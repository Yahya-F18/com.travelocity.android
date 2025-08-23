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
public final class HotelCellGuestRatingRecommendTextBinding implements InterfaceC29070a {

    @NonNull
    public final TextView guestRating;

    @NonNull
    public final TextView guestRatingRecommendedText;

    @NonNull
    public final TextView noGuestRating;

    @NonNull
    private final LinearLayout rootView;

    private HotelCellGuestRatingRecommendTextBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = linearLayout;
        this.guestRating = textView;
        this.guestRatingRecommendedText = textView2;
        this.noGuestRating = textView3;
    }

    @NonNull
    public static HotelCellGuestRatingRecommendTextBinding bind(@NonNull View view) {
        int i14 = C15181R.id.guest_rating;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C15181R.id.guest_rating_recommended_text;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C15181R.id.no_guest_rating;
                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                if (textView3 != null) {
                    return new HotelCellGuestRatingRecommendTextBinding((LinearLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelCellGuestRatingRecommendTextBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelCellGuestRatingRecommendTextBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_cell_guest_rating_recommend_text, viewGroup, false);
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
