package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.HotelDetailPresenter;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelDetailPresenterStubBinding implements InterfaceC29070a {

    @NonNull
    private final HotelDetailPresenter rootView;

    @NonNull
    public final HotelDetailPresenter widgetHotelDetail;

    private HotelDetailPresenterStubBinding(@NonNull HotelDetailPresenter hotelDetailPresenter, @NonNull HotelDetailPresenter hotelDetailPresenter2) {
        this.rootView = hotelDetailPresenter;
        this.widgetHotelDetail = hotelDetailPresenter2;
    }

    @NonNull
    public static HotelDetailPresenterStubBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        HotelDetailPresenter hotelDetailPresenter = (HotelDetailPresenter) view;
        return new HotelDetailPresenterStubBinding(hotelDetailPresenter, hotelDetailPresenter);
    }

    @NonNull
    public static HotelDetailPresenterStubBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelDetailPresenterStubBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_detail_presenter_stub, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public HotelDetailPresenter getRoot() {
        return this.rootView;
    }
}
