package com.google.android.libraries.places.internal;

import java.util.Iterator;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdy implements zzbgd {
    final zzbac zza;
    boolean zzb = false;
    final /* synthetic */ zzbea zzc;

    public zzbdy(zzbea zzbeaVar, zzbac zzbacVar) {
        this.zzc = zzbeaVar;
        this.zza = zzbacVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbgd
    public final zzatc zza(zzatc zzatcVar) {
        Iterator it = this.zzc.zzp().iterator();
        if (!it.hasNext()) {
            return zzatcVar;
        }
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbgd
    public final void zzb() {
        this.zzc.zzo().zza(2, "READY");
        zzbdv zzbdvVar = new zzbdv(this);
        zzaya zzayaVarZzq = this.zzc.zzq();
        zzayaVarZzq.zzb(zzbdvVar);
        zzayaVarZzq.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzbgd
    public final void zzc(boolean z14) {
        this.zzc.zzj(this.zza, z14);
    }

    @Override // com.google.android.libraries.places.internal.zzbgd
    public final void zzd(zzaxs zzaxsVar) {
        this.zzc.zzo().zzb(2, "{0} SHUTDOWN with {1}", this.zza.zzc(), zzbea.zzM(zzaxsVar));
        this.zzb = true;
        zzbdw zzbdwVar = new zzbdw(this, zzaxsVar);
        zzaya zzayaVarZzq = this.zzc.zzq();
        zzayaVarZzq.zzb(zzbdwVar);
        zzayaVarZzq.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzbgd
    public final void zze() {
        C52609q.m165303x(this.zzb, "transportShutdown() must be called before transportTerminated().");
        this.zzc.zzo().zzb(2, "{0} Terminated", this.zza.zzc());
        this.zzc.zzn().zzg(this.zza);
        this.zzc.zzj(this.zza, false);
        Iterator it = this.zzc.zzp().iterator();
        if (it.hasNext()) {
            this.zza.zzf();
            throw null;
        }
        zzbea zzbeaVar = this.zzc;
        zzbdx zzbdxVar = new zzbdx(this);
        zzaya zzayaVarZzq = zzbeaVar.zzq();
        zzayaVarZzq.zzb(zzbdxVar);
        zzayaVarZzq.zza();
    }
}
