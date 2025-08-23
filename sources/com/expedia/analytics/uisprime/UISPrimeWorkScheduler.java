package com.expedia.analytics.uisprime;

import androidx.work.AbstractC4905h0;
import androidx.work.C4898e;
import androidx.work.C4960y;
import androidx.work.EnumC4943k;
import androidx.work.EnumC4958w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeWorkScheduler.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/analytics/uisprime/UISPrimeWorkScheduler;", "", "Landroidx/work/h0;", "workManager", "<init>", "(Landroidx/work/h0;)V", "", "schedule", "()V", "Landroidx/work/h0;", "Landroidx/work/e;", "workmanagerConstraints", "Landroidx/work/e;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UISPrimeWorkScheduler {

    @NotNull
    private final AbstractC4905h0 workManager;

    @NotNull
    private final C4898e workmanagerConstraints;

    public UISPrimeWorkScheduler(@NotNull AbstractC4905h0 workManager) {
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        this.workManager = workManager;
        this.workmanagerConstraints = new C4898e.a().m23378b(EnumC4958w.CONNECTED).m23377a();
    }

    public final void schedule() {
        this.workManager.m23408a(UISPrimeOfflineWorkManager.WORK_NAME, EnumC4943k.KEEP, new C4960y.a(UISPrimeOfflineWorkManager.class).m23432j(this.workmanagerConstraints).m23426b()).mo23383a();
    }
}
