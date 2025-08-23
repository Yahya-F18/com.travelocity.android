package com.p063eg.clickstream.dagger.modules;

import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.p063eg.clickstream.android.BuildConfig;
import com.p063eg.clickstream.android.ClickstreamApi;
import com.p063eg.clickstream.android.EventManagerApi;
import com.p063eg.clickstream.dagger.scopes.ClickstreamScope;
import com.p063eg.clickstream.debugger.DefaultEventValidator;
import com.p063eg.clickstream.debugger.EventValidator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: NetworkingModule.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/eg/clickstream/dagger/modules/NetworkingModule;", "", "<init>", "()V", "Lcom/google/gson/e;", "gson", "()Lcom/google/gson/e;", "", "baseUrl", "Lokhttp3/OkHttpClient;", "httpClient", "Lretrofit2/Retrofit;", "retrofit", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lcom/google/gson/e;)Lretrofit2/Retrofit;", "eventManagerRetrofit", "(Lokhttp3/OkHttpClient;Lcom/google/gson/e;)Lretrofit2/Retrofit;", "Lcom/eg/clickstream/android/ClickstreamApi;", "clickstreamApi", "(Lretrofit2/Retrofit;)Lcom/eg/clickstream/android/ClickstreamApi;", "Lcom/eg/clickstream/android/EventManagerApi;", "eventManagerApi", "(Lretrofit2/Retrofit;)Lcom/eg/clickstream/android/EventManagerApi;", "Lcom/eg/clickstream/debugger/DefaultEventValidator;", "validator", "Lcom/eg/clickstream/debugger/EventValidator;", "eventValidator", "(Lcom/eg/clickstream/debugger/DefaultEventValidator;)Lcom/eg/clickstream/debugger/EventValidator;", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class NetworkingModule {

    @NotNull
    public static final String CLICKSTREAM_GSON = "ClickstreamGson";

    @NotNull
    public static final String CLICKSTREAM_HTTP_CLIENT = "ClickstreamHttpClient";

    @NotNull
    public static final String CLICKSTREAM_RETROFIT = "ClickstreamRetrofit";

    @NotNull
    public static final String CLICKSTREAM_SUBDOMAIN = "ClickstreamSubdomain";
    public static final long CONNECT_TIMEOUT_MS = 15000;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EVENTMANAGER_RETROFIT = "EventManagerRetrofit";
    public static final long READ_TIMEOUT_MS = 15000;

    /* compiled from: NetworkingModule.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/eg/clickstream/dagger/modules/NetworkingModule$Companion;", "", "()V", "CLICKSTREAM_GSON", "", "CLICKSTREAM_HTTP_CLIENT", "CLICKSTREAM_RETROFIT", "CLICKSTREAM_SUBDOMAIN", "CONNECT_TIMEOUT_MS", "", "EVENTMANAGER_RETROFIT", "READ_TIMEOUT_MS", "defaultHttpClient", "Lokhttp3/OkHttpClient;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OkHttpClient defaultHttpClient() {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            OkHttpClient okHttpClientBuild = builder.connectTimeout(15000L, timeUnit).readTimeout(15000L, timeUnit).build();
            Intrinsics.checkNotNullExpressionValue(okHttpClientBuild, "build(...)");
            return okHttpClientBuild;
        }

        private Companion() {
        }
    }

    @ClickstreamScope
    @NotNull
    public final ClickstreamApi clickstreamApi(@NotNull Retrofit retrofit) throws SecurityException {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(ClickstreamApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ClickstreamApi) objCreate;
    }

    @ClickstreamScope
    @NotNull
    public final EventManagerApi eventManagerApi(@NotNull Retrofit retrofit) throws SecurityException {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(EventManagerApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (EventManagerApi) objCreate;
    }

    @ClickstreamScope
    @NotNull
    public final Retrofit eventManagerRetrofit(@NotNull OkHttpClient httpClient, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(BuildConfig.EVENTMANAGER_TEST_ENDPOINT).addConverterFactory(GsonConverterFactory.create(gson)).client(httpClient).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    @ClickstreamScope
    @NotNull
    public final EventValidator eventValidator(@NotNull DefaultEventValidator validator) {
        Intrinsics.checkNotNullParameter(validator, "validator");
        return validator;
    }

    @ClickstreamScope
    @NotNull
    public final C19427e gson() {
        C19427e c19427eM53935c = new C19428f().m53935c();
        Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
        return c19427eM53935c;
    }

    @ClickstreamScope
    @NotNull
    public final Retrofit retrofit(@NotNull String baseUrl, @NotNull OkHttpClient httpClient, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(baseUrl).addConverterFactory(GsonConverterFactory.create(gson)).client(httpClient).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }
}
