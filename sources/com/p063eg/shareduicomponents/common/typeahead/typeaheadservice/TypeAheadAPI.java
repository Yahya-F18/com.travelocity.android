package com.p063eg.shareduicomponents.common.typeahead.typeaheadservice;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import tz2.InterfaceC74571c;

/* compiled from: TypeAheadAPI.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/TypeAheadAPI;", "", "<init>", "()V", "Ltz2/c;", "clientInfoProvider", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/TypeAheadDataSource;", "getApiService", "(Ltz2/c;Lokhttp3/OkHttpClient;)Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/TypeAheadDataSource;", "apiService", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/TypeAheadDataSource;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final class TypeAheadAPI {
    private static volatile TypeAheadDataSource apiService;

    @NotNull
    public static final TypeAheadAPI INSTANCE = new TypeAheadAPI();
    public static final int $stable = 8;

    private TypeAheadAPI() {
    }

    @NotNull
    public final TypeAheadDataSource getApiService(@NotNull InterfaceC74571c clientInfoProvider, @NotNull OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(clientInfoProvider, "clientInfoProvider");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        if (apiService == null) {
            synchronized (this) {
                try {
                    if (apiService == null) {
                        apiService = (TypeAheadDataSource) new Retrofit.Builder().baseUrl(clientInfoProvider.getPointOfSaleUrl()).client(okHttpClient).addConverterFactory(GsonConverterFactory.create()).build().create(TypeAheadDataSource.class);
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
