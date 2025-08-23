package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.searchresults.cell.widget.HotelCellAmenities;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TestHotelCellAmenitiesBinding implements InterfaceC29070a {

    @NonNull
    public final HotelCellAmenities hotelCellAmenities;

    @NonNull
    private final HotelCellAmenities rootView;

    private TestHotelCellAmenitiesBinding(@NonNull HotelCellAmenities hotelCellAmenities, @NonNull HotelCellAmenities hotelCellAmenities2) {
        this.rootView = hotelCellAmenities;
        this.hotelCellAmenities = hotelCellAmenities2;
    }

    @NonNull
    public static TestHotelCellAmenitiesBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        HotelCellAmenities hotelCellAmenities = (HotelCellAmenities) view;
        return new TestHotelCellAmenitiesBinding(hotelCellAmenities, hotelCellAmenities);
    }

    @NonNull
    public static TestHotelCellAmenitiesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TestHotelCellAmenitiesBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.test_hotel_cell_amenities, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public HotelCellAmenities getRoot() {
        return this.rootView;
    }
}
