package com.expedia.android.maps.externalConfig;

import com.expedia.android.maps.BuildConfig;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.protobuf.ProtoConverterFactory;

/* compiled from: TileServer.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\n"}, m122960d2 = {"TILE_SERVER_URL", "", "protoConverterFactory", "Lretrofit2/converter/protobuf/ProtoConverterFactory;", "getProtoConverterFactory", "()Lretrofit2/converter/protobuf/ProtoConverterFactory;", "createRetrofit", "Lretrofit2/Retrofit;", "timeout", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TileServerKt {

    @NotNull
    private static final String TILE_SERVER_URL = "https://www.expedia.com/eg-tile-server/v1/tilesets/";

    @NotNull
    private static final ProtoConverterFactory protoConverterFactory;

    static {
        ProtoConverterFactory protoConverterFactoryCreate = ProtoConverterFactory.create();
        Intrinsics.checkNotNullExpressionValue(protoConverterFactoryCreate, "create(...)");
        protoConverterFactory = protoConverterFactoryCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Retrofit createRetrofit(long j14) {
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(TILE_SERVER_URL).addConverterFactory(protoConverterFactory).client(new OkHttpClient.Builder().callTimeout(j14, TimeUnit.MILLISECONDS).build()).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    @NotNull
    public static final ProtoConverterFactory getProtoConverterFactory() {
        return protoConverterFactory;
    }
}
