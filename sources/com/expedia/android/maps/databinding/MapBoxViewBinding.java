package com.expedia.android.maps.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.maps.C9764R;
import com.expedia.android.maps.mapbox.EGMapBoxView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class MapBoxViewBinding implements InterfaceC29070a {

    @NonNull
    public final EGMapBoxView mapboxMapView;

    @NonNull
    private final EGMapBoxView rootView;

    private MapBoxViewBinding(@NonNull EGMapBoxView eGMapBoxView, @NonNull EGMapBoxView eGMapBoxView2) {
        this.rootView = eGMapBoxView;
        this.mapboxMapView = eGMapBoxView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static MapBoxViewBinding bind(@NonNull View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        EGMapBoxView eGMapBoxView = (EGMapBoxView) view;
        return new MapBoxViewBinding(eGMapBoxView, eGMapBoxView);
    }

    @NonNull
    public static MapBoxViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MapBoxViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9764R.layout.map_box_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public EGMapBoxView getRoot() {
        return this.rootView;
    }
}
