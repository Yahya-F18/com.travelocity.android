package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.searchresults.cell.widget.HotelCellPrice;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TestHotelCellPriceTopAmenityBinding implements InterfaceC29070a {

    @NonNull
    public final HotelCellPrice hotelCellPrice;

    @NonNull
    private final HotelCellPrice rootView;

    private TestHotelCellPriceTopAmenityBinding(@NonNull HotelCellPrice hotelCellPrice, @NonNull HotelCellPrice hotelCellPrice2) {
        this.rootView = hotelCellPrice;
        this.hotelCellPrice = hotelCellPrice2;
    }

    @NonNull
    public static TestHotelCellPriceTopAmenityBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        HotelCellPrice hotelCellPrice = (HotelCellPrice) view;
        return new TestHotelCellPriceTopAmenityBinding(hotelCellPrice, hotelCellPrice);
    }

    @NonNull
    public static TestHotelCellPriceTopAmenityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TestHotelCellPriceTopAmenityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.test_hotel_cell_price_top_amenity, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public HotelCellPrice getRoot() {
        return this.rootView;
    }
}
