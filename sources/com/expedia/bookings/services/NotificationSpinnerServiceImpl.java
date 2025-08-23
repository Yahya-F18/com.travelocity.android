package com.expedia.bookings.services;

import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.cars.utils.CarConstants;
import com.salesforce.marketingcloud.config.C20116a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import la.C43325c;
import ma.C46469e;
import md0.NotificationOptionalContextInput;
import md0.af2;
import md0.xx1;
import md0.zl2;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import p206eb.C24402d;
import p809zf.InlineNotificationQuery;
import sa.C68114o;
import sa.EnumC68109j;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;

/* compiled from: NotificationSpinnerServiceImpl.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001BI\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/services/NotificationSpinnerServiceImpl;", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/Interceptor;", "interceptor", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lws3/y;Lws3/y;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/services/Rx3ApolloSource;)V", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/zl2;", "pageLocation", "Lmd0/ef2;", "optionalExpectation", "Lmd0/af2;", "notificationLocation", "Lws3/q;", "Lma/e;", "Lzf/a$b;", "inlineNotification", "(Lmd0/xx1;Lmd0/zl2;Lmd0/ef2;Lmd0/af2;)Lws3/q;", "Lws3/y;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "Lla/c;", "apolloClient$delegate", "Lkotlin/Lazy;", "getApolloClient", "()Lla/c;", "apolloClient", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NotificationSpinnerServiceImpl implements NotificationSpinnerService {

    /* renamed from: apolloClient$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy apolloClient;

    @NotNull
    private final BexApiContextInputProvider bexApiContextInputProvider;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public NotificationSpinnerServiceImpl(@BexUrl(url = BexUrls.GRAPH_QL) @NotNull final String endpoint, @NotNull final OkHttpClient client, @BexInterceptor(BexInterceptors.GQL_INFO) @NotNull final Interceptor interceptor, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn, @NotNull BexApiContextInputProvider bexApiContextInputProvider, @NotNull Rx3ApolloSource rx3ApolloSource) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.bexApiContextInputProvider = bexApiContextInputProvider;
        this.rx3ApolloSource = rx3ApolloSource;
        this.apolloClient = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NotificationSpinnerServiceImpl.apolloClient_delegate$lambda$0(endpoint, client, interceptor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C43325c apolloClient_delegate$lambda$0(String str, OkHttpClient okHttpClient, Interceptor interceptor) {
        return C24402d.m72140d(new C43325c.a().m136696f0(str), okHttpClient.newBuilder().addInterceptor(interceptor).build()).m136701j();
    }

    private final C43325c getApolloClient() {
        return (C43325c) this.apolloClient.getValue();
    }

    @Override // com.expedia.bookings.services.NotificationSpinnerService
    @NotNull
    public AbstractC80849q<C46469e<InlineNotificationQuery.Data>> inlineNotification(@NotNull xx1 lineOfBusiness, @NotNull zl2 pageLocation, @NotNull NotificationOptionalContextInput optionalExpectation, @NotNull af2 notificationLocation) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(optionalExpectation, "optionalExpectation");
        Intrinsics.checkNotNullParameter(notificationLocation, "notificationLocation");
        AbstractC80849q<C46469e<InlineNotificationQuery.Data>> abstractC80849qSubscribeOn = this.rx3ApolloSource.from((C43323a) C68114o.m213793f(getApolloClient().m136657x(new InlineNotificationQuery(this.bexApiContextInputProvider.getContextInput(), pageLocation, lineOfBusiness, notificationLocation, optionalExpectation, null, 32, null)), EnumC68109j.f272421g)).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }
}
