package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.hotels.C15181R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelGalleryGridActivityBinding implements InterfaceC29070a {

    @NonNull
    public final View galleryGridToolbarDropshadow;

    @NonNull
    public final RecyclerView hotelGalleryGridRecycler;

    @NonNull
    public final UDSToolbar hotelGalleryGridToolbar;

    @NonNull
    private final ConstraintLayout rootView;

    private HotelGalleryGridActivityBinding(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = constraintLayout;
        this.galleryGridToolbarDropshadow = view;
        this.hotelGalleryGridRecycler = recyclerView;
        this.hotelGalleryGridToolbar = uDSToolbar;
    }

    @NonNull
    public static HotelGalleryGridActivityBinding bind(@NonNull View view) {
        int i14 = C15181R.id.gallery_grid_toolbar_dropshadow;
        View viewM86554a = C29071b.m86554a(view, i14);
        if (viewM86554a != null) {
            i14 = C15181R.id.hotel_gallery_grid_recycler;
            RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
            if (recyclerView != null) {
                i14 = C15181R.id.hotel_gallery_grid_toolbar;
                UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                if (uDSToolbar != null) {
                    return new HotelGalleryGridActivityBinding((ConstraintLayout) view, viewM86554a, recyclerView, uDSToolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelGalleryGridActivityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelGalleryGridActivityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_gallery_grid_activity, viewGroup, false);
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
