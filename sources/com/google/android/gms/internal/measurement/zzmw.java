package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zzmw extends zzmu<zzmx, zzmx> {
    @Override // com.google.android.gms.internal.measurement.zzmu
    public final boolean zza(zzmf zzmfVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ int zzb(zzmx zzmxVar) {
        return zzmxVar.zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ zzmx zzc(Object obj) {
        zzmx zzmxVar = ((zzkg) obj).zzb;
        if (zzmxVar != zzmx.zzc()) {
            return zzmxVar;
        }
        zzmx zzmxVarZzd = zzmx.zzd();
        zza(obj, zzmxVarZzd);
        return zzmxVarZzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ zzmx zzd(Object obj) {
        return ((zzkg) obj).zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ zzmx zze(zzmx zzmxVar) {
        zzmx zzmxVar2 = zzmxVar;
        zzmxVar2.zze();
        return zzmxVar2;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final void zzf(Object obj) {
        ((zzkg) obj).zzb.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ int zza(zzmx zzmxVar) {
        return zzmxVar.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zzb(zzmx zzmxVar, int i14, long j14) {
        zzmxVar.zza(i14 << 3, Long.valueOf(j14));
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ zzmx zza(zzmx zzmxVar, zzmx zzmxVar2) {
        zzmx zzmxVar3 = zzmxVar;
        zzmx zzmxVar4 = zzmxVar2;
        if (zzmx.zzc().equals(zzmxVar4)) {
            return zzmxVar3;
        }
        if (zzmx.zzc().equals(zzmxVar3)) {
            return zzmx.zza(zzmxVar3, zzmxVar4);
        }
        return zzmxVar3.zza(zzmxVar4);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zzb(Object obj, zzmx zzmxVar) {
        zza(obj, zzmxVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zzc(Object obj, zzmx zzmxVar) {
        zza(obj, zzmxVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zzb(zzmx zzmxVar, zznl zznlVar) throws IOException {
        zzmxVar.zzb(zznlVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ zzmx zza() {
        return zzmx.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zza(zzmx zzmxVar, int i14, int i15) {
        zzmxVar.zza((i14 << 3) | 5, Integer.valueOf(i15));
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zza(zzmx zzmxVar, int i14, long j14) {
        zzmxVar.zza((i14 << 3) | 1, Long.valueOf(j14));
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zza(zzmx zzmxVar, int i14, zzmx zzmxVar2) {
        zzmxVar.zza((i14 << 3) | 3, zzmxVar2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zza(zzmx zzmxVar, int i14, zziy zziyVar) {
        zzmxVar.zza((i14 << 3) | 2, zziyVar);
    }

    private static void zza(Object obj, zzmx zzmxVar) {
        ((zzkg) obj).zzb = zzmxVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final /* synthetic */ void zza(zzmx zzmxVar, zznl zznlVar) throws IOException {
        zzmxVar.zza(zznlVar);
    }
}
