package com.expedia.bookings.dagger;

import com.expedia.bookings.egTrueValue.EGTrueValueApi;
import com.expedia.bookings.egTrueValue.EGTrueValueService;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: EGTrueValueModule.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/dagger/EGTrueValueModule;", "", "<init>", "()V", "provideEGTrueValueApi", "Lcom/expedia/bookings/egTrueValue/EGTrueValueApi;", "client", "Lokhttp3/OkHttpClient;", "retrofitBuilder", "Lretrofit2/Retrofit$Builder;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "provideEGTrueValueService", "Lcom/expedia/bookings/egTrueValue/EGTrueValueService;", "egTrueValueApi", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class EGTrueValueModule {
    public static final int $stable = 0;

    @NotNull
    public static final EGTrueValueModule INSTANCE = new EGTrueValueModule();

    private EGTrueValueModule() {
    }

    @NotNull
    public final EGTrueValueApi provideEGTrueValueApi(@NotNull OkHttpClient client, @NotNull Retrofit.Builder retrofitBuilder, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(retrofitBuilder, "retrofitBuilder");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Object objCreate = retrofitBuilder.baseUrl(endpointProvider.getE3EndpointUrl()).client(client.newBuilder().build()).addConverterFactory(GsonConverterFactory.create()).build().create(EGTrueValueApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (EGTrueValueApi) objCreate;
    }

    @NotNull
    public final EGTrueValueService provideEGTrueValueService(@NotNull EGTrueValueApi egTrueValueApi, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(egTrueValueApi, "egTrueValueApi");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        return new EGTrueValueService(egTrueValueApi, tnLEvaluator);
    }
}
