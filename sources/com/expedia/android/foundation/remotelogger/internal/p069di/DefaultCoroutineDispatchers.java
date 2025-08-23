package com.expedia.android.foundation.remotelogger.internal.p069di;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.AbstractC84089k2;
import xv3.C84060e1;

/* compiled from: CoroutineDispatchers.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/di/DefaultCoroutineDispatchers;", "Lcom/expedia/android/foundation/remotelogger/internal/di/CoroutineDispatchers;", "<init>", "()V", "Lxv3/k2;", "mainDispatcher", "()Lxv3/k2;", "Lxv3/k0;", "defaultDispatcher", "()Lxv3/k0;", "ioDispatcher", "unconfined", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultCoroutineDispatchers implements CoroutineDispatchers {
    @Override // com.expedia.android.foundation.remotelogger.internal.p069di.CoroutineDispatchers
    @NotNull
    public AbstractC84087k0 defaultDispatcher() {
        return C84060e1.m264494a();
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.p069di.CoroutineDispatchers
    @NotNull
    public AbstractC84087k0 ioDispatcher() {
        return C84060e1.m264495b();
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.p069di.CoroutineDispatchers
    @NotNull
    public AbstractC84087k0 unconfined() {
        return C84060e1.m264497d();
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.p069di.CoroutineDispatchers
    @NotNull
    public AbstractC84089k2 mainDispatcher() {
        return C84060e1.m264496c();
    }
}
