package com.expedia.bookings.services.telemetry;

import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.services.EmptyObserverKt;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.config.C20116a;
import java.util.List;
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

/* compiled from: DefaultExternalTelemetryService.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B/\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/services/telemetry/DefaultExternalTelemetryService;", "", C20116a.f68531i, "", "okHttpClient", "Lokhttp3/OkHttpClient;", "interceptor", "Lokhttp3/Interceptor;", "cacheHeaderInterceptor", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lokhttp3/Interceptor;)V", "telemetryApi", "Lcom/expedia/bookings/services/telemetry/TelemetryApi;", "getTelemetryApi", "()Lcom/expedia/bookings/services/telemetry/TelemetryApi;", "telemetryApi$delegate", "Lkotlin/Lazy;", "logEvents", "", Key.EVENTS, "", "Lcom/expedia/bookings/services/telemetry/TelemetrySystemEvent;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DefaultExternalTelemetryService {

    /* renamed from: telemetryApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy telemetryApi;

    public DefaultExternalTelemetryService(@BexUrl(url = BexUrls.f49119E3) @NotNull final String endpoint, @NotNull final OkHttpClient okHttpClient, @NotNull final Interceptor interceptor, @BexInterceptor(BexInterceptors.CACHE_HEADER) @NotNull final Interceptor cacheHeaderInterceptor) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(cacheHeaderInterceptor, "cacheHeaderInterceptor");
        this.telemetryApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.telemetry.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DefaultExternalTelemetryService.telemetryApi_delegate$lambda$0(endpoint, okHttpClient, interceptor, cacheHeaderInterceptor);
            }
        });
    }

    private final TelemetryApi getTelemetryApi() {
        Object value = this.telemetryApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TelemetryApi) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TelemetryApi telemetryApi_delegate$lambda$0(String str, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2) {
        return (TelemetryApi) new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(okHttpClient.newBuilder().addInterceptor(interceptor).addInterceptor(interceptor2).build()).build().create(TelemetryApi.class);
    }

    public final void logEvents(@NotNull List<TelemetrySystemEvent> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        getTelemetryApi().reportBatchedSystemEvents(new TelemetrySystemEvents(events)).enqueue(EmptyObserverKt.getNoOpCallback());
    }
}
