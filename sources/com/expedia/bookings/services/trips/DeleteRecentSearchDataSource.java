package com.expedia.bookings.services.trips;

import com.expedia.bookings.services.repo.GraphDataSource;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p703wg.DeleteRecentSearchMutation;

/* compiled from: DeleteRecentSearchDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0004\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/services/trips/DeleteRecentSearchDataSource;", "Lcom/expedia/bookings/services/repo/GraphDataSource;", "", "Lwg/g$b;", "recentSearchId", "Lma/e;", "removeItem", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface DeleteRecentSearchDataSource extends GraphDataSource<String, DeleteRecentSearchMutation.Data> {
    Object removeItem(@NotNull String str, @NotNull Continuation<? super C46469e<DeleteRecentSearchMutation.Data>> continuation);
}
