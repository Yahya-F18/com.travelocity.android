package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.hotels.C15181R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelDetailGalleryViewHolderBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView galleryItemImageView;

    @NonNull
    public final UDSLoader galleryItemLoader;

    @NonNull
    private final FrameLayout rootView;

    private HotelDetailGalleryViewHolderBinding(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull UDSLoader uDSLoader) {
        this.rootView = frameLayout;
        this.galleryItemImageView = imageView;
        this.galleryItemLoader = uDSLoader;
    }

    @NonNull
    public static HotelDetailGalleryViewHolderBinding bind(@NonNull View view) {
        int i14 = C15181R.id.gallery_item_image_view;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C15181R.id.gallery_item_loader;
            UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
            if (uDSLoader != null) {
                return new HotelDetailGalleryViewHolderBinding((FrameLayout) view, imageView, uDSLoader);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelDetailGalleryViewHolderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelDetailGalleryViewHolderBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_detail_gallery_view_holder, viewGroup, false);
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
