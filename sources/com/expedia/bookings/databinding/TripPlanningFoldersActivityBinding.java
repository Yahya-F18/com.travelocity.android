package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class TripPlanningFoldersActivityBinding implements InterfaceC29070a {

    @NonNull
    public final ErrorLayoutBinding errorLayout;

    @NonNull
    public final LoadingLayoutBinding loadingOverlay;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView tripPlanningFoldersRecyclerView;

    @NonNull
    public final UDSToolbar tripPlanningFoldersToolbar;

    @NonNull
    public final SwipeRefreshLayout tripPlanningSwipeRefreshLayout;

    private TripPlanningFoldersActivityBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ErrorLayoutBinding errorLayoutBinding, @NonNull LoadingLayoutBinding loadingLayoutBinding, @NonNull RecyclerView recyclerView, @NonNull UDSToolbar uDSToolbar, @NonNull SwipeRefreshLayout swipeRefreshLayout) {
        this.rootView = constraintLayout;
        this.errorLayout = errorLayoutBinding;
        this.loadingOverlay = loadingLayoutBinding;
        this.tripPlanningFoldersRecyclerView = recyclerView;
        this.tripPlanningFoldersToolbar = uDSToolbar;
        this.tripPlanningSwipeRefreshLayout = swipeRefreshLayout;
    }

    @NonNull
    public static TripPlanningFoldersActivityBinding bind(@NonNull View view) {
        int i14 = C9869R.id.error_layout;
        View viewM86554a = C29071b.m86554a(view, i14);
        if (viewM86554a != null) {
            ErrorLayoutBinding errorLayoutBindingBind = ErrorLayoutBinding.bind(viewM86554a);
            i14 = C9869R.id.loading_overlay;
            View viewM86554a2 = C29071b.m86554a(view, i14);
            if (viewM86554a2 != null) {
                LoadingLayoutBinding loadingLayoutBindingBind = LoadingLayoutBinding.bind(viewM86554a2);
                i14 = C9869R.id.trip_planning_folders_recycler_view;
                RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
                if (recyclerView != null) {
                    i14 = C9869R.id.trip_planning_folders_toolbar;
                    UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                    if (uDSToolbar != null) {
                        i14 = C9869R.id.trip_planning_swipe_refresh_layout;
                        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) C29071b.m86554a(view, i14);
                        if (swipeRefreshLayout != null) {
                            return new TripPlanningFoldersActivityBinding((ConstraintLayout) view, errorLayoutBindingBind, loadingLayoutBindingBind, recyclerView, uDSToolbar, swipeRefreshLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TripPlanningFoldersActivityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripPlanningFoldersActivityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.trip_planning_folders_activity, viewGroup, false);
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
