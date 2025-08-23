package com.expedia.bookings.sharedui;

import android.content.Context;
import com.expedia.bookings.server.EndpointProviderInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74582n;
import vz2.BatchingConfig;

/* compiled from: BEXExperienceApiProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011R\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/sharedui/BEXExperienceApiProvider;", "Ltz2/n;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Landroid/content/Context;", "context", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Landroid/content/Context;)V", "Lvz2/f;", "batchingConfig", "Lvz2/f;", "getBatchingConfig", "()Lvz2/f;", "", "url", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "", "inMemoryCacheMaxSizeBytes", "I", "getInMemoryCacheMaxSizeBytes", "()I", "diskCacheFileName", "getDiskCacheFileName", "", "enableAutoPersistedQueries", "Z", "getEnableAutoPersistedQueries", "()Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BEXExperienceApiProvider implements InterfaceC74582n {
    public static final int $stable = BatchingConfig.f322205d;

    @NotNull
    private final BatchingConfig batchingConfig;

    @NotNull
    private final String diskCacheFileName;
    private final boolean enableAutoPersistedQueries;
    private final int inMemoryCacheMaxSizeBytes;

    @NotNull
    private final String url;

    public BEXExperienceApiProvider(@NotNull EndpointProviderInterface endpointProvider, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        this.batchingConfig = new BatchingConfig(true, 50L, 10);
        this.url = endpointProvider.getGraphQLEndpointUrl();
        this.inMemoryCacheMaxSizeBytes = 10000000;
        this.diskCacheFileName = "shared-ui.db";
        this.enableAutoPersistedQueries = true;
    }

    @Override // tz2.InterfaceC74582n
    @NotNull
    public BatchingConfig getBatchingConfig() {
        return this.batchingConfig;
    }

    @Override // tz2.InterfaceC74582n
    @NotNull
    public String getDiskCacheFileName() {
        return this.diskCacheFileName;
    }

    @Override // tz2.InterfaceC74582n
    public boolean getEnableAutoPersistedQueries() {
        return this.enableAutoPersistedQueries;
    }

    @Override // tz2.InterfaceC74582n
    public int getInMemoryCacheMaxSizeBytes() {
        return this.inMemoryCacheMaxSizeBytes;
    }

    @Override // tz2.InterfaceC74582n
    @NotNull
    public String getUrl() {
        return this.url;
    }
}
