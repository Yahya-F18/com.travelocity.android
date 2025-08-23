package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.gallery.content.HotelDetailGalleryView;
import com.expedia.hotels.infosite.gallery.toolbar.HotelGalleryToolbar;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelGalleryActivityBinding implements InterfaceC29070a {

    @NonNull
    public final HotelDetailGalleryView fullscreenHotelGallery;

    @NonNull
    public final HotelGalleryToolbar hotelGalleryToolbar;

    @NonNull
    private final ConstraintLayout rootView;

    private HotelGalleryActivityBinding(@NonNull ConstraintLayout constraintLayout, @NonNull HotelDetailGalleryView hotelDetailGalleryView, @NonNull HotelGalleryToolbar hotelGalleryToolbar) {
        this.rootView = constraintLayout;
        this.fullscreenHotelGallery = hotelDetailGalleryView;
        this.hotelGalleryToolbar = hotelGalleryToolbar;
    }

    @NonNull
    public static HotelGalleryActivityBinding bind(@NonNull View view) {
        int i14 = C15181R.id.fullscreen_hotel_gallery;
        HotelDetailGalleryView hotelDetailGalleryView = (HotelDetailGalleryView) C29071b.m86554a(view, i14);
        if (hotelDetailGalleryView != null) {
            i14 = C15181R.id.hotel_gallery_toolbar;
            HotelGalleryToolbar hotelGalleryToolbar = (HotelGalleryToolbar) C29071b.m86554a(view, i14);
            if (hotelGalleryToolbar != null) {
                return new HotelGalleryActivityBinding((ConstraintLayout) view, hotelDetailGalleryView, hotelGalleryToolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelGalleryActivityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelGalleryActivityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_gallery_activity, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
