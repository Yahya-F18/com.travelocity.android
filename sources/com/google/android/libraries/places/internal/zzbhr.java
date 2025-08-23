package com.google.android.libraries.places.internal;

import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbhr implements Runnable {
    final /* synthetic */ zzbht zza;

    public /* synthetic */ zzbhr(zzbht zzbhtVar, byte[] bArr) {
        this.zza = zzbhtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbht zzbhtVar = this.zza;
        byte[] bArr = null;
        if (!zzbhtVar.zzh()) {
            zzbhtVar.zzj(null);
            return;
        }
        long jZzg = zzbhtVar.zzg();
        long jZzc = zzbhtVar.zzc();
        if (jZzg - jZzc <= 0) {
            this.zza.zzi(false);
            this.zza.zzj(null);
            this.zza.zzf().run();
        } else {
            zzbht zzbhtVar2 = this.zza;
            zzbhtVar2.zzj(zzbhtVar2.zzd().schedule(new zzbhs(zzbhtVar2, bArr), zzbhtVar2.zzg() - jZzc, TimeUnit.NANOSECONDS));
        }
    }
}
