package com.expedia.android.maps.externalConfig;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TileServer.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/TileServerAPI;", "", "<init>", "()V", "tileServerService", "Lcom/expedia/android/maps/externalConfig/TileServerService;", "tileServerTimeout", "", "Ljava/lang/Long;", "getTileServerService", "timeout", "getTileServerService$com_expedia_android_maps", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TileServerAPI {
    private static TileServerService tileServerService;
    private static Long tileServerTimeout;

    @NotNull
    public static final TileServerAPI INSTANCE = new TileServerAPI();
    public static final int $stable = 8;

    private TileServerAPI() {
    }

    @NotNull
    public final TileServerService getTileServerService$com_expedia_android_maps(long timeout) {
        Long l14;
        if (tileServerService == null || (l14 = tileServerTimeout) == null || timeout != l14.longValue()) {
            tileServerTimeout = Long.valueOf(timeout);
            tileServerService = (TileServerService) TileServerKt.createRetrofit(timeout).create(TileServerService.class);
        }
        TileServerService tileServerService2 = tileServerService;
        Intrinsics.m123812g(tileServerService2);
        return tileServerService2;
    }
}
