package com.expedia.flights.results.viewbinding.wrappers;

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
import com.expedia.flights.databinding.ResultsFragmentOnLoadingV2Binding;
import com.expedia.flights.results.FlightsResultBottomSheet;
import com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResultsFragmentOnLoadingWrapperBindingV2.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0014\u0010$\u001a\u00020%X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020)X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\tR\u0014\u00102\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\tR\u0014\u00104\u001a\u00020%X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010'R\u0014\u00106\u001a\u00020\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010!R\u0014\u00108\u001a\u000209X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0011R\u0014\u0010>\u001a\u00020?X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010A¨\u0006B"}, m122960d2 = {"Lcom/expedia/flights/results/viewbinding/wrappers/ResultsFragmentOnLoadingWrapperBindingV2;", "Lcom/expedia/flights/results/viewbinding/ResultsOnLoadingViewBinding;", "binding", "Lcom/expedia/flights/databinding/ResultsFragmentOnLoadingV2Binding;", "<init>", "(Lcom/expedia/flights/databinding/ResultsFragmentOnLoadingV2Binding;)V", "root", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getRoot", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "airplaneAnimation", "Lcom/airbnb/lottie/LottieAnimationView;", "getAirplaneAnimation", "()Lcom/airbnb/lottie/LottieAnimationView;", "flightsFlexFragmentContainer", "Landroid/widget/FrameLayout;", "getFlightsFlexFragmentContainer", "()Landroid/widget/FrameLayout;", "flightsSheetPlaceholder", "Lcom/expedia/flights/results/FlightsResultBottomSheet;", "getFlightsSheetPlaceholder", "()Lcom/expedia/flights/results/FlightsResultBottomSheet;", "footer", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "getFooter", "()Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "hotelDetailsFloatingLoader", "Lcom/expedia/android/design/component/UDSFloatingLoader;", "getHotelDetailsFloatingLoader", "()Lcom/expedia/android/design/component/UDSFloatingLoader;", "interstitialAdView", "Landroidx/compose/ui/platform/ComposeView;", "getInterstitialAdView", "()Landroidx/compose/ui/platform/ComposeView;", "loadingScreen", "getLoadingScreen", "originDestination", "Lcom/eg/android/ui/components/TextView;", "getOriginDestination", "()Lcom/eg/android/ui/components/TextView;", "progressBar", "Lcom/expedia/android/design/component/UDSLoader;", "getProgressBar", "()Lcom/expedia/android/design/component/UDSLoader;", "resultRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getResultRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "resultsLoadingFragment", "getResultsLoadingFragment", "resultsContainer", "getResultsContainer", "searchingFlights", "getSearchingFlights", "snackbarView", "getSnackbarView", "sortAndFilterButton", "Lcom/expedia/android/design/component/UDSButton;", "getSortAndFilterButton", "()Lcom/expedia/android/design/component/UDSButton;", "stickyQuickFiltersContainer", "getStickyQuickFiltersContainer", "udsToolbar", "Lcom/expedia/android/design/component/UDSToolbar;", "getUdsToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ResultsFragmentOnLoadingWrapperBindingV2 implements ResultsOnLoadingViewBinding {
    public static final int $stable = 8;

    @NotNull
    private final LottieAnimationView airplaneAnimation;

    @NotNull
    private final FrameLayout flightsFlexFragmentContainer;

    @NotNull
    private final FlightsResultBottomSheet flightsSheetPlaceholder;

    @NotNull
    private final CoordinatorLayout footer;

    @NotNull
    private final UDSFloatingLoader hotelDetailsFloatingLoader;

    @NotNull
    private final ComposeView interstitialAdView;

    @NotNull
    private final ComposeView loadingScreen;

    @NotNull
    private final TextView originDestination;

    @NotNull
    private final UDSLoader progressBar;

    @NotNull
    private final RecyclerView resultRecyclerView;

    @NotNull
    private final ConstraintLayout resultsContainer;

    @NotNull
    private final ConstraintLayout resultsLoadingFragment;

    @NotNull
    private final ConstraintLayout root;

    @NotNull
    private final TextView searchingFlights;

    @NotNull
    private final ComposeView snackbarView;

    @NotNull
    private final UDSButton sortAndFilterButton;

    @NotNull
    private final FrameLayout stickyQuickFiltersContainer;

    @NotNull
    private final UDSToolbar udsToolbar;

    public ResultsFragmentOnLoadingWrapperBindingV2(@NotNull ResultsFragmentOnLoadingV2Binding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        ConstraintLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.root = root;
        LottieAnimationView airplaneAnimation = binding.airplaneAnimation;
        Intrinsics.checkNotNullExpressionValue(airplaneAnimation, "airplaneAnimation");
        this.airplaneAnimation = airplaneAnimation;
        FrameLayout flightsFlexFragmentContainer = binding.flightsFlexFragmentContainer;
        Intrinsics.checkNotNullExpressionValue(flightsFlexFragmentContainer, "flightsFlexFragmentContainer");
        this.flightsFlexFragmentContainer = flightsFlexFragmentContainer;
        FlightsResultBottomSheet flightsSheetPlaceholder = binding.flightsSheetPlaceholder;
        Intrinsics.checkNotNullExpressionValue(flightsSheetPlaceholder, "flightsSheetPlaceholder");
        this.flightsSheetPlaceholder = flightsSheetPlaceholder;
        CoordinatorLayout footer = binding.footer;
        Intrinsics.checkNotNullExpressionValue(footer, "footer");
        this.footer = footer;
        UDSFloatingLoader hotelDetailsFloatingLoader = binding.hotelDetailsFloatingLoader;
        Intrinsics.checkNotNullExpressionValue(hotelDetailsFloatingLoader, "hotelDetailsFloatingLoader");
        this.hotelDetailsFloatingLoader = hotelDetailsFloatingLoader;
        ComposeView interstitialAdView = binding.interstitialAdView;
        Intrinsics.checkNotNullExpressionValue(interstitialAdView, "interstitialAdView");
        this.interstitialAdView = interstitialAdView;
        ComposeView loadingScreen = binding.loadingScreen;
        Intrinsics.checkNotNullExpressionValue(loadingScreen, "loadingScreen");
        this.loadingScreen = loadingScreen;
        TextView originDestination = binding.originDestination;
        Intrinsics.checkNotNullExpressionValue(originDestination, "originDestination");
        this.originDestination = originDestination;
        UDSLoader progressBar = binding.progressBar;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        this.progressBar = progressBar;
        RecyclerView resultRecyclerView = binding.resultRecyclerView;
        Intrinsics.checkNotNullExpressionValue(resultRecyclerView, "resultRecyclerView");
        this.resultRecyclerView = resultRecyclerView;
        ConstraintLayout resultsLoadingFragment = binding.resultsLoadingFragment;
        Intrinsics.checkNotNullExpressionValue(resultsLoadingFragment, "resultsLoadingFragment");
        this.resultsLoadingFragment = resultsLoadingFragment;
        ConstraintLayout resultsContainer = binding.resultsContainer;
        Intrinsics.checkNotNullExpressionValue(resultsContainer, "resultsContainer");
        this.resultsContainer = resultsContainer;
        TextView searchingFlights = binding.searchingFlights;
        Intrinsics.checkNotNullExpressionValue(searchingFlights, "searchingFlights");
        this.searchingFlights = searchingFlights;
        ComposeView snackbarView = binding.snackbarView;
        Intrinsics.checkNotNullExpressionValue(snackbarView, "snackbarView");
        this.snackbarView = snackbarView;
        UDSButton sortAndFilterButton = binding.sortAndFilterButton;
        Intrinsics.checkNotNullExpressionValue(sortAndFilterButton, "sortAndFilterButton");
        this.sortAndFilterButton = sortAndFilterButton;
        FrameLayout stickyQuickFiltersContainer = binding.stickyQuickFiltersContainer;
        Intrinsics.checkNotNullExpressionValue(stickyQuickFiltersContainer, "stickyQuickFiltersContainer");
        this.stickyQuickFiltersContainer = stickyQuickFiltersContainer;
        UDSToolbar udsToolbar = binding.udsToolbar;
        Intrinsics.checkNotNullExpressionValue(udsToolbar, "udsToolbar");
        this.udsToolbar = udsToolbar;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public LottieAnimationView getAirplaneAnimation() {
        return this.airplaneAnimation;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public FrameLayout getFlightsFlexFragmentContainer() {
        return this.flightsFlexFragmentContainer;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public FlightsResultBottomSheet getFlightsSheetPlaceholder() {
        return this.flightsSheetPlaceholder;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public CoordinatorLayout getFooter() {
        return this.footer;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public UDSFloatingLoader getHotelDetailsFloatingLoader() {
        return this.hotelDetailsFloatingLoader;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public ComposeView getInterstitialAdView() {
        return this.interstitialAdView;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public ComposeView getLoadingScreen() {
        return this.loadingScreen;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public TextView getOriginDestination() {
        return this.originDestination;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public UDSLoader getProgressBar() {
        return this.progressBar;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public RecyclerView getResultRecyclerView() {
        return this.resultRecyclerView;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public ConstraintLayout getResultsContainer() {
        return this.resultsContainer;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public ConstraintLayout getResultsLoadingFragment() {
        return this.resultsLoadingFragment;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public ConstraintLayout getRoot() {
        return this.root;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public TextView getSearchingFlights() {
        return this.searchingFlights;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public ComposeView getSnackbarView() {
        return this.snackbarView;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public UDSButton getSortAndFilterButton() {
        return this.sortAndFilterButton;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public FrameLayout getStickyQuickFiltersContainer() {
        return this.stickyQuickFiltersContainer;
    }

    @Override // com.expedia.flights.results.viewbinding.ResultsOnLoadingViewBinding
    @NotNull
    public UDSToolbar getUdsToolbar() {
        return this.udsToolbar;
    }
}
