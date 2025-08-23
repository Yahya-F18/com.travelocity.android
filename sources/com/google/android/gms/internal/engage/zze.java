package com.google.android.gms.internal.engage;

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* loaded from: classes10.dex */
public abstract class zze implements Runnable {
    private final TaskCompletionSource zza;

    public zze() {
        this.zza = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            zza();
        } catch (Exception e14) {
            zzc(e14);
        }
    }

    public abstract void zza();

    public final TaskCompletionSource zzb() {
        return this.zza;
    }

    public final void zzc(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.zza;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    public zze(TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }
}
