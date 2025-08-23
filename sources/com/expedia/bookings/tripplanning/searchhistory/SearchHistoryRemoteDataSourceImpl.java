package com.expedia.bookings.tripplanning.searchhistory;

import com.expedia.bookings.apollographql.HideSearchHistoryMutation;
import com.expedia.bookings.apollographql.SearchHistoryQuery;
import com.expedia.bookings.services.Rx3ApolloSource;
import java.util.List;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88525o;

/* compiled from: SearchHistoryRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/searchhistory/SearchHistoryRemoteDataSourceImpl;", "Lcom/expedia/bookings/tripplanning/searchhistory/SearchHistoryRemoteDataSource;", "Lla/c;", "apolloClient", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rxApolloSource", "<init>", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;)V", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery;", "query", "Lws3/q;", "", "Lcom/expedia/bookings/apollographql/SearchHistoryQuery$SearchHistory;", SearchHistoryQuery.OPERATION_NAME, "(Lcom/expedia/bookings/apollographql/SearchHistoryQuery;)Lws3/q;", "Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation;", "mutation", "Ljava/util/Optional;", "", HideSearchHistoryMutation.OPERATION_NAME, "(Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation;)Lws3/q;", "Lla/c;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SearchHistoryRemoteDataSourceImpl implements SearchHistoryRemoteDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final Rx3ApolloSource rxApolloSource;

    public SearchHistoryRemoteDataSourceImpl(@NotNull C43325c apolloClient, @NotNull Rx3ApolloSource rxApolloSource) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(rxApolloSource, "rxApolloSource");
        this.apolloClient = apolloClient;
        this.rxApolloSource = rxApolloSource;
    }

    @Override // com.expedia.bookings.tripplanning.searchhistory.SearchHistoryRemoteDataSource
    @NotNull
    public AbstractC80849q<Optional<String>> hideSearchHistory(@NotNull HideSearchHistoryMutation mutation) {
        Intrinsics.checkNotNullParameter(mutation, "mutation");
        AbstractC80849q<Optional<String>> map = this.rxApolloSource.from(this.apolloClient.m136656v(mutation)).map(new InterfaceC88525o() { // from class: com.expedia.bookings.tripplanning.searchhistory.SearchHistoryRemoteDataSourceImpl.hideSearchHistory.1
            @Override // zs3.InterfaceC88525o
            public final Optional<String> apply(C46469e<HideSearchHistoryMutation.Data> response) {
                HideSearchHistoryMutation.HideSearchHistory hideSearchHistory;
                Intrinsics.checkNotNullParameter(response, "response");
                HideSearchHistoryMutation.Data data = (HideSearchHistoryMutation.Data) response.data;
                return Optional.ofNullable((data == null || (hideSearchHistory = data.getHideSearchHistory()) == null) ? null : hideSearchHistory.getMessage());
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.expedia.bookings.tripplanning.searchhistory.SearchHistoryRemoteDataSource
    @NotNull
    public AbstractC80849q<List<SearchHistoryQuery.SearchHistory>> searchHistory(@NotNull SearchHistoryQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        AbstractC80849q<List<SearchHistoryQuery.SearchHistory>> map = this.rxApolloSource.from(this.apolloClient.m136657x(query)).map(new InterfaceC88525o() { // from class: com.expedia.bookings.tripplanning.searchhistory.SearchHistoryRemoteDataSourceImpl.searchHistory.1
            @Override // zs3.InterfaceC88525o
            public final List<SearchHistoryQuery.SearchHistory> apply(C46469e<SearchHistoryQuery.Data> it) {
                SearchHistoryQuery.Customer customer;
                List<SearchHistoryQuery.SearchHistory> searchHistory;
                Intrinsics.checkNotNullParameter(it, "it");
                SearchHistoryQuery.Data data = (SearchHistoryQuery.Data) it.data;
                return (data == null || (customer = data.getCustomer()) == null || (searchHistory = customer.getSearchHistory()) == null) ? C41063f.m123527n() : searchHistory;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
