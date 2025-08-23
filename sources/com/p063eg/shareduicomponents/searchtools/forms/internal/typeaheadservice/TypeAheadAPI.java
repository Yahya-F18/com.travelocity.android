package com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import tz2.InterfaceC74571c;

/* compiled from: TypeAheadAPI.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadAPI;", "", "<init>", "()V", "Ltz2/c;", "clientInfoProvider", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadDataSource;", "getApiService", "(Ltz2/c;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadDataSource;", "Lokhttp3/OkHttpClient;", "okhttpClient", "Lokhttp3/OkHttpClient;", "apiService", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadDataSource;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class TypeAheadAPI {
    public static final int $stable;

    @NotNull
    public static final TypeAheadAPI INSTANCE = new TypeAheadAPI();
    private static volatile TypeAheadDataSource apiService;

    @NotNull
    private static final OkHttpClient okhttpClient;

    static {
        OkHttpClient.Builder builderNewBuilder = new OkHttpClient().newBuilder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        okhttpClient = builderNewBuilder.connectTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).readTimeout(15L, timeUnit).build();
        $stable = 8;
    }

    private TypeAheadAPI() {
    }

    @NotNull
    public final TypeAheadDataSource getApiService(@NotNull InterfaceC74571c clientInfoProvider) {
        Intrinsics.checkNotNullParameter(clientInfoProvider, "clientInfoProvider");
        if (apiService == null) {
            synchronized (this) {
                try {
                    if (apiService == null) {
                        apiService = (TypeAheadDataSource) new Retrofit.Builder().baseUrl(clientInfoProvider.getPointOfSaleUrl()).client(okhttpClient).addConverterFactory(GsonConverterFactory.create()).build().create(TypeAheadDataSource.class);
                    }
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        TypeAheadDataSource typeAheadDataSource = apiService;
        Intrinsics.m123812g(typeAheadDataSource);
        return typeAheadDataSource;
    }
}
