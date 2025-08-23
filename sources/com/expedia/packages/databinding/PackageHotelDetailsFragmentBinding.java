package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.hotels.infosite.HotelDetailPresenter;
import com.expedia.packages.C16389R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class PackageHotelDetailsFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final UDSFloatingLoader hotelDetailsFloatingLoader;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final HotelDetailPresenter widgetHotelDetail;

    private PackageHotelDetailsFragmentBinding(@NonNull FrameLayout frameLayout, @NonNull UDSFloatingLoader uDSFloatingLoader, @NonNull HotelDetailPresenter hotelDetailPresenter) {
        this.rootView = frameLayout;
        this.hotelDetailsFloatingLoader = uDSFloatingLoader;
        this.widgetHotelDetail = hotelDetailPresenter;
    }

    @NonNull
    public static PackageHotelDetailsFragmentBinding bind(@NonNull View view) {
        int i14 = C16389R.id.hotelDetailsFloatingLoader;
        UDSFloatingLoader uDSFloatingLoader = (UDSFloatingLoader) C29071b.m86554a(view, i14);
        if (uDSFloatingLoader != null) {
            i14 = C16389R.id.widget_hotel_detail;
            HotelDetailPresenter hotelDetailPresenter = (HotelDetailPresenter) C29071b.m86554a(view, i14);
            if (hotelDetailPresenter != null) {
                return new PackageHotelDetailsFragmentBinding((FrameLayout) view, uDSFloatingLoader, hotelDetailPresenter);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static PackageHotelDetailsFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PackageHotelDetailsFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16389R.layout.package_hotel_details_fragment, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
