package com.expedia.bookings.services.flights.graphql;

import aw3.InterfaceC5604i;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.services.flights.graphql.FlexSearchServicesProvider;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.cars.utils.Navigation;
import com.salesforce.marketingcloud.config.C20116a;
import fw3.C28469j;
import fw3.C28472m;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import la.C43323a;
import la.C43325c;
import ma.C46469e;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import p206eb.C24402d;
import p573rf.AndroidFlightsFlexOWFlightsSearchQuery;
import sa.C68114o;
import sa.EnumC68109j;
import ut3.C76443a;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: FlexSearchServicesProvider.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR$\u0010\u001e\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/services/flights/graphql/FlexSearchServicesProvider;", "Lcom/expedia/bookings/services/flights/graphql/FlexSearchServicesSource;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "client", "", "Lokhttp3/Interceptor;", "interceptors", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/util/List;Lws3/y;Lws3/y;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", Navigation.CAR_SEARCH_PARAMS, "Lws3/x;", "Lma/e;", "Lrf/a$c;", "observer", "Lxs3/c;", "flexOWSearch", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lws3/x;)Lxs3/c;", "", "terminateFlexOWSearch", "()V", "Lws3/y;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "flexOWSearchSubscription", "Lxs3/c;", "getFlexOWSearchSubscription", "()Lxs3/c;", "setFlexOWSearchSubscription", "(Lxs3/c;)V", "Lla/a;", "flexOWSearchCall", "Lla/a;", "getFlexOWSearchCall", "()Lla/a;", "setFlexOWSearchCall", "(Lla/a;)V", "Lla/c;", "apolloClient$delegate", "Lkotlin/Lazy;", "getApolloClient", "()Lla/c;", "apolloClient", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlexSearchServicesProvider implements FlexSearchServicesSource {

    /* renamed from: apolloClient$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy apolloClient;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;
    private C43323a<AndroidFlightsFlexOWFlightsSearchQuery.Data> flexOWSearchCall;
    private InterfaceC83962c flexOWSearchSubscription;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public FlexSearchServicesProvider(@NotNull final String endpoint, @NotNull final OkHttpClient client, @NotNull final List<? extends Interceptor> interceptors, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.contextInputProvider = contextInputProvider;
        this.apolloClient = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: w63.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlexSearchServicesProvider.apolloClient_delegate$lambda$1(client, interceptors, endpoint);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C43325c apolloClient_delegate$lambda$1(OkHttpClient okHttpClient, List list, String str) {
        OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            builderNewBuilder.addInterceptor((Interceptor) it.next());
        }
        return C24402d.m72140d(new C43325c.a().m136696f0(str), builderNewBuilder.build()).m136701j();
    }

    private final C43325c getApolloClient() {
        return (C43325c) this.apolloClient.getValue();
    }

    @Override // com.expedia.bookings.services.flights.graphql.FlexSearchServicesSource
    @NotNull
    public InterfaceC83962c flexOWSearch(@NotNull FlightSearchParams params, @NotNull InterfaceC80856x<C46469e<AndroidFlightsFlexOWFlightsSearchQuery.Data>> observer) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(observer, "observer");
        terminateFlexOWSearch();
        C43323a<AndroidFlightsFlexOWFlightsSearchQuery.Data> c43323a = (C43323a) C68114o.m213793f(getApolloClient().m136657x(params.toFlexOWQueryParams(this.contextInputProvider)), EnumC68109j.f272421g);
        setFlexOWSearchCall(c43323a);
        InterfaceC5604i<C46469e<D>> interfaceC5604iM136642k = c43323a.m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q abstractC80849qSubscribeOn = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        InterfaceC83962c interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
        setFlexOWSearchSubscription(interfaceC83962cSubscribeObserver);
        return interfaceC83962cSubscribeObserver;
    }

    @Override // com.expedia.bookings.services.flights.graphql.FlexSearchServicesSource
    public C43323a<AndroidFlightsFlexOWFlightsSearchQuery.Data> getFlexOWSearchCall() {
        return this.flexOWSearchCall;
    }

    @Override // com.expedia.bookings.services.flights.graphql.FlexSearchServicesSource
    public InterfaceC83962c getFlexOWSearchSubscription() {
        return this.flexOWSearchSubscription;
    }

    @Override // com.expedia.bookings.services.flights.graphql.FlexSearchServicesSource
    public void setFlexOWSearchCall(C43323a<AndroidFlightsFlexOWFlightsSearchQuery.Data> c43323a) {
        this.flexOWSearchCall = c43323a;
    }

    @Override // com.expedia.bookings.services.flights.graphql.FlexSearchServicesSource
    public void setFlexOWSearchSubscription(InterfaceC83962c interfaceC83962c) {
        this.flexOWSearchSubscription = interfaceC83962c;
    }

    @Override // com.expedia.bookings.services.flights.graphql.FlexSearchServicesSource
    public void terminateFlexOWSearch() {
        InterfaceC83962c flexOWSearchSubscription = getFlexOWSearchSubscription();
        if (flexOWSearchSubscription != null) {
            flexOWSearchSubscription.dispose();
        }
    }
}
