package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.details.HotelDetailView;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TestHotelDetailViewBinding implements InterfaceC29070a {

    @NonNull
    private final HotelDetailView rootView;

    private TestHotelDetailViewBinding(@NonNull HotelDetailView hotelDetailView) {
        this.rootView = hotelDetailView;
    }

    @NonNull
    public static TestHotelDetailViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new TestHotelDetailViewBinding((HotelDetailView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static TestHotelDetailViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TestHotelDetailViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.test_hotel_detail_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public HotelDetailView getRoot() {
        return this.rootView;
    }
}
