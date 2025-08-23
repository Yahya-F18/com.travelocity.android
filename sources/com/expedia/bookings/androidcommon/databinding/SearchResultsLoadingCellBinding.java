package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class SearchResultsLoadingCellBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView backgroundImageView;

    @NonNull
    public final CardView cardView;

    @NonNull
    public final LinearLayout hotelLoadingCellContainer;

    @NonNull
    public final FrameLayout root;

    @NonNull
    private final FrameLayout rootView;

    private SearchResultsLoadingCellBinding(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull CardView cardView, @NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.backgroundImageView = imageView;
        this.cardView = cardView;
        this.hotelLoadingCellContainer = linearLayout;
        this.root = frameLayout2;
    }

    @NonNull
    public static SearchResultsLoadingCellBinding bind(@NonNull View view) {
        int i14 = C10001R.id.background_image_view;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C10001R.id.card_view;
            CardView cardView = (CardView) C29071b.m86554a(view, i14);
            if (cardView != null) {
                i14 = C10001R.id.hotel_loading_cell_container;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    return new SearchResultsLoadingCellBinding(frameLayout, imageView, cardView, linearLayout, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static SearchResultsLoadingCellBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SearchResultsLoadingCellBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.search_results_loading_cell, viewGroup, false);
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
