package com.expedia.bookings.services.collections;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.CollectionPaginationContextInput;
import md0.ContextInput;
import md0.PageContextInput;
import org.jetbrains.annotations.NotNull;
import p046bu.DiscoveryFlightCollectionQuery;

/* compiled from: FlightsCollectionsRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/services/collections/FlightsCollectionsRemoteDataSourceImpl;", "Lcom/expedia/bookings/services/collections/FlightsCollectionsRemoteDataSource;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/bookings/services/collections/FlightsCollectionsQueryParams;", Navigation.CAR_SEARCH_PARAMS, "Lma/e;", "Lbu/b$e;", "fetch", "(Lcom/expedia/bookings/services/collections/FlightsCollectionsQueryParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsCollectionsRemoteDataSourceImpl implements FlightsCollectionsRemoteDataSource {

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    public FlightsCollectionsRemoteDataSourceImpl(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
    }

    @Override // com.expedia.bookings.services.repo.EGNetworkDataSource
    public /* bridge */ /* synthetic */ Object fetch(Object obj, Continuation continuation) {
        return fetch((FlightsCollectionsQueryParams) obj, (Continuation<? super C46469e<DiscoveryFlightCollectionQuery.Data>>) continuation);
    }

    public Object fetch(@NotNull FlightsCollectionsQueryParams flightsCollectionsQueryParams, @NotNull Continuation<? super C46469e<DiscoveryFlightCollectionQuery.Data>> continuation) {
        ContextInput contextInput = this.contextInputProvider.getContextInput();
        String collectionId = flightsCollectionsQueryParams.getCollectionId();
        AbstractC46506w0<PageContextInput> pageContext = flightsCollectionsQueryParams.getPageContext();
        CollectionPaginationContextInput paginationContext = flightsCollectionsQueryParams.getPaginationContext();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, new DiscoveryFlightCollectionQuery(contextInput, collectionId, paginationContext, pageContext, companion.m146519c(flightsCollectionsQueryParams.getCollectionGroupsPageSize()), companion.m146519c(flightsCollectionsQueryParams.getCollectionItemsPerGroupPageSize()), companion.m146518b(Boxing.m123669a(flightsCollectionsQueryParams.getHideCollectionHeaderTitle())), companion.m146518b(Boxing.m123669a(flightsCollectionsQueryParams.getHideCollectionHeaderSubTitle())), companion.m146518b(Boxing.m123669a(flightsCollectionsQueryParams.getHideCollectionHeaderDescription())), companion.m146518b(Boxing.m123669a(flightsCollectionsQueryParams.getHideCollectionTermsAndConditions())), companion.m146518b(Boxing.m123669a(flightsCollectionsQueryParams.getHideCollectionSummary()))), null, null, continuation, 6, null);
    }
}
