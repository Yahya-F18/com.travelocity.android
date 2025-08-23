package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expediagroup.egds.components.core.views.EGDSButton;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ActivityMediaGalleryFullScreenBinding implements InterfaceC29070a {
    public final Guideline horizontalBottomLine;

    @NonNull
    public final ConstraintLayout mediaGalleryActivity;

    @NonNull
    public final EGDSTextView mediaGalleryImageDescription;

    @NonNull
    public final EGDSTextView mediaGalleryImagePosition;

    @NonNull
    public final RecyclerView mediaGalleryImages;

    @NonNull
    public final EGDSButton mediaGalleryNextButton;

    @NonNull
    public final EGDSButton mediaGalleryPreviousButton;

    @NonNull
    private final ConstraintLayout rootView;
    public final Guideline verticalMidline;

    private ActivityMediaGalleryFullScreenBinding(@NonNull ConstraintLayout constraintLayout, Guideline guideline, @NonNull ConstraintLayout constraintLayout2, @NonNull EGDSTextView eGDSTextView, @NonNull EGDSTextView eGDSTextView2, @NonNull RecyclerView recyclerView, @NonNull EGDSButton eGDSButton, @NonNull EGDSButton eGDSButton2, Guideline guideline2) {
        this.rootView = constraintLayout;
        this.horizontalBottomLine = guideline;
        this.mediaGalleryActivity = constraintLayout2;
        this.mediaGalleryImageDescription = eGDSTextView;
        this.mediaGalleryImagePosition = eGDSTextView2;
        this.mediaGalleryImages = recyclerView;
        this.mediaGalleryNextButton = eGDSButton;
        this.mediaGalleryPreviousButton = eGDSButton2;
        this.verticalMidline = guideline2;
    }

    @NonNull
    public static ActivityMediaGalleryFullScreenBinding bind(@NonNull View view) {
        Guideline guideline = (Guideline) C29071b.m86554a(view, C10001R.id.horizontal_bottom_line);
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i14 = C10001R.id.media_gallery_image_description;
        EGDSTextView eGDSTextView = (EGDSTextView) C29071b.m86554a(view, i14);
        if (eGDSTextView != null) {
            i14 = C10001R.id.media_gallery_image_position;
            EGDSTextView eGDSTextView2 = (EGDSTextView) C29071b.m86554a(view, i14);
            if (eGDSTextView2 != null) {
                i14 = C10001R.id.media_gallery_images;
                RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
                if (recyclerView != null) {
                    i14 = C10001R.id.media_gallery_next_button;
                    EGDSButton eGDSButton = (EGDSButton) C29071b.m86554a(view, i14);
                    if (eGDSButton != null) {
                        i14 = C10001R.id.media_gallery_previous_button;
                        EGDSButton eGDSButton2 = (EGDSButton) C29071b.m86554a(view, i14);
                        if (eGDSButton2 != null) {
                            return new ActivityMediaGalleryFullScreenBinding(constraintLayout, guideline, constraintLayout, eGDSTextView, eGDSTextView2, recyclerView, eGDSButton, eGDSButton2, (Guideline) C29071b.m86554a(view, C10001R.id.vertical_midline));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ActivityMediaGalleryFullScreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityMediaGalleryFullScreenBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.activity_media_gallery_full_screen, viewGroup, false);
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
