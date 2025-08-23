package com.expedia.bookings.work;

import androidx.work.AbstractC4956u;
import androidx.work.C4893b0;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PeriodicWorkRequestBuilderProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/work/PeriodicWorkRequestBuilderProvider;", "", "<init>", "()V", "Ljava/lang/Class;", "Landroidx/work/u;", "workerClass", "Ljava/time/Duration;", "repeatInterval", "Landroidx/work/b0$a;", "builder", "(Ljava/lang/Class;Ljava/time/Duration;)Landroidx/work/b0$a;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PeriodicWorkRequestBuilderProvider {
    public static final int $stable = 0;

    @NotNull
    public final C4893b0.a builder(@NotNull Class<? extends AbstractC4956u> workerClass, @NotNull Duration repeatInterval) {
        Intrinsics.checkNotNullParameter(workerClass, "workerClass");
        Intrinsics.checkNotNullParameter(repeatInterval, "repeatInterval");
        return new C4893b0.a(workerClass, repeatInterval);
    }
}
