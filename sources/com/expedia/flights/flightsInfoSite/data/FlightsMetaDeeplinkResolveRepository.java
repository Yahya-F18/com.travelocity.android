package com.expedia.flights.flightsInfoSite.data;

import aw3.InterfaceC5604i;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p573rf.FlightsDetailsJourneySearchCriteriaQuery;

/* compiled from: FlightsMetaDeeplinkResolveRepository.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/data/FlightsMetaDeeplinkResolveRepository;", "", "", "journeyContinuationId", "Law3/i;", "Lma/e;", "Lrf/e$c;", "fetchFlightsMetaDeeplinkData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsMetaDeeplinkResolveRepository {
    Object fetchFlightsMetaDeeplinkData(@NotNull String str, @NotNull Continuation<? super InterfaceC5604i<C46469e<FlightsDetailsJourneySearchCriteriaQuery.Data>>> continuation);
}
