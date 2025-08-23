package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzkt {
    public static zzoo zza(zzadc zzadcVar) {
        zzom zzomVarZza = zzoo.zza();
        zzomVarZza.zzb(1);
        zzomVarZza.zza(zzadcVar);
        return (zzoo) zzomVarZza.zzx();
    }

    public static zzacv zzb(zzkn zzknVar, int i14, int i15, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        int i16 = zzknVar.zzc() + (-1) != 1 ? 2 : 4;
        int i17 = i15 == 3 ? 2 : 3;
        zzacv zzacvVarZza = zzadc.zza();
        zzop zzopVarZza = zzou.zza();
        zzopVarZza.zza(zzknVar.zza());
        zzopVarZza.zzb(zzknVar.zzb());
        zzacvVarZza.zza((zzou) zzopVarZza.zzx());
        zzacvVarZza.zzg(i14 == 2);
        zzacvVarZza.zzo(i14);
        zzacvVarZza.zzn(i16);
        zzacvVarZza.zzp(i17);
        zzacvVarZza.zzi("4.1.0");
        zzacvVarZza.zzl(zzbVar.zza());
        String strZzc = zzbVar.zzc();
        if (strZzc != null) {
            zzaao zzaaoVarZza = zzaap.zza();
            zzaaoVarZza.zza(strZzc);
            zzacvVarZza.zzk(zzaaoVarZza);
        }
        return zzacvVarZza;
    }
}
