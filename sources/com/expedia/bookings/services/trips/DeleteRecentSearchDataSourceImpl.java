package com.expedia.bookings.services.trips;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p703wg.DeleteRecentSearchMutation;

/* compiled from: DeleteRecentSearchDataSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/services/trips/DeleteRecentSearchDataSourceImpl;", "Lcom/expedia/bookings/services/trips/DeleteRecentSearchDataSource;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;)V", "", Navigation.CAR_SEARCH_PARAMS, "Lma/e;", "Lwg/g$b;", "fetch", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recentSearchId", "removeItem", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DeleteRecentSearchDataSourceImpl implements DeleteRecentSearchDataSource {

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    public DeleteRecentSearchDataSourceImpl(@NotNull BexApiContextInputProvider contextInputProvider, @NotNull GraphQLCoroutinesClient client) {
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        this.contextInputProvider = contextInputProvider;
        this.client = client;
    }

    @Override // com.expedia.bookings.services.repo.EGNetworkDataSource
    public /* bridge */ /* synthetic */ Object fetch(Object obj, Continuation continuation) {
        return fetch((String) obj, (Continuation<? super C46469e<DeleteRecentSearchMutation.Data>>) continuation);
    }

    @Override // com.expedia.bookings.services.trips.DeleteRecentSearchDataSource
    public Object removeItem(@NotNull String str, @NotNull Continuation<? super C46469e<DeleteRecentSearchMutation.Data>> continuation) {
        return GraphQLCoroutinesClient.DefaultImpls.mutation$default(this.client, new DeleteRecentSearchMutation(str, this.contextInputProvider.getContextInput()), null, null, continuation, 6, null);
    }

    public Object fetch(@NotNull String str, @NotNull Continuation<? super C46469e<DeleteRecentSearchMutation.Data>> continuation) {
        return GraphQLCoroutinesClient.DefaultImpls.mutation$default(this.client, new DeleteRecentSearchMutation(str, this.contextInputProvider.getContextInput()), null, null, continuation, 6, null);
    }
}
