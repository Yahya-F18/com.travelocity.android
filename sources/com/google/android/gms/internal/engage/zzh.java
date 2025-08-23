package com.google.android.gms.internal.engage;

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* loaded from: classes10.dex */
final class zzh extends zze {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ zze zzb;
    final /* synthetic */ zzo zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzh(zzo zzoVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, zze zzeVar) {
        super(taskCompletionSource);
        this.zza = taskCompletionSource2;
        this.zzb = zzeVar;
        this.zzc = zzoVar;
    }

    @Override // com.google.android.gms.internal.engage.zze
    public final void zza() {
        synchronized (this.zzc.zzg) {
            try {
                zzo.zzo(this.zzc, this.zza);
                if (this.zzc.zzl.getAndIncrement() > 0) {
                    this.zzc.zzc.zzc("Already connected to the service.", new Object[0]);
                }
                zzo.zzq(this.zzc, this.zzb);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
