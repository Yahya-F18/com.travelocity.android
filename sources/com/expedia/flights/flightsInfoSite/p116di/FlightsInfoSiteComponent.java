package com.expedia.flights.flightsInfoSite.p116di;

import com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSiteComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/di/FlightsInfoSiteComponent;", "", "inject", "", "fragment", "Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteFragment;", "Builder", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsInfoSiteComponent {

    /* compiled from: FlightsInfoSiteComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/di/FlightsInfoSiteComponent$Builder;", "", "flightsInfoSiteModule", "module", "Lcom/expedia/flights/flightsInfoSite/di/FlightsInfoSiteModule;", "build", "Lcom/expedia/flights/flightsInfoSite/di/FlightsInfoSiteComponent;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Builder {
        @NotNull
        FlightsInfoSiteComponent build();

        @NotNull
        Builder flightsInfoSiteModule(@NotNull FlightsInfoSiteModule module);
    }

    void inject(@NotNull FlightsInfoSiteFragment fragment);
}
