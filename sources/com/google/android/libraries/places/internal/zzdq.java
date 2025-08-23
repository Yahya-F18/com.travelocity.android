package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.InterfaceC19201i;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.concurrent.ExecutionException;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzdq implements InterfaceC19201i {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ InterfaceFutureC19207o zzb;
    final /* synthetic */ CancellationTokenSource zzc;

    public zzdq(TaskCompletionSource taskCompletionSource, InterfaceFutureC19207o interfaceFutureC19207o, CancellationTokenSource cancellationTokenSource) {
        this.zza = taskCompletionSource;
        this.zzb = interfaceFutureC19207o;
        this.zzc = cancellationTokenSource;
    }

    @Override // com.google.common.util.concurrent.InterfaceC19201i
    public final void onFailure(Throwable th4) {
        if (this.zzb.isCancelled()) {
            this.zzc.cancel();
        } else if (th4 instanceof Exception) {
            this.zza.setException((Exception) th4);
        } else {
            this.zza.setException(new ExecutionException(th4));
        }
    }

    @Override // com.google.common.util.concurrent.InterfaceC19201i
    public final void onSuccess(Object obj) {
        this.zza.setResult(obj);
    }
}
