package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.searchresults.HotelResultsPresenter;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelResultsPresenterStubBinding implements InterfaceC29070a {

    @NonNull
    private final HotelResultsPresenter rootView;

    @NonNull
    public final HotelResultsPresenter widgetHotelResults;

    private HotelResultsPresenterStubBinding(@NonNull HotelResultsPresenter hotelResultsPresenter, @NonNull HotelResultsPresenter hotelResultsPresenter2) {
        this.rootView = hotelResultsPresenter;
        this.widgetHotelResults = hotelResultsPresenter2;
    }

    @NonNull
    public static HotelResultsPresenterStubBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        HotelResultsPresenter hotelResultsPresenter = (HotelResultsPresenter) view;
        return new HotelResultsPresenterStubBinding(hotelResultsPresenter, hotelResultsPresenter);
    }

    @NonNull
    public static HotelResultsPresenterStubBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelResultsPresenterStubBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_results_presenter_stub, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public HotelResultsPresenter getRoot() {
        return this.rootView;
    }
}
