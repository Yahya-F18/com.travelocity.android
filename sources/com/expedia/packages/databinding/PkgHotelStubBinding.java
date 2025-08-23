package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.searchresults.HotelResultsPresenter;
import com.expedia.packages.C16389R;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class PkgHotelStubBinding implements InterfaceC29070a {

    @NonNull
    private final HotelResultsPresenter rootView;

    private PkgHotelStubBinding(@NonNull HotelResultsPresenter hotelResultsPresenter) {
        this.rootView = hotelResultsPresenter;
    }

    @NonNull
    public static PkgHotelStubBinding bind(@NonNull View view) {
        if (view != null) {
            return new PkgHotelStubBinding((HotelResultsPresenter) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static PkgHotelStubBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PkgHotelStubBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16389R.layout.pkg_hotel_stub, viewGroup, false);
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
