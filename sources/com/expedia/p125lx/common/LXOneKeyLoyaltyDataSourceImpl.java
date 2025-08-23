package com.expedia.p125lx.common;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p604sw.AndroidOneKeyLoyaltyMessagingCardQuery;
import uz2.AbstractC76863d;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import zs3.InterfaceC88525o;

/* compiled from: LXOneKeyLoyaltyDataSourceImpl.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\u0006\u0010\u000b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00190\f2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00190\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/lx/common/LXOneKeyLoyaltyDataSourceImpl;", "Lcom/expedia/lx/common/LXOneKeyLoyaltyDataSource;", "Lla/c;", "apolloClient", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lsw/a;", "query", "Lws3/q;", "Lsw/a$b;", "oneKeyBannerRequest", "(Lsw/a;)Lws3/q;", "Lsw/b;", "Lsw/b$b;", "oneKeyMessagingCardRequest", "(Lsw/b;)Lws3/q;", "Lmd0/zl2;", "pageLocation", "Lma/w0;", "", "useLoyaltyCurrency", "Luz2/d;", "oneKeyBanner", "(Lmd0/zl2;Lma/w0;)Lws3/q;", "oneKeyMessagingCard", "(Lmd0/zl2;)Lws3/q;", "Lla/c;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class LXOneKeyLoyaltyDataSourceImpl implements LXOneKeyLoyaltyDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    public LXOneKeyLoyaltyDataSourceImpl(@NotNull C43325c apolloClient, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.apolloClient = apolloClient;
        this.rx3ApolloSource = rx3ApolloSource;
        this.contextInputProvider = contextInputProvider;
    }

    private final AbstractC80849q<AndroidOneKeyLoyaltyBannerQuery.Data> oneKeyBannerRequest(AndroidOneKeyLoyaltyBannerQuery query) {
        AbstractC80849q<AndroidOneKeyLoyaltyBannerQuery.Data> abstractC80849qFlatMap = this.rx3ApolloSource.from(this.apolloClient.m136657x(query)).flatMap(new InterfaceC88525o() { // from class: com.expedia.lx.common.LXOneKeyLoyaltyDataSourceImpl.oneKeyBannerRequest.1
            @Override // zs3.InterfaceC88525o
            public final InterfaceC80854v<? extends AndroidOneKeyLoyaltyBannerQuery.Data> apply(C46469e<AndroidOneKeyLoyaltyBannerQuery.Data> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                AndroidOneKeyLoyaltyBannerQuery.Data data = (AndroidOneKeyLoyaltyBannerQuery.Data) it.data;
                return (data != null ? data.getOneKeyLoyaltyBanner() : null) != null ? AbstractC80849q.just(data) : AbstractC80849q.error(new IllegalStateException("Response is empty"));
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qFlatMap, "flatMap(...)");
        return abstractC80849qFlatMap;
    }

    private final AbstractC80849q<AndroidOneKeyLoyaltyMessagingCardQuery.Data> oneKeyMessagingCardRequest(AndroidOneKeyLoyaltyMessagingCardQuery query) {
        AbstractC80849q<AndroidOneKeyLoyaltyMessagingCardQuery.Data> abstractC80849qFlatMap = this.rx3ApolloSource.from(this.apolloClient.m136657x(query)).flatMap(new InterfaceC88525o() { // from class: com.expedia.lx.common.LXOneKeyLoyaltyDataSourceImpl.oneKeyMessagingCardRequest.1
            @Override // zs3.InterfaceC88525o
            public final InterfaceC80854v<? extends AndroidOneKeyLoyaltyMessagingCardQuery.Data> apply(C46469e<AndroidOneKeyLoyaltyMessagingCardQuery.Data> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                AndroidOneKeyLoyaltyMessagingCardQuery.Data bVar = (AndroidOneKeyLoyaltyMessagingCardQuery.Data) it.data;
                return (bVar != null ? bVar.getOneKeyLoyaltyMessagingCard() : null) != null ? AbstractC80849q.just(bVar) : AbstractC80849q.error(new IllegalStateException("Response is empty"));
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qFlatMap, "flatMap(...)");
        return abstractC80849qFlatMap;
    }

    @Override // com.expedia.p125lx.common.LXOneKeyLoyaltyDataSource
    @NotNull
    public AbstractC80849q<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyBanner(@NotNull zl2 pageLocation, @NotNull AbstractC46506w0<Boolean> useLoyaltyCurrency) {
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(useLoyaltyCurrency, "useLoyaltyCurrency");
        AbstractC80849q<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> abstractC80849qOnErrorReturn = oneKeyBannerRequest(new AndroidOneKeyLoyaltyBannerQuery(this.contextInputProvider.getContextInput(), useLoyaltyCurrency, pageLocation, xx1.f206403g, null, null, null, null, null, 496, null)).map(new InterfaceC88525o() { // from class: com.expedia.lx.common.LXOneKeyLoyaltyDataSourceImpl.oneKeyBanner.1
            @Override // zs3.InterfaceC88525o
            public final AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> apply(AndroidOneKeyLoyaltyBannerQuery.Data it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new AbstractC76863d.Success(it, false, null, null, C41077t.m123590j(), 14, null);
            }
        }).startWithItem(new AbstractC76863d.Loading(null, null, 2, null)).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.lx.common.LXOneKeyLoyaltyDataSourceImpl.oneKeyBanner.2
            @Override // zs3.InterfaceC88525o
            public final AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> apply(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new AbstractC76863d.Error(null, it, null, null, C41077t.m123590j(), 12, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }

    @Override // com.expedia.p125lx.common.LXOneKeyLoyaltyDataSource
    @NotNull
    public AbstractC80849q<AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data>> oneKeyMessagingCard(@NotNull zl2 pageLocation) {
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        AbstractC80849q<AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data>> abstractC80849qOnErrorReturn = oneKeyMessagingCardRequest(new AndroidOneKeyLoyaltyMessagingCardQuery(this.contextInputProvider.getContextInput(), AbstractC46506w0.INSTANCE.m146517a(), pageLocation, xx1.f206403g)).map(new InterfaceC88525o() { // from class: com.expedia.lx.common.LXOneKeyLoyaltyDataSourceImpl.oneKeyMessagingCard.1
            @Override // zs3.InterfaceC88525o
            public final AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data> apply(AndroidOneKeyLoyaltyMessagingCardQuery.Data it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new AbstractC76863d.Success(it, false, null, null, C41077t.m123590j(), 14, null);
            }
        }).startWithItem(new AbstractC76863d.Loading(null, null, 2, null)).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.lx.common.LXOneKeyLoyaltyDataSourceImpl.oneKeyMessagingCard.2
            @Override // zs3.InterfaceC88525o
            public final AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data> apply(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new AbstractC76863d.Error(null, it, null, null, C41077t.m123590j(), 12, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }
}
