package com.expedia.bookings.work;

import androidx.work.AbstractC4956u;
import androidx.work.C4960y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneTimeWorkRequestBuilderSource.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/work/OneTimeWorkRequestBuilderProvider;", "Lcom/expedia/bookings/work/OneTimeWorkRequestBuilderSource;", "<init>", "()V", "Ljava/lang/Class;", "Landroidx/work/u;", "workerClass", "Landroidx/work/y$a;", "builder", "(Ljava/lang/Class;)Landroidx/work/y$a;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OneTimeWorkRequestBuilderProvider implements OneTimeWorkRequestBuilderSource {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.work.OneTimeWorkRequestBuilderSource
    @NotNull
    public C4960y.a builder(@NotNull Class<? extends AbstractC4956u> workerClass) {
        Intrinsics.checkNotNullParameter(workerClass, "workerClass");
        return new C4960y.a(workerClass);
    }
}
