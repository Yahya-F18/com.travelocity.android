package com.google.android.libraries.places.internal;

import mm3.C52603k;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
class zzbcp extends zzawg {
    private final zzawg zza;

    public zzbcp(zzawg zzawgVar) {
        this.zza = zzawgVar;
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("delegate", this.zza).toString();
    }

    @Override // com.google.android.libraries.places.internal.zzath
    public final zzatl zza(zzawu zzawuVar, zzatg zzatgVar) {
        return this.zza.zza(zzawuVar, zzatgVar);
    }

    @Override // com.google.android.libraries.places.internal.zzath
    public final String zzb() {
        return this.zza.zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzawg
    public zzawg zzd() {
        zzawg zzawgVar = this.zza;
        ((zzbfs) zzawgVar).zzg();
        return zzawgVar;
    }
}
