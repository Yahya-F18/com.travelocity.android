package com.google.android.libraries.places.internal;

import java.util.concurrent.ScheduledFuture;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaxz {
    private final zzaxy zza;
    private final ScheduledFuture zzb;

    public /* synthetic */ zzaxz(zzaxy zzaxyVar, ScheduledFuture scheduledFuture, byte[] bArr) {
        this.zza = (zzaxy) C52609q.m165297r(zzaxyVar, "runnable");
        this.zzb = (ScheduledFuture) C52609q.m165297r(scheduledFuture, "future");
    }

    public final void zza() {
        this.zza.zzb = true;
        this.zzb.cancel(false);
    }

    public final boolean zzb() {
        zzaxy zzaxyVar = this.zza;
        return (zzaxyVar.zzc || zzaxyVar.zzb) ? false : true;
    }
}
