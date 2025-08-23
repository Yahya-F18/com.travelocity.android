package com.p063eg.clickstream;

import androidx.work.C4904h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamWorkerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/eg/clickstream/ClickstreamWorkerFactory;", "Landroidx/work/h;", "Lcom/eg/clickstream/CachedWorkerDelegate;", "cachedWorkerDelegate", "<init>", "(Lcom/eg/clickstream/CachedWorkerDelegate;)V", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ClickstreamWorkerFactory extends C4904h {
    public ClickstreamWorkerFactory(@NotNull CachedWorkerDelegate cachedWorkerDelegate) {
        Intrinsics.checkNotNullParameter(cachedWorkerDelegate, "cachedWorkerDelegate");
        addFactory(new CachedEventWorkerFactory(cachedWorkerDelegate));
    }
}
