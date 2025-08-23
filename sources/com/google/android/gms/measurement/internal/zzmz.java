package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzmz implements Runnable {
    private final /* synthetic */ zzlw zza;
    private final /* synthetic */ zzme zzb;

    public zzmz(zzme zzmeVar, zzlw zzlwVar) {
        this.zza = zzlwVar;
        this.zzb = zzmeVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        zzfz zzfzVar = this.zzb.zzb;
        if (zzfzVar == null) {
            this.zzb.zzj().zzg().zza("Failed to send current screen to service");
            return;
        }
        try {
            zzlw zzlwVar = this.zza;
            if (zzlwVar == null) {
                zzfzVar.zza(0L, (String) null, (String) null, this.zzb.zza().getPackageName());
            } else {
                zzfzVar.zza(zzlwVar.zzc, zzlwVar.zza, zzlwVar.zzb, this.zzb.zza().getPackageName());
            }
            this.zzb.zzar();
        } catch (RemoteException e14) {
            this.zzb.zzj().zzg().zza("Failed to send current screen to the service", e14);
        }
    }
}
