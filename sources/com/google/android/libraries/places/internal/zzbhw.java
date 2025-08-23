package com.google.android.libraries.places.internal;

import java.util.Collection;
import java.util.concurrent.Future;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbhw implements Runnable {
    final /* synthetic */ Collection zza;
    final /* synthetic */ zzbjb zzb;
    final /* synthetic */ Future zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ Future zze;
    final /* synthetic */ zzbjd zzf;

    public zzbhw(zzbjd zzbjdVar, Collection collection, zzbjb zzbjbVar, Future future, boolean z14, Future future2) {
        this.zza = collection;
        this.zzb = zzbjbVar;
        this.zzc = future;
        this.zzd = z14;
        this.zze = future2;
        this.zzf = zzbjdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (zzbjb zzbjbVar : this.zza) {
            if (zzbjbVar != this.zzb) {
                zzbjbVar.zza.zzl(zzbjd.zza);
            }
        }
        Future future = this.zzc;
        if (future != null) {
            future.cancel(false);
            if (!this.zzd && this.zzf.zzT().decrementAndGet() == Integer.MIN_VALUE) {
                zzbjd zzbjdVar = this.zzf;
                zzbhv zzbhvVar = new zzbhv(this);
                zzaya zzayaVar = (zzaya) zzbjdVar.zzE();
                zzayaVar.zzb(zzbhvVar);
                zzayaVar.zza();
            }
        }
        Future future2 = this.zze;
        if (future2 != null) {
            future2.cancel(false);
        }
        this.zzf.zzg();
    }
}
