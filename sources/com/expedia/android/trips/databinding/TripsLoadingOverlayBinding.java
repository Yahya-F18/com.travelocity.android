package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.android.trips.C9867R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TripsLoadingOverlayBinding implements InterfaceC29070a {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final UDSLoader tripsLoadingOverlay;

    @NonNull
    public final TextView tripsLoadingOverlayText;

    private TripsLoadingOverlayBinding(@NonNull ConstraintLayout constraintLayout, @NonNull UDSLoader uDSLoader, @NonNull TextView textView) {
        this.rootView = constraintLayout;
        this.tripsLoadingOverlay = uDSLoader;
        this.tripsLoadingOverlayText = textView;
    }

    @NonNull
    public static TripsLoadingOverlayBinding bind(@NonNull View view) {
        int i14 = C9867R.id.trips_loading_overlay;
        UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
        if (uDSLoader != null) {
            i14 = C9867R.id.trips_loading_overlay_text;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new TripsLoadingOverlayBinding((ConstraintLayout) view, uDSLoader, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TripsLoadingOverlayBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripsLoadingOverlayBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.trips_loading_overlay, viewGroup, false);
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
