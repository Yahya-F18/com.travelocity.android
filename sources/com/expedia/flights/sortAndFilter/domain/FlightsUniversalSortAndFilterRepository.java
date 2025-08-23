package com.expedia.flights.sortAndFilter.domain;

import com.expedia.flights.shared.FlightsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import md0.ContextInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsTravelerDetailsInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;

/* compiled from: FlightsUniversalSortAndFilterRepository.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J^\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0004H¦@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/flights/sortAndFilter/domain/FlightsUniversalSortAndFilterRepository;", "", "Lmd0/u40;", "context", "", "Lmd0/j51;", "journeyCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/ge3;", "shoppingSearchCriteria", "", "pageHeaderValue", "Lmd0/o91;", "flightsSearchContextInput", "Lmd0/qd1;", "travelerDetails", "Lzj/cb;", "getUniversalSortAndFilter", "(Lmd0/u40;Ljava/util/List;Lmd0/db3;Lmd0/ge3;Ljava/lang/String;Lmd0/o91;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsUniversalSortAndFilterRepository {
    Object getUniversalSortAndFilter(@NotNull ContextInput contextInput, @NotNull List<FlightsJourneyCriteriaInput> list, ShoppingContextInput shoppingContextInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, @NotNull String str, FlightsSearchContextInput flightsSearchContextInput, List<FlightsTravelerDetailsInput> list2, @NotNull Continuation<? super ShoppingSortAndFilters> continuation);
}
