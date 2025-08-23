package com.expedia.flights.results.flexSearch.dagger;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.flights.results.dagger.FlightsResultScope;
import com.expedia.flights.results.flexSearch.domain.FlexSearchQueryProvider;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchQueryProviderImpl;
import com.expedia.flights.shared.tracking.ResultsExtensionProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p026ap.FlightsFlexibleDiscoverySearchQuery;

/* compiled from: FlexSearchModule.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/dagger/FlexSearchModule;", "", "<init>", "()V", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchQueryProviderImpl;", "flightsFlexSearchQueryProviderImpl", "Lcom/expedia/flights/results/flexSearch/domain/FlexSearchQueryProvider;", "Lap/a;", "provideFlexSearchQueryProvider", "(Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchQueryProviderImpl;)Lcom/expedia/flights/results/flexSearch/domain/FlexSearchQueryProvider;", "Lcom/expedia/flights/shared/tracking/ResultsExtensionProviderImpl;", "impl", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "provideExtensionProvider", "(Lcom/expedia/flights/shared/tracking/ResultsExtensionProviderImpl;)Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlexSearchModule {
    public static final int $stable = 0;

    @FlightsResultScope
    @NotNull
    public final ExtensionProvider provideExtensionProvider(@NotNull ResultsExtensionProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsResultScope
    @NotNull
    public final FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery> provideFlexSearchQueryProvider(@NotNull FlightsFlexSearchQueryProviderImpl flightsFlexSearchQueryProviderImpl) {
        Intrinsics.checkNotNullParameter(flightsFlexSearchQueryProviderImpl, "flightsFlexSearchQueryProviderImpl");
        return flightsFlexSearchQueryProviderImpl;
    }
}
