package com.expedia.flights.results.flexSearch.dagger;

import com.expedia.flights.results.dagger.FlightsResultScope;
import com.expedia.flights.results.flexSearch.presentation.view.FlightsFlexSearchFragment;
import com.expedia.flights.results.flexSearch.tracking.FlexSearchTrackingImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlexSearchComponent.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/dagger/FlexSearchComponent;", "", "inject", "", "flexSearchFragment", "Lcom/expedia/flights/results/flexSearch/presentation/view/FlightsFlexSearchFragment;", "flexSearTrackingFactory", "Lcom/expedia/flights/results/flexSearch/tracking/FlexSearchTrackingImpl$Factory;", "Builder", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@FlightsResultScope
/* loaded from: classes5.dex */
public interface FlexSearchComponent {

    /* compiled from: FlexSearchComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/dagger/FlexSearchComponent$Builder;", "", "build", "Lcom/expedia/flights/results/flexSearch/dagger/FlexSearchComponent;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Builder {
        @NotNull
        FlexSearchComponent build();
    }

    @NotNull
    FlexSearchTrackingImpl.Factory flexSearTrackingFactory();

    void inject(@NotNull FlightsFlexSearchFragment flexSearchFragment);
}
