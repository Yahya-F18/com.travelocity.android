package com.expedia.bookings.services.deeplinks;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLProvider;
import com.salesforce.marketingcloud.config.C20116a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import zs3.InterfaceC88525o;

/* compiled from: DeeplinkRedirectService.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/services/deeplinks/DeeplinkRedirectService;", "", "Lokhttp3/OkHttpClient;", "okHttpClient", "", C20116a.f68531i, "Lws3/y;", "subscribeOn", "Lcom/expedia/bookings/tnl/TnLProvider;", "tnLProvider", "Lokhttp3/Interceptor;", "interceptor", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Lws3/y;Lcom/expedia/bookings/tnl/TnLProvider;Lokhttp3/Interceptor;)V", "url", "Lws3/q;", "resolve", "(Ljava/lang/String;)Lws3/q;", "Ljava/lang/String;", "getEndpoint", "()Ljava/lang/String;", "Lws3/y;", "getSubscribeOn", "()Lws3/y;", "", "followRedirects", "Z", "getFollowRedirects", "()Z", "Lcom/expedia/bookings/services/deeplinks/DeeplinkRedirectApi;", "deeplinkRedirectApi$delegate", "Lkotlin/Lazy;", "getDeeplinkRedirectApi", "()Lcom/expedia/bookings/services/deeplinks/DeeplinkRedirectApi;", "deeplinkRedirectApi", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DeeplinkRedirectService {

    /* renamed from: deeplinkRedirectApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy deeplinkRedirectApi;

    @NotNull
    private final String endpoint;
    private final boolean followRedirects;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public DeeplinkRedirectService(@NotNull final OkHttpClient okHttpClient, @NotNull String endpoint, @NotNull AbstractC80857y subscribeOn, @NotNull TnLProvider tnLProvider, @NotNull final Interceptor interceptor) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(tnLProvider, "tnLProvider");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.endpoint = endpoint;
        this.subscribeOn = subscribeOn;
        this.followRedirects = tnLProvider.evaluateAndLog((int) TnLMVTValue.DEEPLINK_RESOLVER_FOLLOWING_REDIRECTION.getExperimentId()) == 1;
        this.deeplinkRedirectApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.deeplinks.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeeplinkRedirectService.deeplinkRedirectApi_delegate$lambda$0(this.f49133d, okHttpClient, interceptor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeeplinkRedirectApi deeplinkRedirectApi_delegate$lambda$0(DeeplinkRedirectService deeplinkRedirectService, OkHttpClient okHttpClient, Interceptor interceptor) {
        return (DeeplinkRedirectApi) new Retrofit.Builder().baseUrl(deeplinkRedirectService.endpoint).addCallAdapterFactory(RxJava3CallAdapterFactory.createWithScheduler(deeplinkRedirectService.subscribeOn)).client(okHttpClient.newBuilder().addInterceptor(interceptor).followRedirects(deeplinkRedirectService.followRedirects).build()).build().create(DeeplinkRedirectApi.class);
    }

    private final DeeplinkRedirectApi getDeeplinkRedirectApi() {
        Object value = this.deeplinkRedirectApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DeeplinkRedirectApi) value;
    }

    @NotNull
    public final String getEndpoint() {
        return this.endpoint;
    }

    public final boolean getFollowRedirects() {
        return this.followRedirects;
    }

    @NotNull
    public final AbstractC80857y getSubscribeOn() {
        return this.subscribeOn;
    }

    @NotNull
    public final AbstractC80849q<String> resolve(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        AbstractC80849q map = getDeeplinkRedirectApi().resolve(url).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.bookings.services.deeplinks.DeeplinkRedirectService.resolve.1
            @Override // zs3.InterfaceC88525o
            public final String apply(Response<Void> it) {
                Request request;
                Intrinsics.checkNotNullParameter(it, "it");
                if (DeeplinkRedirectService.this.getFollowRedirects()) {
                    okhttp3.Response responseNetworkResponse = it.raw().networkResponse();
                    return String.valueOf((responseNetworkResponse == null || (request = responseNetworkResponse.request()) == null) ? null : request.url());
                }
                String str = it.headers().get("location");
                return str == null ? "" : str;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
