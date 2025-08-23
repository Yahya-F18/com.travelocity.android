package com.expedia.cars.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.cars.C13193R;
import com.expedia.cars.components.CarMapView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class MapCarNativeBinding implements InterfaceC29070a {

    @NonNull
    public final CarMapView carMap;

    @NonNull
    private final ConstraintLayout rootView;

    private MapCarNativeBinding(@NonNull ConstraintLayout constraintLayout, @NonNull CarMapView carMapView) {
        this.rootView = constraintLayout;
        this.carMap = carMapView;
    }

    @NonNull
    public static MapCarNativeBinding bind(@NonNull View view) {
        int i14 = C13193R.id.car_map;
        CarMapView carMapView = (CarMapView) C29071b.m86554a(view, i14);
        if (carMapView != null) {
            return new MapCarNativeBinding((ConstraintLayout) view, carMapView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static MapCarNativeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MapCarNativeBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C13193R.layout.map_car_native, viewGroup, false);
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
