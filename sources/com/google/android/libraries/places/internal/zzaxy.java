package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaxy implements Runnable {
    final Runnable zza;
    boolean zzb;
    boolean zzc;

    public zzaxy(Runnable runnable) {
        this.zza = (Runnable) C52609q.m165297r(runnable, "task");
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzb) {
            return;
        }
        this.zzc = true;
        this.zza.run();
    }
}
