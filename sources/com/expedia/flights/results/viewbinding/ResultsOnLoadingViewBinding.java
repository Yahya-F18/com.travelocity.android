package com.expedia.flights.results.viewbinding;

import android.widget.FrameLayout;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.flights.results.FlightsResultBottomSheet;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResultsOnLoadingViewBinding.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0012\u0010\u001e\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001dR\u0012\u0010 \u001a\u00020!X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0012\u0010$\u001a\u00020%X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0012\u0010(\u001a\u00020)X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0012\u0010,\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0005R\u0014\u0010.\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0005R\u0012\u00100\u001a\u00020!X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010#R\u0012\u00102\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u001dR\u0012\u00104\u001a\u000205X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0012\u00108\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\rR\u0012\u0010:\u001a\u00020;X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006>"}, m122960d2 = {"Lcom/expedia/flights/results/viewbinding/ResultsOnLoadingViewBinding;", "", "root", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getRoot", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "airplaneAnimation", "Lcom/airbnb/lottie/LottieAnimationView;", "getAirplaneAnimation", "()Lcom/airbnb/lottie/LottieAnimationView;", "flightsFlexFragmentContainer", "Landroid/widget/FrameLayout;", "getFlightsFlexFragmentContainer", "()Landroid/widget/FrameLayout;", "flightsSheetPlaceholder", "Lcom/expedia/flights/results/FlightsResultBottomSheet;", "getFlightsSheetPlaceholder", "()Lcom/expedia/flights/results/FlightsResultBottomSheet;", "footer", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "getFooter", "()Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "hotelDetailsFloatingLoader", "Lcom/expedia/android/design/component/UDSFloatingLoader;", "getHotelDetailsFloatingLoader", "()Lcom/expedia/android/design/component/UDSFloatingLoader;", "interstitialAdView", "Landroidx/compose/ui/platform/ComposeView;", "getInterstitialAdView", "()Landroidx/compose/ui/platform/ComposeView;", "loadingScreen", "getLoadingScreen", "originDestination", "Lcom/eg/android/ui/components/TextView;", "getOriginDestination", "()Lcom/eg/android/ui/components/TextView;", "progressBar", "Lcom/expedia/android/design/component/UDSLoader;", "getProgressBar", "()Lcom/expedia/android/design/component/UDSLoader;", "resultRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getResultRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "resultsLoadingFragment", "getResultsLoadingFragment", "resultsContainer", "getResultsContainer", "searchingFlights", "getSearchingFlights", "snackbarView", "getSnackbarView", "sortAndFilterButton", "Lcom/expedia/android/design/component/UDSButton;", "getSortAndFilterButton", "()Lcom/expedia/android/design/component/UDSButton;", "stickyQuickFiltersContainer", "getStickyQuickFiltersContainer", "udsToolbar", "Lcom/expedia/android/design/component/UDSToolbar;", "getUdsToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ResultsOnLoadingViewBinding {
    @NotNull
    LottieAnimationView getAirplaneAnimation();

    @NotNull
    FrameLayout getFlightsFlexFragmentContainer();

    @NotNull
    FlightsResultBottomSheet getFlightsSheetPlaceholder();

    @NotNull
    CoordinatorLayout getFooter();

    @NotNull
    UDSFloatingLoader getHotelDetailsFloatingLoader();

    @NotNull
    ComposeView getInterstitialAdView();

    @NotNull
    ComposeView getLoadingScreen();

    @NotNull
    TextView getOriginDestination();

    @NotNull
    UDSLoader getProgressBar();

    @NotNull
    RecyclerView getResultRecyclerView();

    ConstraintLayout getResultsContainer();

    @NotNull
    ConstraintLayout getResultsLoadingFragment();

    @NotNull
    ConstraintLayout getRoot();

    @NotNull
    TextView getSearchingFlights();

    @NotNull
    ComposeView getSnackbarView();

    @NotNull
    UDSButton getSortAndFilterButton();

    @NotNull
    FrameLayout getStickyQuickFiltersContainer();

    @NotNull
    UDSToolbar getUdsToolbar();
}
