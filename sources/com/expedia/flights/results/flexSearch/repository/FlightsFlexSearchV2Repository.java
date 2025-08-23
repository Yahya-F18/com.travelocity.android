package com.expedia.flights.results.flexSearch.repository;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.flights.results.flexSearch.domain.datamodels.request.FlightsFlexSearchV2Request;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import p026ap.FlightsFlexibleDiscoverySearchQuery;

/* compiled from: FlightsFlexSearchV2Repository.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/repository/FlightsFlexSearchV2Repository;", "", "Lcom/expedia/flights/results/flexSearch/domain/datamodels/request/FlightsFlexSearchV2Request;", "requestParams", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lap/a$c;", "fetchFlexGridData", "(Lcom/expedia/flights/results/flexSearch/domain/datamodels/request/FlightsFlexSearchV2Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsFlexSearchV2Repository {
    Object fetchFlexGridData(@NotNull FlightsFlexSearchV2Request flightsFlexSearchV2Request, @NotNull Continuation<? super EGResult<FlightsFlexibleDiscoverySearchQuery.Data>> continuation);
}
