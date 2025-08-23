package com.google.android.gms.measurement.internal;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
final class zzhr implements com.google.android.gms.internal.measurement.zzv {
    private final /* synthetic */ zzhm zza;

    public zzhr(zzhm zzhmVar) {
        this.zza = zzhmVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void zza(com.google.android.gms.internal.measurement.zzs zzsVar, String str, List<String> list, boolean z14, boolean z15) throws IllegalStateException {
        int i14 = zzht.zza[zzsVar.ordinal()];
        zzgq zzgqVarZzp = i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? this.zza.zzj().zzp() : this.zza.zzj().zzq() : z14 ? this.zza.zzj().zzx() : !z15 ? this.zza.zzj().zzw() : this.zza.zzj().zzr() : z14 ? this.zza.zzj().zzo() : !z15 ? this.zza.zzj().zzm() : this.zza.zzj().zzg() : this.zza.zzj().zzc();
        int size = list.size();
        if (size == 1) {
            zzgqVarZzp.zza(str, list.get(0));
            return;
        }
        if (size == 2) {
            zzgqVarZzp.zza(str, list.get(0), list.get(1));
        } else if (size != 3) {
            zzgqVarZzp.zza(str);
        } else {
            zzgqVarZzp.zza(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
