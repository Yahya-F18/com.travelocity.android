package com.expedia.bookings.services.couponcredits;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import mm.CouponsAndCreditsQuery;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponAndCreditsRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/services/couponcredits/CouponAndCreditsRemoteDataSourceImpl;", "Lcom/expedia/bookings/services/couponcredits/CouponAndCreditsRemoteDataSource;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lma/e;", "Lmm/a$d;", "fetchCouponAndCredits", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CouponAndCreditsRemoteDataSourceImpl implements CouponAndCreditsRemoteDataSource {

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextProvider;

    public CouponAndCreditsRemoteDataSourceImpl(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        this.client = client;
        this.contextProvider = contextProvider;
    }

    @Override // com.expedia.bookings.services.couponcredits.CouponAndCreditsRemoteDataSource
    public Object fetchCouponAndCredits(@NotNull Continuation<? super C46469e<CouponsAndCreditsQuery.Data>> continuation) {
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, new CouponsAndCreditsQuery(this.contextProvider.getContextInput()), null, null, continuation, 6, null);
    }
}
