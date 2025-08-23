package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.recycler.RecyclerGalleryImageView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class GalleryImageBinding implements InterfaceC29070a {

    @NonNull
    public final RecyclerGalleryImageView galleryItemImageView;

    @NonNull
    public final UDSLoader galleryItemLoader;

    @NonNull
    public final TextView photoCountTextview;

    @NonNull
    private final FrameLayout rootView;

    private GalleryImageBinding(@NonNull FrameLayout frameLayout, @NonNull RecyclerGalleryImageView recyclerGalleryImageView, @NonNull UDSLoader uDSLoader, @NonNull TextView textView) {
        this.rootView = frameLayout;
        this.galleryItemImageView = recyclerGalleryImageView;
        this.galleryItemLoader = uDSLoader;
        this.photoCountTextview = textView;
    }

    @NonNull
    public static GalleryImageBinding bind(@NonNull View view) {
        int i14 = C10001R.id.gallery_item_image_view;
        RecyclerGalleryImageView recyclerGalleryImageView = (RecyclerGalleryImageView) C29071b.m86554a(view, i14);
        if (recyclerGalleryImageView != null) {
            i14 = C10001R.id.gallery_item_loader;
            UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
            if (uDSLoader != null) {
                i14 = C10001R.id.photo_count_textview;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    return new GalleryImageBinding((FrameLayout) view, recyclerGalleryImageView, uDSLoader, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static GalleryImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static GalleryImageBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.gallery_image, viewGroup, false);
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
