package com.expedia.flights.fdo.domain;

import aw3.InterfaceC5604i;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import q32.AbstractC61916c;

/* compiled from: FlightDetailSideSheetRepository.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/fdo/domain/FlightDetailSideSheetRepository;", "", "Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;", "detailParams", "Law3/i;", "Lq32/c;", "fetchDetails", "(Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightDetailSideSheetRepository {
    Object fetchDetails(@NotNull FlightsDetailSearchParams flightsDetailSearchParams, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC61916c>> continuation);
}
