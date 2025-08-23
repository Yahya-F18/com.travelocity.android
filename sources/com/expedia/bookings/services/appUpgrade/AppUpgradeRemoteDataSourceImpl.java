package com.expedia.bookings.services.appUpgrade;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.cars.utils.Navigation;
import gl.UpdateNotificationQuery;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppUpgradeRemoteDataSourceImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/services/appUpgrade/AppUpgradeRemoteDataSourceImpl;", "Lcom/expedia/bookings/services/appUpgrade/AppUpgradeRemoteDataSource;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "context", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", Navigation.CAR_SEARCH_PARAMS, "Lma/e;", "Lgl/a$i;", "fetch", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "getClient", "()Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContext", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AppUpgradeRemoteDataSourceImpl implements AppUpgradeRemoteDataSource {

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider context;

    public AppUpgradeRemoteDataSourceImpl(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider context) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(context, "context");
        this.client = client;
        this.context = context;
    }

    @Override // com.expedia.bookings.services.repo.EGNetworkDataSource
    public /* bridge */ /* synthetic */ Object fetch(Object obj, Continuation continuation) {
        return fetch((Unit) obj, (Continuation<? super C46469e<UpdateNotificationQuery.Data>>) continuation);
    }

    @NotNull
    public final GraphQLCoroutinesClient getClient() {
        return this.client;
    }

    @NotNull
    public final BexApiContextInputProvider getContext() {
        return this.context;
    }

    public Object fetch(@NotNull Unit unit, @NotNull Continuation<? super C46469e<UpdateNotificationQuery.Data>> continuation) {
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, new UpdateNotificationQuery(this.context.getContextInput()), null, null, continuation, 6, null);
    }
}
