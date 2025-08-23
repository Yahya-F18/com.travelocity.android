package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.trips.C9867R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TripsDrawerBinding implements InterfaceC29070a {

    @NonNull
    public final EgErrorViewBinding errorLayout;

    @NonNull
    public final UDSFloatingLoader loadingIndicator;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    private final CoordinatorLayout rootView;

    @NonNull
    public final UDSToolbar toolbar;

    @NonNull
    public final LinearLayout tripsDrawerContainer;

    @NonNull
    public final ConstraintLayout tripsDrawerHeader;

    @NonNull
    public final ConstraintLayout tripsDrawerHeaderLeft;

    @NonNull
    public final TextView tripsDrawerHeaderPrimaryText;

    @NonNull
    public final TextView tripsDrawerHeaderSecondaryText;

    @NonNull
    public final CoordinatorLayout tripsDrawerMain;

    private TripsDrawerBinding(@NonNull CoordinatorLayout coordinatorLayout, @NonNull EgErrorViewBinding egErrorViewBinding, @NonNull UDSFloatingLoader uDSFloatingLoader, @NonNull RecyclerView recyclerView, @NonNull UDSToolbar uDSToolbar, @NonNull LinearLayout linearLayout, @NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull CoordinatorLayout coordinatorLayout2) {
        this.rootView = coordinatorLayout;
        this.errorLayout = egErrorViewBinding;
        this.loadingIndicator = uDSFloatingLoader;
        this.recyclerView = recyclerView;
        this.toolbar = uDSToolbar;
        this.tripsDrawerContainer = linearLayout;
        this.tripsDrawerHeader = constraintLayout;
        this.tripsDrawerHeaderLeft = constraintLayout2;
        this.tripsDrawerHeaderPrimaryText = textView;
        this.tripsDrawerHeaderSecondaryText = textView2;
        this.tripsDrawerMain = coordinatorLayout2;
    }

    @NonNull
    public static TripsDrawerBinding bind(@NonNull View view) {
        int i14 = C9867R.id.errorLayout;
        View viewM86554a = C29071b.m86554a(view, i14);
        if (viewM86554a != null) {
            EgErrorViewBinding egErrorViewBindingBind = EgErrorViewBinding.bind(viewM86554a);
            i14 = C9867R.id.loading_indicator;
            UDSFloatingLoader uDSFloatingLoader = (UDSFloatingLoader) C29071b.m86554a(view, i14);
            if (uDSFloatingLoader != null) {
                i14 = C9867R.id.recyclerView;
                RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
                if (recyclerView != null) {
                    i14 = C9867R.id.toolbar;
                    UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                    if (uDSToolbar != null) {
                        i14 = C9867R.id.trips_drawer_container;
                        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                        if (linearLayout != null) {
                            i14 = C9867R.id.trips_drawer_header;
                            ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
                            if (constraintLayout != null) {
                                i14 = C9867R.id.trips_drawer_header_left;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) C29071b.m86554a(view, i14);
                                if (constraintLayout2 != null) {
                                    i14 = C9867R.id.trips_drawer_header_primary_text;
                                    TextView textView = (TextView) C29071b.m86554a(view, i14);
                                    if (textView != null) {
                                        i14 = C9867R.id.trips_drawer_header_secondary_text;
                                        TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                                        if (textView2 != null) {
                                            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                                            return new TripsDrawerBinding(coordinatorLayout, egErrorViewBindingBind, uDSFloatingLoader, recyclerView, uDSToolbar, linearLayout, constraintLayout, constraintLayout2, textView, textView2, coordinatorLayout);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TripsDrawerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripsDrawerBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.trips_drawer, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
