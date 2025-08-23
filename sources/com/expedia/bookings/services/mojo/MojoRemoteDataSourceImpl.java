package com.expedia.bookings.services.mojo;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.bookings.services.mojo.MojoMutation;
import com.expedia.cars.utils.Navigation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p550qs.MojoSectionQuery;

/* compiled from: MojoRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\f\u0010\rJ6\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00102\u0006\u0010\u0012\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/services/mojo/MojoRemoteDataSourceImpl;", "Lcom/expedia/bookings/services/mojo/MojoRemoteDataSource;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;)V", "Lcom/expedia/bookings/services/mojo/MojoParams;", Navigation.CAR_SEARCH_PARAMS, "Lma/e;", "Lqs/b$b;", "fetch", "(Lcom/expedia/bookings/services/mojo/MojoParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "", GraphQLAction.JSON_PROPERTY_VARIABLES, GraphQLAction.JSON_PROPERTY_DOCUMENT, "Lcom/expedia/bookings/services/mojo/MojoMutation$MojoMutationData;", "mojoMutation", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MojoRemoteDataSourceImpl implements MojoRemoteDataSource {

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    public MojoRemoteDataSourceImpl(@NotNull BexApiContextInputProvider contextInputProvider, @NotNull GraphQLCoroutinesClient client) {
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        this.contextInputProvider = contextInputProvider;
        this.client = client;
    }

    @Override // com.expedia.bookings.services.repo.EGNetworkDataSource
    public /* bridge */ /* synthetic */ Object fetch(Object obj, Continuation continuation) {
        return fetch((MojoParams) obj, (Continuation<? super C46469e<MojoSectionQuery.Data>>) continuation);
    }

    @Override // com.expedia.bookings.services.mojo.MojoRemoteDataSource
    public Object mojoMutation(@NotNull String str, @NotNull Map<?, ?> map, @NotNull String str2, @NotNull Continuation<? super C46469e<MojoMutation.MojoMutationData>> continuation) {
        return GraphQLCoroutinesClient.DefaultImpls.mutation$default(this.client, new MojoMutation(str, map, str2), null, null, continuation, 6, null);
    }

    public Object fetch(@NotNull MojoParams mojoParams, @NotNull Continuation<? super C46469e<MojoSectionQuery.Data>> continuation) {
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, new MojoSectionQuery(this.contextInputProvider.getContextInput(), mojoParams.getMojoContext()), null, null, continuation, 6, null);
    }
}
