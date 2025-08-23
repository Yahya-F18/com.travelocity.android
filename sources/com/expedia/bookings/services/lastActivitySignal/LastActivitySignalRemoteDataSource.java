package com.expedia.bookings.services.lastActivitySignal;

import com.expedia.bookings.services.repo.GraphDataSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p550qs.LatestActivitySignalQuery;

/* compiled from: LastActivitySignalRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0004H¦@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRemoteDataSource;", "Lcom/expedia/bookings/services/repo/GraphDataSource;", "", "Lqs/a$b;", "Lma/e;", "fetchNewSignal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LastActivitySignalRemoteDataSource extends GraphDataSource<Unit, LatestActivitySignalQuery.Data> {
    Object fetchNewSignal(@NotNull Continuation<? super C46469e<LatestActivitySignalQuery.Data>> continuation);
}
