package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.fragment.app.FragmentContainerView;
import com.expedia.android.trips.C9867R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TripsMultiPaneFragmentBinding implements InterfaceC29070a {
    public final ComposeView detailContainer;

    @NonNull
    public final FragmentContainerView navHostFragmentContentMain;

    @NonNull
    private final View rootView;

    @NonNull
    public final View tripsContainer;

    private TripsMultiPaneFragmentBinding(@NonNull View view, ComposeView composeView, @NonNull FragmentContainerView fragmentContainerView, @NonNull View view2) {
        this.rootView = view;
        this.detailContainer = composeView;
        this.navHostFragmentContentMain = fragmentContainerView;
        this.tripsContainer = view2;
    }

    @NonNull
    public static TripsMultiPaneFragmentBinding bind(@NonNull View view) {
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, C9867R.id.detail_container);
        int i14 = C9867R.id.nav_host_fragment_content_main;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) C29071b.m86554a(view, i14);
        if (fragmentContainerView != null) {
            return new TripsMultiPaneFragmentBinding(view, composeView, fragmentContainerView, view);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TripsMultiPaneFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }

    @NonNull
    public static TripsMultiPaneFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.trips_multi_pane_fragment, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
