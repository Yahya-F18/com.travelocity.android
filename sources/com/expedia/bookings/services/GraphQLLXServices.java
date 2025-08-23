package com.expedia.bookings.services;

import aw3.InterfaceC5604i;
import bb.InterfaceC6282a;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.p075lx.LXInfositeParams;
import com.expedia.bookings.data.p075lx.LazyOffersState;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.extensions.LXGraphQLExtensionsKt;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Navigation;
import com.salesforce.marketingcloud.config.C20116a;
import fw3.C28469j;
import fw3.C28472m;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import la.C43325c;
import ma.C46469e;
import md0.ActivityOfferFilterInput;
import na.HttpHeader;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import p206eb.C24402d;
import p431mf.AndroidActivityDetailsActivityReviewsSummaryQuery;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import sa.C68114o;
import sa.EnumC68109j;
import sk.AndroidActivityDetailsActivityInfoQuery;
import sk.AndroidActivityDetailsActivityOffersComponentQuery;
import sk.OfferDetailsLazyQuery;
import ut3.C76443a;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88525o;

/* compiled from: GraphQLLXServices.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B]\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010 \u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u001c2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00160\u00152\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J+\u0010#\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u001c2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00160\u0015H\u0016¢\u0006\u0004\b#\u0010$J5\u0010)\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0014\u001a\u00020\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020(0\u0015H\u0016¢\u0006\u0004\b)\u0010*J+\u0010,\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u001c2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u00160\u0015H\u0016¢\u0006\u0004\b,\u0010$R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010-R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010-R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/services/GraphQLLXServices;", "Lcom/expedia/bookings/services/IGraphQLLXServices;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/Interceptor;", "interceptor", "uisPrimeTraceIdInterceptor", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lbb/a;", "performanceTrackerApolloInterceptor", "apollo4OperationsInterceptor", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lws3/y;Lws3/y;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lbb/a;Lbb/a;)V", "Lcom/expedia/bookings/data/lx/LxSearchParams;", Navigation.CAR_SEARCH_PARAMS, "Lws3/x;", "Lma/e;", "Lmf/d$h;", "observer", "Lxs3/c;", ClickstreamConstants.SEARCH_CATEGORY, "(Lcom/expedia/bookings/data/lx/LxSearchParams;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/lx/LXInfositeParams;", "Lsk/i$i;", "", "shouldShowDateRange", "activityInfo", "(Lcom/expedia/bookings/data/lx/LXInfositeParams;Lws3/x;Z)Lxs3/c;", "Lsk/j$c;", "activityOffersComponent", "(Lcom/expedia/bookings/data/lx/LXInfositeParams;Lws3/x;)Lxs3/c;", "offerId", "Lmd0/z2;", "offerFilterInput", "Lcom/expedia/bookings/data/lx/LazyOffersState;", "activityOfferDetail", "(Ljava/lang/String;Lmd0/z2;Lcom/expedia/bookings/data/lx/LXInfositeParams;Lws3/x;)Lxs3/c;", "Lmf/c$d;", "activityReviewsSummary", "Lws3/y;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lla/c;", "apolloClient$delegate", "Lkotlin/Lazy;", "getApolloClient", "()Lla/c;", "apolloClient", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GraphQLLXServices implements IGraphQLLXServices {

    /* renamed from: apolloClient$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy apolloClient;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public GraphQLLXServices(@BexUrl(url = BexUrls.GRAPH_QL) @NotNull final String endpoint, @NotNull final OkHttpClient client, @NotNull final Interceptor interceptor, @BexInterceptor(BexInterceptors.NO_OP) @NotNull final Interceptor uisPrimeTraceIdInterceptor, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn, @NotNull BexApiContextInputProvider contextInputProvider, @BexInterceptor(BexInterceptors.PERF_TRACKER) @NotNull final InterfaceC6282a performanceTrackerApolloInterceptor, @BexInterceptor(BexInterceptors.APOLLO4_OPERATIONS) @NotNull final InterfaceC6282a apollo4OperationsInterceptor) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(uisPrimeTraceIdInterceptor, "uisPrimeTraceIdInterceptor");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(performanceTrackerApolloInterceptor, "performanceTrackerApolloInterceptor");
        Intrinsics.checkNotNullParameter(apollo4OperationsInterceptor, "apollo4OperationsInterceptor");
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.contextInputProvider = contextInputProvider;
        this.apolloClient = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GraphQLLXServices.apolloClient_delegate$lambda$0(endpoint, apollo4OperationsInterceptor, performanceTrackerApolloInterceptor, client, interceptor, uisPrimeTraceIdInterceptor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C43325c apolloClient_delegate$lambda$0(String str, InterfaceC6282a interfaceC6282a, InterfaceC6282a interfaceC6282a2, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2) {
        return C24402d.m72140d(new C43325c.a().m136696f0(str).m136693e(interfaceC6282a).m136693e(interfaceC6282a2), okHttpClient.newBuilder().addInterceptor(interceptor).addInterceptor(interceptor2).build()).m136701j();
    }

    private final C43325c getApolloClient() {
        return (C43325c) this.apolloClient.getValue();
    }

    @Override // com.expedia.bookings.services.IGraphQLLXServices
    @NotNull
    public InterfaceC83962c activityInfo(@NotNull LXInfositeParams params, @NotNull InterfaceC80856x<C46469e<AndroidActivityDetailsActivityInfoQuery.Data>> observer, boolean shouldShowDateRange) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(getApolloClient().m136657x(LXGraphQLExtensionsKt.toActivityDetailsBasicQuery(params, this.contextInputProvider)), EnumC68109j.f272421g)).m136640i(C41062e.m123518e(new HttpHeader("x-page-id", Constants.PAGE_SITE_LX_INFO_HEADER_VALUE))).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q abstractC80849qSubscribeOn = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
    }

    @Override // com.expedia.bookings.services.IGraphQLLXServices
    @NotNull
    public InterfaceC83962c activityOfferDetail(@NotNull String offerId, @NotNull ActivityOfferFilterInput offerFilterInput, @NotNull LXInfositeParams params, @NotNull InterfaceC80856x<LazyOffersState> observer) {
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(offerFilterInput, "offerFilterInput");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(getApolloClient().m136657x(LXGraphQLExtensionsKt.toActivityOfferDetailQuery(params, offerId, offerFilterInput, this.contextInputProvider)), EnumC68109j.f272421g)).m136640i(C41062e.m123518e(new HttpHeader("x-page-id", Constants.PAGE_SITE_LX_INFO_HEADER_VALUE))).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q abstractC80849qOnErrorReturn = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.bookings.services.GraphQLLXServices.activityOfferDetail.1
            @Override // zs3.InterfaceC88525o
            public final LazyOffersState apply(C46469e<OfferDetailsLazyQuery.Data> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                OfferDetailsLazyQuery.Data data2 = (OfferDetailsLazyQuery.Data) data.data;
                return data2 == null ? new LazyOffersState.Error(new ApiError(ApiError.Code.GRAPHQL_OFFER_ERROR)) : new LazyOffersState.Success(data2.getActivityInfo().getOfferComponent().getOffers());
            }
        }).startWithItem(LazyOffersState.Loading.INSTANCE).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.bookings.services.GraphQLLXServices.activityOfferDetail.2
            @Override // zs3.InterfaceC88525o
            public final LazyOffersState apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                ApiError apiError = new ApiError().getApiError(error);
                Intrinsics.checkNotNullExpressionValue(apiError, "getApiError(...)");
                return new LazyOffersState.Error(apiError);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qOnErrorReturn, observer);
    }

    @Override // com.expedia.bookings.services.IGraphQLLXServices
    @NotNull
    public InterfaceC83962c activityOffersComponent(@NotNull LXInfositeParams params, @NotNull InterfaceC80856x<C46469e<AndroidActivityDetailsActivityOffersComponentQuery.Data>> observer) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(getApolloClient().m136657x(LXGraphQLExtensionsKt.toActivityOfferComponentQuery(params, this.contextInputProvider)), EnumC68109j.f272421g)).m136640i(C41062e.m123518e(new HttpHeader("x-page-id", Constants.PAGE_SITE_LX_INFO_HEADER_VALUE))).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q abstractC80849qSubscribeOn = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
    }

    @Override // com.expedia.bookings.services.IGraphQLLXServices
    @NotNull
    public InterfaceC83962c activityReviewsSummary(@NotNull LXInfositeParams params, @NotNull InterfaceC80856x<C46469e<AndroidActivityDetailsActivityReviewsSummaryQuery.Data>> observer) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(getApolloClient().m136657x(LXGraphQLExtensionsKt.toActivityReviewsSummaryQuery(params, this.contextInputProvider)), EnumC68109j.f272421g)).m136640i(C41062e.m123518e(new HttpHeader("x-page-id", Constants.PAGE_SITE_LX_INFO_HEADER_VALUE))).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q abstractC80849qSubscribeOn = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
    }

    @Override // com.expedia.bookings.services.IGraphQLLXServices
    @NotNull
    public InterfaceC83962c search(@NotNull LxSearchParams params, @NotNull InterfaceC80856x<C46469e<AndroidActivityResultsActivitySearchQuery.Data>> observer) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(getApolloClient().m136657x(LXGraphQLExtensionsKt.toActivitySearchQuery(params, this.contextInputProvider)), EnumC68109j.f272421g)).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q abstractC80849qSubscribeOn = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
    }
}
