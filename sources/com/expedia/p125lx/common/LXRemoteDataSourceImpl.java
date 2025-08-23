package com.expedia.p125lx.common;

import com.expedia.bookings.services.Rx3ApolloSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import zs3.InterfaceC88525o;

/* compiled from: LXRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/lx/common/LXRemoteDataSourceImpl;", "Lcom/expedia/lx/common/LXRemoteDataSource;", "Lla/c;", "apolloClient", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "<init>", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;)V", "Lmf/d;", "query", "Lws3/q;", "Lmf/d$d;", "activitySearch", "(Lmf/d;)Lws3/q;", "Lla/c;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class LXRemoteDataSourceImpl implements LXRemoteDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    public LXRemoteDataSourceImpl(@NotNull C43325c apolloClient, @NotNull Rx3ApolloSource rx3ApolloSource) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        this.apolloClient = apolloClient;
        this.rx3ApolloSource = rx3ApolloSource;
    }

    @Override // com.expedia.p125lx.common.LXRemoteDataSource
    @NotNull
    public AbstractC80849q<AndroidActivityResultsActivitySearchQuery.ActivitySearch> activitySearch(@NotNull AndroidActivityResultsActivitySearchQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        AbstractC80849q<AndroidActivityResultsActivitySearchQuery.ActivitySearch> abstractC80849qFlatMap = this.rx3ApolloSource.from(this.apolloClient.m136657x(query)).flatMap(new InterfaceC88525o() { // from class: com.expedia.lx.common.LXRemoteDataSourceImpl.activitySearch.1
            @Override // zs3.InterfaceC88525o
            public final InterfaceC80854v<? extends AndroidActivityResultsActivitySearchQuery.ActivitySearch> apply(C46469e<AndroidActivityResultsActivitySearchQuery.Data> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                AndroidActivityResultsActivitySearchQuery.Data data = (AndroidActivityResultsActivitySearchQuery.Data) it.data;
                AndroidActivityResultsActivitySearchQuery.ActivitySearch activitySearch = data != null ? data.getActivitySearch() : null;
                return activitySearch != null ? AbstractC80849q.just(activitySearch) : AbstractC80849q.error(new IllegalStateException("Response is empty"));
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qFlatMap, "flatMap(...)");
        return abstractC80849qFlatMap;
    }
}
