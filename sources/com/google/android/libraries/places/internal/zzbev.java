package com.google.android.libraries.places.internal;

import java.util.concurrent.Executor;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbev implements Executor {
    private Executor zza;
    private final zzbjx zzb;

    public zzbev(zzbjx zzbjxVar) {
        this.zzb = (zzbjx) C52609q.m165297r(zzbjxVar, "executorPool");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        zza().execute(runnable);
    }

    public final synchronized Executor zza() {
        try {
            if (this.zza == null) {
                this.zza = (Executor) C52609q.m165298s((Executor) this.zzb.zzb(), "%s.getObject()", this.zza);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.zza;
    }

    public final synchronized void zzb() {
        Executor executor = this.zza;
        if (executor != null) {
            this.zzb.zzc(executor);
            this.zza = null;
        }
    }
}
