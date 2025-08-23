package com.google.android.libraries.places.internal;

import mm3.C52603k;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzbco implements zzbac {
    public final String toString() {
        return C52603k.m165256c(this).m165261d("delegate", zza()).toString();
    }

    public abstract zzbac zza();

    @Override // com.google.android.libraries.places.internal.zzbge
    public final Runnable zzap(zzbgd zzbgdVar) {
        zza().zzap(zzbgdVar);
        return null;
    }

    @Override // com.google.android.libraries.places.internal.zzazr
    public zzazo zzb(zzawu zzawuVar, zzawq zzawqVar, zzatg zzatgVar, zzats[] zzatsVarArr) {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzavl
    public final zzavg zzc() {
        return zza().zzc();
    }

    @Override // com.google.android.libraries.places.internal.zzbge
    public void zzd(zzaxs zzaxsVar) {
        zza().zzd(zzaxsVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbge
    public void zze(zzaxs zzaxsVar) {
        zza().zze(zzaxsVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbac
    public final zzatc zzf() {
        return zza().zzf();
    }
}
