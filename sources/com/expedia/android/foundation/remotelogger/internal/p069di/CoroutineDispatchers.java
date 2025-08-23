package com.expedia.android.foundation.remotelogger.internal.p069di;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;

/* compiled from: CoroutineDispatchers.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/di/CoroutineDispatchers;", "", "Lxv3/k0;", "mainDispatcher", "()Lxv3/k0;", "defaultDispatcher", "ioDispatcher", "unconfined", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface CoroutineDispatchers {
    @NotNull
    AbstractC84087k0 defaultDispatcher();

    @NotNull
    AbstractC84087k0 ioDispatcher();

    @NotNull
    AbstractC84087k0 mainDispatcher();

    @NotNull
    AbstractC84087k0 unconfined();
}
