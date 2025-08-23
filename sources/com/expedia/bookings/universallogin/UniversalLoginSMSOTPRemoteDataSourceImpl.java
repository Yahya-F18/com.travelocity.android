package com.expedia.bookings.universallogin;

import bw.IdentityUserAuthenticatorsListQuery;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ContextInput;
import md0.IdentityUserAuthenticatorsListRequestInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalLoginSMSOTPRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/UniversalLoginSMSOTPRemoteDataSourceImpl;", "Lcom/expedia/bookings/universallogin/UniversalLoginSMSOTPRemoteDataSource;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/bookings/universallogin/IdentityUserAuthenticatorsListQueryParams;", Navigation.CAR_SEARCH_PARAMS, "Lma/e;", "Lbw/l$b;", "performIdentityUserAuthenticatorsListQuery", "(Lcom/expedia/bookings/universallogin/IdentityUserAuthenticatorsListQueryParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UniversalLoginSMSOTPRemoteDataSourceImpl implements UniversalLoginSMSOTPRemoteDataSource {
    public static final int $stable = 8;

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    public UniversalLoginSMSOTPRemoteDataSourceImpl(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
    }

    @Override // com.expedia.bookings.universallogin.UniversalLoginSMSOTPRemoteDataSource
    public Object performIdentityUserAuthenticatorsListQuery(@NotNull IdentityUserAuthenticatorsListQueryParams identityUserAuthenticatorsListQueryParams, @NotNull Continuation<? super C46469e<IdentityUserAuthenticatorsListQuery.Data>> continuation) {
        ContextInput contextInput = this.contextInputProvider.getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, new IdentityUserAuthenticatorsListQuery(contextInput, new IdentityUserAuthenticatorsListRequestInput(companion.m146518b(identityUserAuthenticatorsListQueryParams.getEmail()), null, companion.m146518b(identityUserAuthenticatorsListQueryParams.getPhoneNumber()), 2, null)), null, null, continuation, 6, null);
    }
}
