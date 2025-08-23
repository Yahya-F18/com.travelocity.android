package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.searchresults.cell.widget.HotelCellDetail;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TestHotelCellTopAmenityBinding implements InterfaceC29070a {

    @NonNull
    public final HotelCellDetail hotelCellPrice;

    @NonNull
    private final HotelCellDetail rootView;

    private TestHotelCellTopAmenityBinding(@NonNull HotelCellDetail hotelCellDetail, @NonNull HotelCellDetail hotelCellDetail2) {
        this.rootView = hotelCellDetail;
        this.hotelCellPrice = hotelCellDetail2;
    }

    @NonNull
    public static TestHotelCellTopAmenityBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        HotelCellDetail hotelCellDetail = (HotelCellDetail) view;
        return new TestHotelCellTopAmenityBinding(hotelCellDetail, hotelCellDetail);
    }

    @NonNull
    public static TestHotelCellTopAmenityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TestHotelCellTopAmenityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.test_hotel_cell_top_amenity, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public HotelCellDetail getRoot() {
        return this.rootView;
    }
}
