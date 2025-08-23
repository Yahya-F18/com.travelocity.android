package com.expedia.bookings.androidcommon.stories;

import androidx.media3.datasource.InterfaceC4223a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesCacheImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/stories/StoriesCacheImpl;", "Lcom/expedia/bookings/androidcommon/stories/StoriesCache;", "Landroidx/media3/datasource/a$a;", "cacheDataSourceFactory", "<init>", "(Landroidx/media3/datasource/a$a;)V", "Landroidx/media3/datasource/a$a;", "getCacheDataSourceFactory", "()Landroidx/media3/datasource/a$a;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class StoriesCacheImpl implements StoriesCache {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC4223a.a cacheDataSourceFactory;

    public StoriesCacheImpl(@NotNull InterfaceC4223a.a cacheDataSourceFactory) {
        Intrinsics.checkNotNullParameter(cacheDataSourceFactory, "cacheDataSourceFactory");
        this.cacheDataSourceFactory = cacheDataSourceFactory;
    }

    @Override // com.expedia.bookings.androidcommon.stories.StoriesCache
    @NotNull
    public InterfaceC4223a.a getCacheDataSourceFactory() {
        return this.cacheDataSourceFactory;
    }
}
