package com.expedia.bookings.services;

import bb.InterfaceC6282a;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.utils.Constants;
import com.salesforce.marketingcloud.config.C20116a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import la.C43325c;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.op1;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import p206eb.C24402d;
import p457nx.PriceInsightLivePriceQuery;
import p457nx.PriceInsightSubscriptionsQuery;
import p457nx.UpdateLastSeenPriceMutation;
import p616ta.C71949n;
import sa.C68114o;
import sa.EnumC68109j;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;

/* compiled from: PriceInsightSpinnerServiceImpl.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001BS\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00140\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00140\u00132\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010'R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00100\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b/\u0010,¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/services/PriceInsightSpinnerServiceImpl;", "Lcom/expedia/bookings/services/PriceInsightSpinnerService;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/Interceptor;", "interceptor", "Lbb/a;", "apollo4OperationsHeaderInterceptor", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lbb/a;Lws3/y;Lws3/y;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/services/Rx3ApolloSource;)V", "Lws3/q;", "Lma/e;", "Lnx/c$b;", "getSubscriptions", "()Lws3/q;", "", "subscriptionIds", "Lnx/b$b;", "getSubscriptionLivePrice", "(Ljava/util/List;)Lws3/q;", "subscriptionId", "lastSeenPrice", "Lnx/d$b;", "updateLastSeenPrice", "(Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "", "clearCache", "()V", "Lws3/y;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "Lla/c;", "priceInsightSubscriptionClient$delegate", "Lkotlin/Lazy;", "getPriceInsightSubscriptionClient", "()Lla/c;", "priceInsightSubscriptionClient", "priceInsightLivePriceClient$delegate", "getPriceInsightLivePriceClient", "priceInsightLivePriceClient", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceInsightSpinnerServiceImpl implements PriceInsightSpinnerService {

    @NotNull
    private final BexApiContextInputProvider bexApiContextInputProvider;

    @NotNull
    private final AbstractC80857y observeOn;

    /* renamed from: priceInsightLivePriceClient$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy priceInsightLivePriceClient;

    /* renamed from: priceInsightSubscriptionClient$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy priceInsightSubscriptionClient;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public PriceInsightSpinnerServiceImpl(@BexUrl(url = BexUrls.GRAPH_QL) @NotNull final String endpoint, @NotNull final OkHttpClient client, @BexInterceptor(BexInterceptors.GQL_INFO) @NotNull final Interceptor interceptor, @BexInterceptor(BexInterceptors.APOLLO4_OPERATIONS) @NotNull final InterfaceC6282a apollo4OperationsHeaderInterceptor, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn, @NotNull BexApiContextInputProvider bexApiContextInputProvider, @NotNull Rx3ApolloSource rx3ApolloSource) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(apollo4OperationsHeaderInterceptor, "apollo4OperationsHeaderInterceptor");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.bexApiContextInputProvider = bexApiContextInputProvider;
        this.rx3ApolloSource = rx3ApolloSource;
        this.priceInsightSubscriptionClient = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PriceInsightSpinnerServiceImpl.priceInsightSubscriptionClient_delegate$lambda$0(endpoint, apollo4OperationsHeaderInterceptor, client, interceptor);
            }
        });
        this.priceInsightLivePriceClient = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PriceInsightSpinnerServiceImpl.priceInsightLivePriceClient_delegate$lambda$1(endpoint, apollo4OperationsHeaderInterceptor, client, interceptor);
            }
        });
    }

    private final C43325c getPriceInsightLivePriceClient() {
        return (C43325c) this.priceInsightLivePriceClient.getValue();
    }

    private final C43325c getPriceInsightSubscriptionClient() {
        return (C43325c) this.priceInsightSubscriptionClient.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C43325c priceInsightLivePriceClient_delegate$lambda$1(String str, InterfaceC6282a interfaceC6282a, OkHttpClient okHttpClient, Interceptor interceptor) {
        return C68114o.m213791d(C24402d.m72140d(new C43325c.a().m136696f0(str).m136693e(interfaceC6282a), okHttpClient.newBuilder().addInterceptor(interceptor).build()), new C71949n(Constants.DEFAULT_MAX_CACHE_SIZE, Constants.DEFAULT_MAX_CACHE_TIMEUNIT.toMillis(2L)), null, null, false, 14, null).m136701j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C43325c priceInsightSubscriptionClient_delegate$lambda$0(String str, InterfaceC6282a interfaceC6282a, OkHttpClient okHttpClient, Interceptor interceptor) {
        return C24402d.m72140d(new C43325c.a().m136696f0(str).m136693e(interfaceC6282a), okHttpClient.newBuilder().addInterceptor(interceptor).build()).m136701j();
    }

    @Override // com.expedia.bookings.services.PriceInsightSpinnerService
    public void clearCache() {
        C68114o.m213794g(getPriceInsightLivePriceClient()).clearAll();
    }

    @Override // com.expedia.bookings.services.PriceInsightSpinnerService
    @NotNull
    public AbstractC80849q<C46469e<PriceInsightLivePriceQuery.Data>> getSubscriptionLivePrice(@NotNull List<String> subscriptionIds) {
        Intrinsics.checkNotNullParameter(subscriptionIds, "subscriptionIds");
        AbstractC80849q<C46469e<PriceInsightLivePriceQuery.Data>> abstractC80849qSubscribeOn = this.rx3ApolloSource.from((C43323a) C68114o.m213793f(getPriceInsightLivePriceClient().m136657x(new PriceInsightLivePriceQuery(this.bexApiContextInputProvider.getContextInput(), subscriptionIds, null, 4, null)), EnumC68109j.f272418d)).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }

    @Override // com.expedia.bookings.services.PriceInsightSpinnerService
    @NotNull
    public AbstractC80849q<C46469e<PriceInsightSubscriptionsQuery.Data>> getSubscriptions() {
        AbstractC80849q<C46469e<PriceInsightSubscriptionsQuery.Data>> abstractC80849qSubscribeOn = this.rx3ApolloSource.from((C43323a) C68114o.m213793f(getPriceInsightSubscriptionClient().m136657x(new PriceInsightSubscriptionsQuery(this.bexApiContextInputProvider.getContextInput(), AbstractC46506w0.INSTANCE.m146518b(C41063f.m123530q(op1.f197183h, op1.f197182g)))), EnumC68109j.f272421g)).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }

    @Override // com.expedia.bookings.services.PriceInsightSpinnerService
    @NotNull
    public AbstractC80849q<C46469e<UpdateLastSeenPriceMutation.Data>> updateLastSeenPrice(@NotNull String subscriptionId, @NotNull String lastSeenPrice) {
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(lastSeenPrice, "lastSeenPrice");
        AbstractC80849q<C46469e<UpdateLastSeenPriceMutation.Data>> abstractC80849qSubscribeOn = this.rx3ApolloSource.from(getPriceInsightSubscriptionClient().m136656v(new UpdateLastSeenPriceMutation(this.bexApiContextInputProvider.getContextInput(), lastSeenPrice, subscriptionId))).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }
}
