package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.flights.C14424R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class ResultsFragmentOnResultBinding implements InterfaceC29070a {

    @NonNull
    public final LottieAnimationView airplaneAnimation;

    @NonNull
    public final FrameLayout flightsFlexFragmentContainer;

    @NonNull
    public final CoordinatorLayout footer;

    @NonNull
    public final TextView originDestination;

    @NonNull
    public final UDSLoader progressBar;

    @NonNull
    public final RecyclerView resultRecyclerView;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView searchingFlights;

    @NonNull
    public final UDSButton sortAndFilterButton;

    @NonNull
    public final UDSToolbar udsToolbar;

    private ResultsFragmentOnResultBinding(@NonNull ConstraintLayout constraintLayout, @NonNull LottieAnimationView lottieAnimationView, @NonNull FrameLayout frameLayout, @NonNull CoordinatorLayout coordinatorLayout, @NonNull TextView textView, @NonNull UDSLoader uDSLoader, @NonNull RecyclerView recyclerView, @NonNull TextView textView2, @NonNull UDSButton uDSButton, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = constraintLayout;
        this.airplaneAnimation = lottieAnimationView;
        this.flightsFlexFragmentContainer = frameLayout;
        this.footer = coordinatorLayout;
        this.originDestination = textView;
        this.progressBar = uDSLoader;
        this.resultRecyclerView = recyclerView;
        this.searchingFlights = textView2;
        this.sortAndFilterButton = uDSButton;
        this.udsToolbar = uDSToolbar;
    }

    @NonNull
    public static ResultsFragmentOnResultBinding bind(@NonNull View view) {
        int i14 = C14424R.id.airplane_animation;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) C29071b.m86554a(view, i14);
        if (lottieAnimationView != null) {
            i14 = C14424R.id.flights_flex_fragment_container;
            FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
            if (frameLayout != null) {
                i14 = C14424R.id.footer;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) C29071b.m86554a(view, i14);
                if (coordinatorLayout != null) {
                    i14 = C14424R.id.origin_destination;
                    TextView textView = (TextView) C29071b.m86554a(view, i14);
                    if (textView != null) {
                        i14 = C14424R.id.progress_bar;
                        UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
                        if (uDSLoader != null) {
                            i14 = C14424R.id.result_recycler_view;
                            RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
                            if (recyclerView != null) {
                                i14 = C14424R.id.searching_flights;
                                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                                if (textView2 != null) {
                                    i14 = C14424R.id.sort_and_filter_button;
                                    UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                                    if (uDSButton != null) {
                                        i14 = C14424R.id.uds_toolbar;
                                        UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                                        if (uDSToolbar != null) {
                                            return new ResultsFragmentOnResultBinding((ConstraintLayout) view, lottieAnimationView, frameLayout, coordinatorLayout, textView, uDSLoader, recyclerView, textView2, uDSButton, uDSToolbar);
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
    public static ResultsFragmentOnResultBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ResultsFragmentOnResultBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.results_fragment_on_result, viewGroup, false);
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
