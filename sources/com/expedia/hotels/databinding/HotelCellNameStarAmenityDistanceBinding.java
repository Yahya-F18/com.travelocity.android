package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.widget.StarRatingBar;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelCellNameStarAmenityDistanceBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout enrichedMessagesLayout;

    @NonNull
    public final TextView hotelName;

    @NonNull
    public final TextView hotelNeighborhoodOrDistanceFromLocation;

    @NonNull
    private final View rootView;

    @NonNull
    public final StarRatingBar starRatingBar;

    private HotelCellNameStarAmenityDistanceBinding(@NonNull View view, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull StarRatingBar starRatingBar) {
        this.rootView = view;
        this.enrichedMessagesLayout = linearLayout;
        this.hotelName = textView;
        this.hotelNeighborhoodOrDistanceFromLocation = textView2;
        this.starRatingBar = starRatingBar;
    }

    @NonNull
    public static HotelCellNameStarAmenityDistanceBinding bind(@NonNull View view) {
        int i14 = C15181R.id.enriched_messages_layout;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C15181R.id.hotel_name;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C15181R.id.hotel_neighborhood_or_distance_from_location;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C15181R.id.star_rating_bar;
                    StarRatingBar starRatingBar = (StarRatingBar) C29071b.m86554a(view, i14);
                    if (starRatingBar != null) {
                        return new HotelCellNameStarAmenityDistanceBinding(view, linearLayout, textView, textView2, starRatingBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelCellNameStarAmenityDistanceBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.hotel_cell_name_star_amenity_distance, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
