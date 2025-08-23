package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.trips.C9867R;
import com.google.android.material.appbar.AppBarLayout;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class LegacyTripsNavBarFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final AppBarLayout appBar;

    @NonNull
    public final ComposeView composeToolbarContainer;

    @NonNull
    private final AppBarLayout rootView;

    @NonNull
    public final UDSToolbar toolbar;

    private LegacyTripsNavBarFragmentBinding(@NonNull AppBarLayout appBarLayout, @NonNull AppBarLayout appBarLayout2, @NonNull ComposeView composeView, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = appBarLayout;
        this.appBar = appBarLayout2;
        this.composeToolbarContainer = composeView;
        this.toolbar = uDSToolbar;
    }

    @NonNull
    public static LegacyTripsNavBarFragmentBinding bind(@NonNull View view) {
        AppBarLayout appBarLayout = (AppBarLayout) view;
        int i14 = C9867R.id.compose_toolbar_container;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            i14 = C9867R.id.toolbar;
            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
            if (uDSToolbar != null) {
                return new LegacyTripsNavBarFragmentBinding(appBarLayout, appBarLayout, composeView, uDSToolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LegacyTripsNavBarFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LegacyTripsNavBarFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.legacy_trips_nav_bar_fragment, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public AppBarLayout getRoot() {
        return this.rootView;
    }
}
