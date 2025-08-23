package com.expedia.bookings.services.homeawaysessionrefresh;

import com.expedia.bookings.data.homeawaysessionrefresh.HomeAwaySessionRefreshAction;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeAwaySessionRefreshService.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshService;", "", "refreshSession", "Lcom/expedia/bookings/data/homeawaysessionrefresh/HomeAwaySessionRefreshAction;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface HomeAwaySessionRefreshService {
    Object refreshSession(@NotNull Continuation<? super HomeAwaySessionRefreshAction> continuation);
}
