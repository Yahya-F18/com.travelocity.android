package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.trips.C9867R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class LegacyTripsFabFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final FloatingActionButton legacyTripsFab;

    @NonNull
    private final ConstraintLayout rootView;

    private LegacyTripsFabFragmentBinding(@NonNull ConstraintLayout constraintLayout, @NonNull FloatingActionButton floatingActionButton) {
        this.rootView = constraintLayout;
        this.legacyTripsFab = floatingActionButton;
    }

    @NonNull
    public static LegacyTripsFabFragmentBinding bind(@NonNull View view) {
        int i14 = C9867R.id.legacy_trips_fab;
        FloatingActionButton floatingActionButton = (FloatingActionButton) C29071b.m86554a(view, i14);
        if (floatingActionButton != null) {
            return new LegacyTripsFabFragmentBinding((ConstraintLayout) view, floatingActionButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LegacyTripsFabFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LegacyTripsFabFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.legacy_trips_fab_fragment, viewGroup, false);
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
