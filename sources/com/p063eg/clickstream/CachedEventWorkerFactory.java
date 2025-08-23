package com.p063eg.clickstream;

import android.content.Context;
import androidx.work.AbstractC4942j0;
import androidx.work.AbstractC4956u;
import androidx.work.WorkerParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CachedEventWorkerFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/eg/clickstream/CachedEventWorkerFactory;", "Landroidx/work/j0;", "Lcom/eg/clickstream/CachedWorkerDelegate;", "cachedWorkerDelegate", "<init>", "(Lcom/eg/clickstream/CachedWorkerDelegate;)V", "Landroid/content/Context;", "appContext", "", "workerClassName", "Landroidx/work/WorkerParameters;", "workerParameters", "Landroidx/work/u;", "createWorker", "(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/u;", "Lcom/eg/clickstream/CachedWorkerDelegate;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class CachedEventWorkerFactory extends AbstractC4942j0 {

    @NotNull
    private final CachedWorkerDelegate cachedWorkerDelegate;

    public CachedEventWorkerFactory(@NotNull CachedWorkerDelegate cachedWorkerDelegate) {
        Intrinsics.checkNotNullParameter(cachedWorkerDelegate, "cachedWorkerDelegate");
        this.cachedWorkerDelegate = cachedWorkerDelegate;
    }

    @Override // androidx.work.AbstractC4942j0
    public AbstractC4956u createWorker(@NotNull Context appContext, @NotNull String workerClassName, @NotNull WorkerParameters workerParameters) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        if (Intrinsics.m123810e(workerClassName, CachedEventWorker.class.getName())) {
            return new CachedEventWorker(appContext, workerParameters, this.cachedWorkerDelegate);
        }
        return null;
    }
}
