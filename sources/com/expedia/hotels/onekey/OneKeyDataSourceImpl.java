package com.expedia.hotels.onekey;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ContextInput;
import md0.SearchContextInput;
import md0.ak2;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import uz2.AbstractC76863d;
import ws3.AbstractC80849q;
import zs3.InterfaceC88525o;

/* compiled from: OneKeyDataSourceImpl.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/hotels/onekey/OneKeyDataSourceImpl;", "Lcom/expedia/hotels/onekey/OneKeyDataSource;", "Lla/c;", "apolloClient", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "apolloSource", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", "useLoyaltyCurrency", "Lmd0/zl2;", "pageLocation", "fromPackages", "Lmd0/g73;", "searchContext", "Lws3/q;", "Luz2/d;", "Lsw/a$b;", "getOneKeyData", "(ZLmd0/zl2;Ljava/lang/Boolean;Lmd0/g73;)Lws3/q;", "Lla/c;", "getApolloClient", "()Lla/c;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "getApolloSource", "()Lcom/expedia/bookings/services/Rx3ApolloSource;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/xx1;", "Lmd0/ak2;", "packageType", "Lmd0/ak2;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OneKeyDataSourceImpl implements OneKeyDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final Rx3ApolloSource apolloSource;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private xx1 lineOfBusiness;
    private ak2 packageType;

    public OneKeyDataSourceImpl(@NotNull C43325c apolloClient, @NotNull Rx3ApolloSource apolloSource, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(apolloSource, "apolloSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.apolloClient = apolloClient;
        this.apolloSource = apolloSource;
        this.contextInputProvider = contextInputProvider;
        this.lineOfBusiness = xx1.f206408l;
    }

    @NotNull
    public final C43325c getApolloClient() {
        return this.apolloClient;
    }

    @NotNull
    public final Rx3ApolloSource getApolloSource() {
        return this.apolloSource;
    }

    @NotNull
    public final BexApiContextInputProvider getContextInputProvider() {
        return this.contextInputProvider;
    }

    @Override // com.expedia.hotels.onekey.OneKeyDataSource
    @NotNull
    public AbstractC80849q<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> getOneKeyData(boolean useLoyaltyCurrency, @NotNull zl2 pageLocation, Boolean fromPackages, SearchContextInput searchContext) {
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        if (Intrinsics.m123810e(fromPackages, Boolean.TRUE)) {
            this.lineOfBusiness = xx1.f206409m;
            this.packageType = ak2.f187879h;
        }
        Rx3ApolloSource rx3ApolloSource = this.apolloSource;
        C43325c c43325c = this.apolloClient;
        ContextInput contextInput = this.contextInputProvider.getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC80849q<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> abstractC80849qStartWithItem = rx3ApolloSource.from(c43325c.m136657x(new AndroidOneKeyLoyaltyBannerQuery(contextInput, companion.m146518b(Boolean.valueOf(useLoyaltyCurrency)), pageLocation, this.lineOfBusiness, companion.m146519c(this.packageType), null, companion.m146519c(searchContext), null, null, 416, null))).map(new InterfaceC88525o() { // from class: com.expedia.hotels.onekey.OneKeyDataSourceImpl.getOneKeyData.1
            @Override // zs3.InterfaceC88525o
            public final AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> apply(C46469e<AndroidOneKeyLoyaltyBannerQuery.Data> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                AndroidOneKeyLoyaltyBannerQuery.Data data = (AndroidOneKeyLoyaltyBannerQuery.Data) it.data;
                return (data != null ? data.getOneKeyLoyaltyBanner() : null) != null ? new AbstractC76863d.Success(data, false, null, null, C41077t.m123590j(), 14, null) : new AbstractC76863d.Error(null, new Exception("Empty Response"), null, null, C41077t.m123590j(), 12, null);
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.hotels.onekey.OneKeyDataSourceImpl.getOneKeyData.2
            @Override // zs3.InterfaceC88525o
            public final AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> apply(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new AbstractC76863d.Error(null, it, null, null, C41077t.m123590j(), 12, null);
            }
        }).startWithItem(new AbstractC76863d.Loading(null, null, 2, null));
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem, "startWithItem(...)");
        return abstractC80849qStartWithItem;
    }
}
