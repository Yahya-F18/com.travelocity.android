package com.expedia.analytics.platformentry.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.analytics.platformentry.PlatformEntryApi;
import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.analytics.platformentry.PlatformEntryGlobalValuesProvider;
import com.expedia.analytics.platformentry.PlatformEntryService;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.telemetry.SystemEventLoggerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import ut3.C76443a;
import vs3.C78305b;
import ws3.AbstractC80857y;

/* compiled from: PlatformEntryModule.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0017H\u0007J\u0012\u0010\u0018\u001a\u00020\u00122\b\b\u0001\u0010\u0019\u001a\u00020\u001aH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/analytics/platformentry/dagger/PlatformEntryModule;", "", "<init>", "()V", "preferencesName", "", "providesPlatformEntryApi", "Lcom/expedia/analytics/platformentry/PlatformEntryApi;", "client", "Lokhttp3/OkHttpClient;", "interceptor", "Lokhttp3/Interceptor;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "providePlatformEntryService", "Lcom/expedia/analytics/platformentry/PlatformEntryService;", "platformEntryApi", "platformEntryGlobalValuesProvider", "Lcom/expedia/analytics/platformentry/PlatformEntryGlobalValuesProvider;", "logger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "providePlatformEntryDeeplinkDataCollector", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "Lcom/expedia/bookings/services/telemetry/SystemEventLoggerImpl;", "providePlatformEntryGlobalValuesProvider", "context", "Landroid/content/Context;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PlatformEntryModule {

    @NotNull
    private final String preferencesName = "PlatformEntryPreferences";

    @NotNull
    public final PlatformEntryDataCollector providePlatformEntryDeeplinkDataCollector(@NotNull SystemEventLoggerImpl logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        return new PlatformEntryDataCollector(logger);
    }

    @NotNull
    public final PlatformEntryGlobalValuesProvider providePlatformEntryGlobalValuesProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(this.preferencesName, 0);
        Intrinsics.m123812g(sharedPreferences);
        return new PlatformEntryGlobalValuesProvider(sharedPreferences);
    }

    @NotNull
    public final PlatformEntryService providePlatformEntryService(@NotNull PlatformEntryApi platformEntryApi, @NotNull PlatformEntryGlobalValuesProvider platformEntryGlobalValuesProvider, @NotNull SystemEventLogger logger) {
        Intrinsics.checkNotNullParameter(platformEntryApi, "platformEntryApi");
        Intrinsics.checkNotNullParameter(platformEntryGlobalValuesProvider, "platformEntryGlobalValuesProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new PlatformEntryService(platformEntryApi, platformEntryGlobalValuesProvider, abstractC80857yM245982b, abstractC80857yM239500d, logger);
    }

    @NotNull
    public final PlatformEntryApi providesPlatformEntryApi(@NotNull OkHttpClient client, @NotNull Interceptor interceptor, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Object objCreate = new Retrofit.Builder().baseUrl(endpointProvider.getE3EndpointUrl()).addConverterFactory(GsonConverterFactory.create()).client(client.newBuilder().addInterceptor(interceptor).build()).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).build().create(PlatformEntryApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PlatformEntryApi) objCreate;
    }
}
