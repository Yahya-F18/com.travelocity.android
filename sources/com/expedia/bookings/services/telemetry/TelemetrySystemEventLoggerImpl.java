package com.expedia.bookings.services.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.services.EmptyObserverKt;
import com.salesforce.marketingcloud.config.C20116a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: TelemetrySystemEventLoggerImpl.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001B7\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/services/telemetry/TelemetrySystemEventLoggerImpl;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", C20116a.f68531i, "", "okHttpClient", "Lokhttp3/OkHttpClient;", "interceptor", "Lokhttp3/Interceptor;", "cacheHeaderInterceptor", "systemEventLoggerMetadata", "Lcom/expedia/bookings/services/telemetry/SystemEventLoggerMetadata;", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lcom/expedia/bookings/services/telemetry/SystemEventLoggerMetadata;)V", "telemetryApi", "Lcom/expedia/bookings/services/telemetry/TelemetryApi;", "getTelemetryApi", "()Lcom/expedia/bookings/services/telemetry/TelemetryApi;", "telemetryApi$delegate", "Lkotlin/Lazy;", "log", "", "event", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "data", "", "error", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TelemetrySystemEventLoggerImpl implements SystemEventLogger {

    @NotNull
    private final SystemEventLoggerMetadata systemEventLoggerMetadata;

    /* renamed from: telemetryApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy telemetryApi;

    public TelemetrySystemEventLoggerImpl(@BexUrl(url = BexUrls.f49119E3) @NotNull final String endpoint, @NotNull final OkHttpClient okHttpClient, @NotNull final Interceptor interceptor, @BexInterceptor(BexInterceptors.CACHE_HEADER) @NotNull final Interceptor cacheHeaderInterceptor, @NotNull SystemEventLoggerMetadata systemEventLoggerMetadata) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(cacheHeaderInterceptor, "cacheHeaderInterceptor");
        Intrinsics.checkNotNullParameter(systemEventLoggerMetadata, "systemEventLoggerMetadata");
        this.systemEventLoggerMetadata = systemEventLoggerMetadata;
        this.telemetryApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.telemetry.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TelemetrySystemEventLoggerImpl.telemetryApi_delegate$lambda$0(endpoint, okHttpClient, interceptor, cacheHeaderInterceptor);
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

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger
    public void log(@NotNull SystemEvent event, @NotNull Map<String, String> data, Throwable error) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(data);
        linkedHashMap.putAll(this.systemEventLoggerMetadata.getMetadataForTelemetryEvent());
        if (error != null) {
            String localizedMessage = error.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = error.getClass().getName();
            }
            Intrinsics.m123812g(localizedMessage);
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new TelemetryEventInfo((String) entry.getKey(), (String) entry.getValue()));
        }
        getTelemetryApi().log(new DeprecatedTelemetrySystemEvent(event.getName(), event.getLevel().name(), arrayList)).enqueue(EmptyObserverKt.getNoOpCallback());
    }
}
