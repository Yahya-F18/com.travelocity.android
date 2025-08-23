package com.expedia.bookings.services.merch;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ContextInput;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import p483ol.CampaignRecommendationsQuery;

/* compiled from: MerchRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/services/merch/MerchRemoteDataSourceImpl;", "Lcom/expedia/bookings/services/merch/MerchRemoteDataSource;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/bookings/services/merch/CampaignRecommendationsQueryParams;", Navigation.CAR_SEARCH_PARAMS, "Lma/e;", "Lol/a$e;", "fetch", "(Lcom/expedia/bookings/services/merch/CampaignRecommendationsQueryParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MerchRemoteDataSourceImpl implements MerchRemoteDataSource {

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    public MerchRemoteDataSourceImpl(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
    }

    @Override // com.expedia.bookings.services.repo.EGNetworkDataSource
    public /* bridge */ /* synthetic */ Object fetch(Object obj, Continuation continuation) {
        return fetch((CampaignRecommendationsQueryParams) obj, (Continuation<? super C46469e<CampaignRecommendationsQuery.Data>>) continuation);
    }

    public Object fetch(@NotNull CampaignRecommendationsQueryParams campaignRecommendationsQueryParams, @NotNull Continuation<? super C46469e<CampaignRecommendationsQuery.Data>> continuation) {
        ContextInput contextInput = this.contextInputProvider.getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, new CampaignRecommendationsQuery(contextInput, companion.m146519c(campaignRecommendationsQueryParams.getNumberOfCampaigns()), new AbstractC46506w0.Present(campaignRecommendationsQueryParams.getProductsFilter()), companion.m146519c(campaignRecommendationsQueryParams.getModulePlacement())), C41062e.m123518e(new HttpHeader("x-page-id", "app.merch.graphql")), null, continuation, 4, null);
    }
}
