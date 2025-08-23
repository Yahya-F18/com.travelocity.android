package com.expedia.flights.results.priceInsights.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.flights.results.priceInsights.presentation.viewmodel.PriceInsightsToggleViewModelImpl;
import com.expedia.flights.results.priceInsights.presentation.viewmodel.PriceInsightsViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightsViewModelModule.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/results/priceInsights/dagger/PriceInsightsViewModelModule;", "", "<init>", "()V", "Lcom/expedia/flights/results/priceInsights/presentation/viewmodel/PriceInsightsViewModel;", "view", "Landroidx/lifecycle/d1;", "bindPriceInsightsViewModel", "(Lcom/expedia/flights/results/priceInsights/presentation/viewmodel/PriceInsightsViewModel;)Landroidx/lifecycle/d1;", "Lcom/expedia/flights/results/priceInsights/presentation/viewmodel/PriceInsightsToggleViewModelImpl;", "bindPriceInsightsToggleViewModel", "(Lcom/expedia/flights/results/priceInsights/presentation/viewmodel/PriceInsightsToggleViewModelImpl;)Landroidx/lifecycle/d1;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class PriceInsightsViewModelModule {
    public static final int $stable = 0;

    @ViewModelKey(PriceInsightsToggleViewModelImpl.class)
    @NotNull
    public abstract AbstractC4086d1 bindPriceInsightsToggleViewModel(@NotNull PriceInsightsToggleViewModelImpl view);

    @ViewModelKey(PriceInsightsViewModel.class)
    @NotNull
    public abstract AbstractC4086d1 bindPriceInsightsViewModel(@NotNull PriceInsightsViewModel view);
}
