package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class GalleryVideoBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView galleryItemVideoView;

    @NonNull
    private final FrameLayout rootView;

    private GalleryVideoBinding(@NonNull FrameLayout frameLayout, @NonNull ComposeView composeView) {
        this.rootView = frameLayout;
        this.galleryItemVideoView = composeView;
    }

    @NonNull
    public static GalleryVideoBinding bind(@NonNull View view) {
        int i14 = C10001R.id.gallery_item_video_view;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            return new GalleryVideoBinding((FrameLayout) view, composeView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static GalleryVideoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static GalleryVideoBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.gallery_video, viewGroup, false);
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
