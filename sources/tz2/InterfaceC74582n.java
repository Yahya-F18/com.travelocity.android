package tz2;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vz2.BatchingConfig;

/* compiled from: ExperienceApiProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Ltz2/n;", "", "", "getUrl", "()Ljava/lang/String;", "url", "Lvz2/f;", "getBatchingConfig", "()Lvz2/f;", "batchingConfig", "", "getInMemoryCacheMaxSizeBytes", "()I", "inMemoryCacheMaxSizeBytes", "getDiskCacheFileName", "diskCacheFileName", "", "getEnableAutoPersistedQueries", "()Z", "enableAutoPersistedQueries", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.n */
/* loaded from: classes2.dex */
public interface InterfaceC74582n {
    @NotNull
    BatchingConfig getBatchingConfig();

    @NotNull
    String getDiskCacheFileName();

    boolean getEnableAutoPersistedQueries();

    int getInMemoryCacheMaxSizeBytes();

    @NotNull
    String getUrl();
}
