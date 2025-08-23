package com.google.android.libraries.places.internal;

import mm3.C52603k;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzbcn implements zzazq {
    public final String toString() {
        return C52603k.m165256c(this).m165261d("delegate", zze()).toString();
    }

    @Override // com.google.android.libraries.places.internal.zzazq
    public final void zza(zzawq zzawqVar) {
        zze().zza(zzawqVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbkb
    public final void zzb(zzbka zzbkaVar) {
        zze().zzb(zzbkaVar);
    }

    @Override // com.google.android.libraries.places.internal.zzazq
    public void zzc(zzaxs zzaxsVar, zzazp zzazpVar, zzawq zzawqVar) {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbkb
    public final void zzd() {
        zze().zzd();
    }

    public abstract zzazq zze();
}
