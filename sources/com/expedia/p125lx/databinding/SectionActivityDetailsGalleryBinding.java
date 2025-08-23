package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.recycler.RecyclerGallery;
import com.expedia.p125lx.C16007R;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class SectionActivityDetailsGalleryBinding implements InterfaceC29070a {

    @NonNull
    public final RecyclerGallery activityGallery;

    @NonNull
    private final RecyclerGallery rootView;

    private SectionActivityDetailsGalleryBinding(@NonNull RecyclerGallery recyclerGallery, @NonNull RecyclerGallery recyclerGallery2) {
        this.rootView = recyclerGallery;
        this.activityGallery = recyclerGallery2;
    }

    @NonNull
    public static SectionActivityDetailsGalleryBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerGallery recyclerGallery = (RecyclerGallery) view;
        return new SectionActivityDetailsGalleryBinding(recyclerGallery, recyclerGallery);
    }

    @NonNull
    public static SectionActivityDetailsGalleryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SectionActivityDetailsGalleryBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.section_activity_details_gallery, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public RecyclerGallery getRoot() {
        return this.rootView;
    }
}
