package com.expedia.bookings.tripplanning.searchhistory;

import com.expedia.bookings.apollographql.HideSearchHistoryMutation;
import com.expedia.bookings.apollographql.SearchHistoryQuery;
import java.util.List;
import java.util.Optional;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: SearchHistoryRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00042\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/searchhistory/SearchHistoryRemoteDataSource;", "", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery;", "query", "Lws3/q;", "", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$SearchHistory;", SearchHistoryQuery.OPERATION_NAME, "(Lcom/expedia/bookings/apollographql/SearchHistoryQuery;)Lws3/q;", "Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation;", "mutation", "Ljava/util/Optional;", "", HideSearchHistoryMutation.OPERATION_NAME, "(Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation;)Lws3/q;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface SearchHistoryRemoteDataSource {
    @NotNull
    AbstractC80849q<Optional<String>> hideSearchHistory(@NotNull HideSearchHistoryMutation mutation);

    @NotNull
    AbstractC80849q<List<SearchHistoryQuery.SearchHistory>> searchHistory(@NotNull SearchHistoryQuery query);
}
