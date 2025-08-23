package com.expedia.android.foundation.remotelogger.internal.p069di;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutineDispatchersProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/di/CoroutineDispatchersProvider;", "", "()V", "coroutineDispatchers", "Lcom/expedia/android/foundation/remotelogger/internal/di/CoroutineDispatchers;", "getCoroutineDispatchers", "()Lcom/expedia/android/foundation/remotelogger/internal/di/CoroutineDispatchers;", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CoroutineDispatchersProvider {

    @NotNull
    public static final CoroutineDispatchersProvider INSTANCE = new CoroutineDispatchersProvider();

    @NotNull
    private static final CoroutineDispatchers coroutineDispatchers = new DefaultCoroutineDispatchers();

    private CoroutineDispatchersProvider() {
    }

    @NotNull
    public final CoroutineDispatchers getCoroutineDispatchers() {
        return coroutineDispatchers;
    }
}
