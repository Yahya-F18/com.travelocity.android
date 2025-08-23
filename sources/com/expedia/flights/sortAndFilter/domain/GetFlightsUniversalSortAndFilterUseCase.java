package com.expedia.flights.sortAndFilter.domain;

import com.expedia.flights.shared.FlightsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsTravelerDetailsInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;

/* compiled from: GetFlightsUniversalSortAndFilterUseCase.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J^\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\bH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/flights/sortAndFilter/domain/GetFlightsUniversalSortAndFilterUseCase;", "", "Lcom/expedia/flights/sortAndFilter/domain/FlightsUniversalSortAndFilterRepository;", "flightsUniversalSortAndFilterRepository", "<init>", "(Lcom/expedia/flights/sortAndFilter/domain/FlightsUniversalSortAndFilterRepository;)V", "Lmd0/u40;", "context", "", "Lmd0/j51;", "journeyCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/ge3;", "shoppingSearchCriteria", "", "pageHeaderValue", "Lmd0/o91;", "flightsSearchContextInput", "Lmd0/qd1;", "travelerDetailsInput", "Lzj/cb;", "execute", "(Lmd0/u40;Ljava/util/List;Lmd0/db3;Lmd0/ge3;Ljava/lang/String;Lmd0/o91;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/flights/sortAndFilter/domain/FlightsUniversalSortAndFilterRepository;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GetFlightsUniversalSortAndFilterUseCase {
    public static final int $stable = 8;

    @NotNull
    private final FlightsUniversalSortAndFilterRepository flightsUniversalSortAndFilterRepository;

    public GetFlightsUniversalSortAndFilterUseCase(@NotNull FlightsUniversalSortAndFilterRepository flightsUniversalSortAndFilterRepository) {
        Intrinsics.checkNotNullParameter(flightsUniversalSortAndFilterRepository, "flightsUniversalSortAndFilterRepository");
        this.flightsUniversalSortAndFilterRepository = flightsUniversalSortAndFilterRepository;
    }

    public final Object execute(@NotNull ContextInput contextInput, @NotNull List<FlightsJourneyCriteriaInput> list, ShoppingContextInput shoppingContextInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, @NotNull String str, FlightsSearchContextInput flightsSearchContextInput, List<FlightsTravelerDetailsInput> list2, @NotNull Continuation<? super ShoppingSortAndFilters> continuation) {
        return this.flightsUniversalSortAndFilterRepository.getUniversalSortAndFilter(contextInput, list, shoppingContextInput, shoppingSearchCriteriaInput, str, flightsSearchContextInput, list2, continuation);
    }
}
