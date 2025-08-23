package com.expedia.flights.flightsInfoSite.data;

import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p649up.FlightsInfoSiteLoadingQuery;
import p649up.FlightsInfoSiteMessagingCardQuery;

/* compiled from: FlightsInfoSiteRepository.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteRepository;", "", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInputProvider;", Navigation.CAR_SEARCH_PARAMS, "Lma/e;", "Lup/a$b;", "fetchLoadingData", "(Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInputProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lup/b$f;", "fetchMessagingCardData", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsInfoSiteRepository {
    Object fetchLoadingData(@NotNull FlightsInfoSiteQueryInputProvider flightsInfoSiteQueryInputProvider, @NotNull Continuation<? super C46469e<FlightsInfoSiteLoadingQuery.Data>> continuation);

    Object fetchMessagingCardData(@NotNull FlightsInfoSiteQueryInputProvider flightsInfoSiteQueryInputProvider, @NotNull Continuation<? super C46469e<FlightsInfoSiteMessagingCardQuery.Data>> continuation);
}
