package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.trips.C9867R;
import com.expediagroup.egds.components.core.views.EGDSButton;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;
import y23.C84741b;

/* loaded from: classes3.dex */
public final class TripsMapHeaderBinding implements InterfaceC29070a {

    @NonNull
    public final EGDSButton egSecondaryButton;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final C84741b tripsMapHeaderNav;

    private TripsMapHeaderBinding(@NonNull ConstraintLayout constraintLayout, @NonNull EGDSButton eGDSButton, @NonNull C84741b c84741b) {
        this.rootView = constraintLayout;
        this.egSecondaryButton = eGDSButton;
        this.tripsMapHeaderNav = c84741b;
    }

    @NonNull
    public static TripsMapHeaderBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C9867R.id.eg_secondary_button;
        EGDSButton eGDSButton = (EGDSButton) C29071b.m86554a(view, i14);
        if (eGDSButton == null || (viewM86554a = C29071b.m86554a(view, (i14 = C9867R.id.trips_map_header_nav))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
        }
        return new TripsMapHeaderBinding((ConstraintLayout) view, eGDSButton, C84741b.m266769a(viewM86554a));
    }

    @NonNull
    public static TripsMapHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripsMapHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.trips_map_header, viewGroup, false);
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
