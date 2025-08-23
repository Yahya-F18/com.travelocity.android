package com.expedia.bookings.services.trips;

import aw3.InterfaceC5604i;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesSuccess;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchRepo.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/services/trips/RecentSearchRepo;", "", "", "expId", "Lkotlin/Result;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "fetchRecentSearches-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchRecentSearches", "Law3/i;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesSuccess;", "streamRecentSearches", "(Ljava/lang/String;)Law3/i;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface RecentSearchRepo {
    /* renamed from: fetchRecentSearches-gIAlu-s, reason: not valid java name */
    Object mo279917fetchRecentSearchesgIAlus(String str, @NotNull Continuation<? super Result<? extends SDUITripsRecentSearches>> continuation);

    @NotNull
    InterfaceC5604i<SDUITripsRecentSearchesSuccess> streamRecentSearches(String expId);
}
