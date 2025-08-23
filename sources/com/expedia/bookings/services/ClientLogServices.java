package com.expedia.bookings.services;

import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.tracking.SimpleEventLogger;
import com.expedia.communications.Constants;
import com.google.gson.C19428f;
import com.salesforce.marketingcloud.config.C20116a;
import java.net.URL;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import ws3.AbstractC80857y;

/* compiled from: ClientLogServices.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B7\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u00020\r2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/services/ClientLogServices;", "Lcom/expedia/bookings/tracking/SimpleEventLogger;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "okHttpClient", "Lokhttp3/Interceptor;", "interceptor", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lws3/y;Lws3/y;)V", "", "logAppOpen", "()V", "marketingLink", Constants.INBOX_MARKETING_CODE_DETAIL, "logCGPNotificationTap", "(Ljava/lang/String;Ljava/lang/String;)V", "", "queryParams", "logAppImpression", "(Ljava/util/Map;)V", "Lws3/y;", "getObserveOn", "()Lws3/y;", "getSubscribeOn", "domain", "Ljava/lang/String;", "getDomain", "()Ljava/lang/String;", "setDomain", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/services/ClientLogApi;", "clientLogApi$delegate", "Lkotlin/Lazy;", "getClientLogApi", "()Lcom/expedia/bookings/services/ClientLogApi;", "clientLogApi", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ClientLogServices implements SimpleEventLogger {

    /* renamed from: clientLogApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy clientLogApi;
    private String domain;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public ClientLogServices(@BexUrl(url = BexUrls.f49119E3) @NotNull final String endpoint, @NotNull final OkHttpClient okHttpClient, @NotNull final Interceptor interceptor, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.clientLogApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ClientLogServices.clientLogApi_delegate$lambda$0(this.f49129d, endpoint, okHttpClient, interceptor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClientLogApi clientLogApi_delegate$lambda$0(ClientLogServices clientLogServices, String str, OkHttpClient okHttpClient, Interceptor interceptor) {
        clientLogServices.domain = new URL(str).getHost();
        return (ClientLogApi) new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create(new C19428f().m53935c())).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(okHttpClient.newBuilder().addInterceptor(interceptor).build()).build().create(ClientLogApi.class);
    }

    private final ClientLogApi getClientLogApi() {
        Object value = this.clientLogApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ClientLogApi) value;
    }

    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    public final AbstractC80857y getObserveOn() {
        return this.observeOn;
    }

    @NotNull
    public final AbstractC80857y getSubscribeOn() {
        return this.subscribeOn;
    }

    @Override // com.expedia.bookings.tracking.SimpleEventLogger
    public void logAppImpression(@NotNull Map<String, String> queryParams) {
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        getClientLogApi().cgpSimpleAppImpressions(queryParams).observeOn(this.observeOn).subscribeOn(this.subscribeOn).subscribe(EmptyObserverKt.makeEmptyObserver());
    }

    @Override // com.expedia.bookings.tracking.SimpleEventLogger
    public void logAppOpen() {
        getClientLogApi().cgpSimpleAppOpens().enqueue(EmptyObserverKt.getEmptyResponseCallback());
    }

    @Override // com.expedia.bookings.tracking.SimpleEventLogger
    public void logCGPNotificationTap(@NotNull String marketingLink, String marketingCodeDetail) {
        Intrinsics.checkNotNullParameter(marketingLink, "marketingLink");
        getClientLogApi().cgpNotificationTap(marketingLink, marketingCodeDetail).enqueue(EmptyObserverKt.getEmptyResponseCallback());
    }

    public final void setDomain(String str) {
        this.domain = str;
    }
}
