package com.expedia.flights.search;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p573rf.FlightsDetailsJourneySearchCriteriaQuery;
import ws3.AbstractC80849q;

/* compiled from: FlightsJourneyContinuationIdGraphqlRepo.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/flights/search/IFlightsJourneyContinuationIdGraphqlRepo;", "", "", "journeyContinuationId", "Lws3/q;", "", "Lrf/e$e;", "getFlightsSelectedJourneyDetails", "(Ljava/lang/String;)Lws3/q;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface IFlightsJourneyContinuationIdGraphqlRepo {
    @NotNull
    AbstractC80849q<List<FlightsDetailsJourneySearchCriteriaQuery.FlightsSelectedJourneyDetail>> getFlightsSelectedJourneyDetails(@NotNull String journeyContinuationId);
}
