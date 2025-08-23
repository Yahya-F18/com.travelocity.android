package com.expedia.flights.sortAndFilter.dagger;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTrackingImpl;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.NoOpFilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.NoOpFilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.flights.shared.navigation.LegProvider;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expedia.flights.shared.tracking.ResultsExtensionProviderImpl;
import com.expedia.flights.sortAndFilter.sharedui.FlightsSortAndFilterSharedUIManager;
import com.expedia.flights.sortAndFilter.tracking.FlightsSortAndFilterTrackingProvider;
import com.expedia.flights.sortAndFilter.tracking.FlightsSortAndFilterTrackingProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSortAndFilterModule.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0006J-\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\b\u0011J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0001¢\u0006\u0002\b\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001eH\u0007J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020#H\u0007¨\u0006$"}, m122960d2 = {"Lcom/expedia/flights/sortAndFilter/dagger/FlightsSortAndFilterModule;", "", "<init>", "()V", "provideFlightsSortAndFilterViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "provideFlightsSortAndFilterViewModel$flights_release", "provideFlightsSortAndFilterTracker", "Lcom/expedia/flights/sortAndFilter/tracking/FlightsSortAndFilterTrackingProvider;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "identityProviderImpl", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "extensionProvider", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "provideFlightsSortAndFilterTracker$flights_release", "provideFlightsSortAndFilterSharedUIViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "manager", "Lcom/expedia/flights/sortAndFilter/sharedui/FlightsSortAndFilterSharedUIManager;", "provideFlightsSortAndFilterSharedUIViewModel$flights_release", "provideFilterSearchSuggestionViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "provideExtensionProvider", "impl", "Lcom/expedia/flights/shared/tracking/ResultsExtensionProviderImpl;", "provideFlightsStepIndicatorTracking", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTrackingImpl;", "providePageIdentity", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "pageIdentityProvider", "legProvider", "Lcom/expedia/flights/shared/navigation/LegProvider;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsSortAndFilterModule {
    public static final int $stable = 0;

    @FlightsSortAndFilterScope
    @NotNull
    public final ExtensionProvider provideExtensionProvider(@NotNull ResultsExtensionProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsSortAndFilterScope
    @NotNull
    public final FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel() {
        return new NoOpFilterSearchSuggestionViewModel();
    }

    @FlightsSortAndFilterScope
    @NotNull
    public final SortAndFilterSharedUIViewModel provideFlightsSortAndFilterSharedUIViewModel$flights_release(@NotNull FlightsSortAndFilterSharedUIManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return manager;
    }

    @FlightsSortAndFilterScope
    @NotNull
    public final FlightsSortAndFilterTrackingProvider provideFlightsSortAndFilterTracker$flights_release(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull FlightsPageIdentityProvider identityProviderImpl, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(identityProviderImpl, "identityProviderImpl");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        return new FlightsSortAndFilterTrackingProviderImpl(uisPrimeTracking, identityProviderImpl, parentViewProvider, extensionProvider);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @FlightsSortAndFilterScope
    @NotNull
    public final FilterViewModel provideFlightsSortAndFilterViewModel$flights_release() {
        return new NoOpFilterViewModel(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @FlightsSortAndFilterScope
    @NotNull
    public final StepIndicatorTracking provideFlightsStepIndicatorTracking(@NotNull StepIndicatorTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsSortAndFilterScope
    @NotNull
    public final UISPrimeData.PageIdentity providePageIdentity(@NotNull FlightsPageIdentityProvider pageIdentityProvider, @NotNull LegProvider legProvider) {
        Intrinsics.checkNotNullParameter(pageIdentityProvider, "pageIdentityProvider");
        Intrinsics.checkNotNullParameter(legProvider, "legProvider");
        return pageIdentityProvider.getResultsPageIdentity(legProvider.getLegNumber());
    }
}
