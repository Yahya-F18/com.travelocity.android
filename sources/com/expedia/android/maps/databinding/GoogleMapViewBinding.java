package com.expedia.android.maps.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.maps.C9764R;
import com.expedia.android.maps.google.EGGoogleMapView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class GoogleMapViewBinding implements InterfaceC29070a {

    @NonNull
    public final EGGoogleMapView googleMapView;

    @NonNull
    private final EGGoogleMapView rootView;

    private GoogleMapViewBinding(@NonNull EGGoogleMapView eGGoogleMapView, @NonNull EGGoogleMapView eGGoogleMapView2) {
        this.rootView = eGGoogleMapView;
        this.googleMapView = eGGoogleMapView2;
    }

    @NonNull
    public static GoogleMapViewBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        EGGoogleMapView eGGoogleMapView = (EGGoogleMapView) view;
        return new GoogleMapViewBinding(eGGoogleMapView, eGGoogleMapView);
    }

    @NonNull
    public static GoogleMapViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static GoogleMapViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9764R.layout.google_map_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public EGGoogleMapView getRoot() {
        return this.rootView;
    }
}
