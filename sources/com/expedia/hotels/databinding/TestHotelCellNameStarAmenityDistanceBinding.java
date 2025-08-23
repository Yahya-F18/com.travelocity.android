package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.searchresults.cell.widget.HotelCellNameStarAmenityDistance;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TestHotelCellNameStarAmenityDistanceBinding implements InterfaceC29070a {

    @NonNull
    private final HotelCellNameStarAmenityDistance rootView;

    private TestHotelCellNameStarAmenityDistanceBinding(@NonNull HotelCellNameStarAmenityDistance hotelCellNameStarAmenityDistance) {
        this.rootView = hotelCellNameStarAmenityDistance;
    }

    @NonNull
    public static TestHotelCellNameStarAmenityDistanceBinding bind(@NonNull View view) {
        if (view != null) {
            return new TestHotelCellNameStarAmenityDistanceBinding((HotelCellNameStarAmenityDistance) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static TestHotelCellNameStarAmenityDistanceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TestHotelCellNameStarAmenityDistanceBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.test_hotel_cell_name_star_amenity_distance, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public HotelCellNameStarAmenityDistance getRoot() {
        return this.rootView;
    }
}
