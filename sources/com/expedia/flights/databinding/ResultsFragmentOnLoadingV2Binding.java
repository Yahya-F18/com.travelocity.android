package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.flights.C14424R;
import com.expedia.flights.results.FlightsResultBottomSheet;
import com.google.android.material.appbar.AppBarLayout;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class ResultsFragmentOnLoadingV2Binding implements InterfaceC29070a {

    @NonNull
    public final LottieAnimationView airplaneAnimation;

    @NonNull
    public final AppBarLayout appBarLayout;

    @NonNull
    public final ComposeView detailsAndFaresDialogComposeView;

    @NonNull
    public final FrameLayout flightsFlexFragmentContainer;

    @NonNull
    public final FlightsResultBottomSheet flightsSheetPlaceholder;

    @NonNull
    public final CoordinatorLayout footer;

    @NonNull
    public final UDSFloatingLoader hotelDetailsFloatingLoader;

    @NonNull
    public final ComposeView interstitialAdView;

    @NonNull
    public final ComposeView loadingScreen;

    @NonNull
    public final TextView originDestination;

    @NonNull
    public final UDSLoader progressBar;

    @NonNull
    public final RecyclerView resultRecyclerView;

    @NonNull
    public final ConstraintLayout resultsContainer;

    @NonNull
    public final ConstraintLayout resultsLoadingFragment;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView searchingFlights;

    @NonNull
    public final ComposeView snackbarView;

    @NonNull
    public final UDSButton sortAndFilterButton;

    @NonNull
    public final FrameLayout stickyQuickFiltersContainer;

    @NonNull
    public final UDSToolbar udsToolbar;

    private ResultsFragmentOnLoadingV2Binding(@NonNull ConstraintLayout constraintLayout, @NonNull LottieAnimationView lottieAnimationView, @NonNull AppBarLayout appBarLayout, @NonNull ComposeView composeView, @NonNull FrameLayout frameLayout, @NonNull FlightsResultBottomSheet flightsResultBottomSheet, @NonNull CoordinatorLayout coordinatorLayout, @NonNull UDSFloatingLoader uDSFloatingLoader, @NonNull ComposeView composeView2, @NonNull ComposeView composeView3, @NonNull TextView textView, @NonNull UDSLoader uDSLoader, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView2, @NonNull ComposeView composeView4, @NonNull UDSButton uDSButton, @NonNull FrameLayout frameLayout2, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = constraintLayout;
        this.airplaneAnimation = lottieAnimationView;
        this.appBarLayout = appBarLayout;
        this.detailsAndFaresDialogComposeView = composeView;
        this.flightsFlexFragmentContainer = frameLayout;
        this.flightsSheetPlaceholder = flightsResultBottomSheet;
        this.footer = coordinatorLayout;
        this.hotelDetailsFloatingLoader = uDSFloatingLoader;
        this.interstitialAdView = composeView2;
        this.loadingScreen = composeView3;
        this.originDestination = textView;
        this.progressBar = uDSLoader;
        this.resultRecyclerView = recyclerView;
        this.resultsContainer = constraintLayout2;
        this.resultsLoadingFragment = constraintLayout3;
        this.searchingFlights = textView2;
        this.snackbarView = composeView4;
        this.sortAndFilterButton = uDSButton;
        this.stickyQuickFiltersContainer = frameLayout2;
        this.udsToolbar = uDSToolbar;
    }

    @NonNull
    public static ResultsFragmentOnLoadingV2Binding bind(@NonNull View view) {
        int i14 = C14424R.id.airplane_animation;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) C29071b.m86554a(view, i14);
        if (lottieAnimationView != null) {
            i14 = C14424R.id.app_bar_layout;
            AppBarLayout appBarLayout = (AppBarLayout) C29071b.m86554a(view, i14);
            if (appBarLayout != null) {
                i14 = C14424R.id.details_and_fares_dialog_compose_view;
                ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView != null) {
                    i14 = C14424R.id.flights_flex_fragment_container;
                    FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
                    if (frameLayout != null) {
                        i14 = C14424R.id.flights_sheet_placeholder;
                        FlightsResultBottomSheet flightsResultBottomSheet = (FlightsResultBottomSheet) C29071b.m86554a(view, i14);
                        if (flightsResultBottomSheet != null) {
                            i14 = C14424R.id.footer;
                            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) C29071b.m86554a(view, i14);
                            if (coordinatorLayout != null) {
                                i14 = C14424R.id.hotelDetailsFloatingLoader;
                                UDSFloatingLoader uDSFloatingLoader = (UDSFloatingLoader) C29071b.m86554a(view, i14);
                                if (uDSFloatingLoader != null) {
                                    i14 = C14424R.id.interstitial_ad_view;
                                    ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                                    if (composeView2 != null) {
                                        i14 = C14424R.id.loading_screen;
                                        ComposeView composeView3 = (ComposeView) C29071b.m86554a(view, i14);
                                        if (composeView3 != null) {
                                            i14 = C14424R.id.origin_destination;
                                            TextView textView = (TextView) C29071b.m86554a(view, i14);
                                            if (textView != null) {
                                                i14 = C14424R.id.progress_bar;
                                                UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
                                                if (uDSLoader != null) {
                                                    i14 = C14424R.id.result_recycler_view;
                                                    RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
                                                    if (recyclerView != null) {
                                                        i14 = C14424R.id.results_container;
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
                                                        if (constraintLayout != null) {
                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                                                            i14 = C14424R.id.searching_flights;
                                                            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                                                            if (textView2 != null) {
                                                                i14 = C14424R.id.snackbar_view;
                                                                ComposeView composeView4 = (ComposeView) C29071b.m86554a(view, i14);
                                                                if (composeView4 != null) {
                                                                    i14 = C14424R.id.sort_and_filter_button;
                                                                    UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                                                                    if (uDSButton != null) {
                                                                        i14 = C14424R.id.stickyQuickFiltersContainer;
                                                                        FrameLayout frameLayout2 = (FrameLayout) C29071b.m86554a(view, i14);
                                                                        if (frameLayout2 != null) {
                                                                            i14 = C14424R.id.uds_toolbar;
                                                                            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                                                                            if (uDSToolbar != null) {
                                                                                return new ResultsFragmentOnLoadingV2Binding(constraintLayout2, lottieAnimationView, appBarLayout, composeView, frameLayout, flightsResultBottomSheet, coordinatorLayout, uDSFloatingLoader, composeView2, composeView3, textView, uDSLoader, recyclerView, constraintLayout, constraintLayout2, textView2, composeView4, uDSButton, frameLayout2, uDSToolbar);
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
    public static ResultsFragmentOnLoadingV2Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ResultsFragmentOnLoadingV2Binding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.results_fragment_on_loading_v2, viewGroup, false);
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
