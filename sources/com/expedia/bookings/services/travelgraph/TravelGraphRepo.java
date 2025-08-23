package com.expedia.bookings.services.travelgraph;

import com.expedia.bookings.data.travelgraph.TravelGraphUserHistoryResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelGraphRepo.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H¦@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/services/travelgraph/TravelGraphRepo;", "", "loadUserHistory", "Lkotlin/Result;", "Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse;", "lobFilters", "", "Lcom/expedia/bookings/services/travelgraph/TravelGraphLOBFilters;", "loadUserHistory-gIAlu-s", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TravelGraphRepo {
    /* renamed from: loadUserHistory-gIAlu-s, reason: not valid java name */
    Object mo279916loadUserHistorygIAlus(@NotNull List<? extends TravelGraphLOBFilters> list, @NotNull Continuation<? super Result<TravelGraphUserHistoryResponse>> continuation);
}
