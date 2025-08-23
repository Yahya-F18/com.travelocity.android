package com.expedia.flights.results.priceInsights.dagger;

import com.expedia.flights.results.dagger.FlightsResultScope;
import com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightsComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/flights/results/priceInsights/dagger/PriceInsightsComponent;", "", "inject", "", "priceInsightsFragment", "Lcom/expedia/flights/results/priceInsights/presentation/view/PriceInsightsSummaryFragment;", "Factory", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@FlightsResultScope
/* loaded from: classes5.dex */
public interface PriceInsightsComponent {

    /* compiled from: PriceInsightsComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/flights/results/priceInsights/dagger/PriceInsightsComponent$Factory;", "", "create", "Lcom/expedia/flights/results/priceInsights/dagger/PriceInsightsComponent;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        PriceInsightsComponent create();
    }

    void inject(@NotNull PriceInsightsSummaryFragment priceInsightsFragment);
}
