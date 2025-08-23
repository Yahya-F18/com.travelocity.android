package com.expedia.flights.results.oneKeyLoyalty.repository;

import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.C46469e;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;

/* compiled from: FlightsOneKeyLoyaltyNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyNetworkDataSource;", "", "Lla/c;", "apolloClient", "<init>", "(Lla/c;)V", "Lsw/a;", "query", "Lma/e;", "Lsw/a$b;", "oneKeyLoyalty", "(Lsw/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lla/c;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsOneKeyLoyaltyNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    public FlightsOneKeyLoyaltyNetworkDataSource(@NotNull C43325c apolloClient) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        this.apolloClient = apolloClient;
    }

    public final Object oneKeyLoyalty(@NotNull AndroidOneKeyLoyaltyBannerQuery androidOneKeyLoyaltyBannerQuery, @NotNull Continuation<? super C46469e<AndroidOneKeyLoyaltyBannerQuery.Data>> continuation) {
        return this.apolloClient.m136657x(androidOneKeyLoyaltyBannerQuery).m136640i(C41062e.m123518e(new HttpHeader(Constants.SERVICE_HEADER_NAME, "flights"))).m136638g(continuation);
    }
}
