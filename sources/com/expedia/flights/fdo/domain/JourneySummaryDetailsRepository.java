package com.expedia.flights.fdo.domain;

import aw3.InterfaceC5604i;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import q32.AbstractC61916c;

/* compiled from: JourneySummaryDetailsRepository.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/fdo/domain/JourneySummaryDetailsRepository;", "", "Lcom/expedia/flights/fdo/domain/FlightsDetailQueryParams;", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "Lq32/c;", "getFlightDetails", "(Lcom/expedia/flights/fdo/domain/FlightsDetailQueryParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface JourneySummaryDetailsRepository {
    Object getFlightDetails(@NotNull FlightsDetailQueryParams flightsDetailQueryParams, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC61916c>> continuation);
}
