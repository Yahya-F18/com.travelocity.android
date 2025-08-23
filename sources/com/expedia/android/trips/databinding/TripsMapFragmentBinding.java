package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.trips.C9867R;
import com.google.android.gms.maps.MapView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TripsMapFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final TripsMapHeaderBinding egtripsMapHeaderLayout;

    @NonNull
    public final MapView mapView;

    @NonNull
    private final ConstraintLayout rootView;

    private TripsMapFragmentBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TripsMapHeaderBinding tripsMapHeaderBinding, @NonNull MapView mapView) {
        this.rootView = constraintLayout;
        this.egtripsMapHeaderLayout = tripsMapHeaderBinding;
        this.mapView = mapView;
    }

    @NonNull
    public static TripsMapFragmentBinding bind(@NonNull View view) {
        int i14 = C9867R.id.egtrips_map_header_layout;
        View viewM86554a = C29071b.m86554a(view, i14);
        if (viewM86554a != null) {
            TripsMapHeaderBinding tripsMapHeaderBindingBind = TripsMapHeaderBinding.bind(viewM86554a);
            int i15 = C9867R.id.mapView;
            MapView mapView = (MapView) C29071b.m86554a(view, i15);
            if (mapView != null) {
                return new TripsMapFragmentBinding((ConstraintLayout) view, tripsMapHeaderBindingBind, mapView);
            }
            i14 = i15;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TripsMapFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripsMapFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.trips_map_fragment, viewGroup, false);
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
