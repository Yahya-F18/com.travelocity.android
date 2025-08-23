package com.expedia.bookings.dagger;

import android.content.Context;
import androidx.work.AbstractC4905h0;
import androidx.work.AbstractC4942j0;
import androidx.work.C4894c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p610t4.C71609a;

/* compiled from: WorkManagerModule.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/dagger/WorkManagerModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/work/h0;", "provideWorkManager", "(Landroid/content/Context;)Landroidx/work/h0;", "Lt4/a;", "impl", "Landroidx/work/j0;", "provideWorkerFactory", "(Lt4/a;)Landroidx/work/j0;", "workerFactory", "Landroidx/work/c;", "provideWorkManagerConfig", "(Landroidx/work/j0;)Landroidx/work/c;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class WorkManagerModule {
    public static final int $stable = 0;

    @NotNull
    public static final WorkManagerModule INSTANCE = new WorkManagerModule();

    private WorkManagerModule() {
    }

    @NotNull
    public final AbstractC4905h0 provideWorkManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC4905h0 abstractC4905h0M23405j = AbstractC4905h0.m23405j(context);
        Intrinsics.checkNotNullExpressionValue(abstractC4905h0M23405j, "getInstance(...)");
        return abstractC4905h0M23405j;
    }

    @NotNull
    public final C4894c provideWorkManagerConfig(@NotNull AbstractC4942j0 workerFactory) {
        Intrinsics.checkNotNullParameter(workerFactory, "workerFactory");
        return new C4894c.a().m23361p(workerFactory).m23346a();
    }

    @NotNull
    public final AbstractC4942j0 provideWorkerFactory(@NotNull C71609a impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
