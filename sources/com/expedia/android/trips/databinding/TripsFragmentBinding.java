package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.trips.C9867R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TripsFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final AppBarLayout appBar;

    @NonNull
    public final ComposeView centerFullWidthFab;

    @NonNull
    public final ComposeView composeToolbarContainer;

    @NonNull
    public final CoordinatorLayout content;

    @NonNull
    public final EgErrorViewBinding errorLayout;

    @NonNull
    public final UDSFloatingLoader loadingIndicator;

    @NonNull
    public final ComposeView offlineDialog;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    public final FloatingActionButton rightCircleFab;

    @NonNull
    private final CoordinatorLayout rootView;

    @NonNull
    public final ComposeView shareBannerContainer;

    @NonNull
    public final EgSkeletonViewBinding skeleton;

    @NonNull
    public final SwipeRefreshLayout swipeRefreshLayout;

    @NonNull
    public final UDSToolbar toolbar;

    private TripsFragmentBinding(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull ComposeView composeView, @NonNull ComposeView composeView2, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull EgErrorViewBinding egErrorViewBinding, @NonNull UDSFloatingLoader uDSFloatingLoader, @NonNull ComposeView composeView3, @NonNull RecyclerView recyclerView, @NonNull FloatingActionButton floatingActionButton, @NonNull ComposeView composeView4, @NonNull EgSkeletonViewBinding egSkeletonViewBinding, @NonNull SwipeRefreshLayout swipeRefreshLayout, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = coordinatorLayout;
        this.appBar = appBarLayout;
        this.centerFullWidthFab = composeView;
        this.composeToolbarContainer = composeView2;
        this.content = coordinatorLayout2;
        this.errorLayout = egErrorViewBinding;
        this.loadingIndicator = uDSFloatingLoader;
        this.offlineDialog = composeView3;
        this.recyclerView = recyclerView;
        this.rightCircleFab = floatingActionButton;
        this.shareBannerContainer = composeView4;
        this.skeleton = egSkeletonViewBinding;
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.toolbar = uDSToolbar;
    }

    @NonNull
    public static TripsFragmentBinding bind(@NonNull View view) {
        View viewM86554a;
        View viewM86554a2;
        int i14 = C9867R.id.app_bar;
        AppBarLayout appBarLayout = (AppBarLayout) C29071b.m86554a(view, i14);
        if (appBarLayout != null) {
            i14 = C9867R.id.center_full_width_fab;
            ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
            if (composeView != null) {
                i14 = C9867R.id.compose_toolbar_container;
                ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView2 != null) {
                    i14 = C9867R.id.content;
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) C29071b.m86554a(view, i14);
                    if (coordinatorLayout != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9867R.id.errorLayout))) != null) {
                        EgErrorViewBinding egErrorViewBindingBind = EgErrorViewBinding.bind(viewM86554a);
                        i14 = C9867R.id.loading_indicator;
                        UDSFloatingLoader uDSFloatingLoader = (UDSFloatingLoader) C29071b.m86554a(view, i14);
                        if (uDSFloatingLoader != null) {
                            i14 = C9867R.id.offline_dialog;
                            ComposeView composeView3 = (ComposeView) C29071b.m86554a(view, i14);
                            if (composeView3 != null) {
                                i14 = C9867R.id.recyclerView;
                                RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
                                if (recyclerView != null) {
                                    i14 = C9867R.id.right_circle_fab;
                                    FloatingActionButton floatingActionButton = (FloatingActionButton) C29071b.m86554a(view, i14);
                                    if (floatingActionButton != null) {
                                        i14 = C9867R.id.share_banner_container;
                                        ComposeView composeView4 = (ComposeView) C29071b.m86554a(view, i14);
                                        if (composeView4 != null && (viewM86554a2 = C29071b.m86554a(view, (i14 = C9867R.id.skeleton))) != null) {
                                            EgSkeletonViewBinding egSkeletonViewBindingBind = EgSkeletonViewBinding.bind(viewM86554a2);
                                            i14 = C9867R.id.swipe_refresh_layout;
                                            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) C29071b.m86554a(view, i14);
                                            if (swipeRefreshLayout != null) {
                                                i14 = C9867R.id.toolbar;
                                                UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                                                if (uDSToolbar != null) {
                                                    return new TripsFragmentBinding((CoordinatorLayout) view, appBarLayout, composeView, composeView2, coordinatorLayout, egErrorViewBindingBind, uDSFloatingLoader, composeView3, recyclerView, floatingActionButton, composeView4, egSkeletonViewBindingBind, swipeRefreshLayout, uDSToolbar);
                                                }
                                            }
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
    public static TripsFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripsFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.trips_fragment, viewGroup, false);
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
