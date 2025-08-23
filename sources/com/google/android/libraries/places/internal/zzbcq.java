package com.google.android.libraries.places.internal;

import mm3.C52603k;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
class zzbcq extends zzaxe {
    private final zzaxe zza;

    public zzbcq(zzaxe zzaxeVar) {
        C52609q.m165297r(zzaxeVar, "delegate can not be null");
        this.zza = zzaxeVar;
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("delegate", this.zza).toString();
    }

    @Override // com.google.android.libraries.places.internal.zzaxe
    public final String zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzaxe
    public void zzb(zzaxa zzaxaVar) {
        this.zza.zzb(zzaxaVar);
    }

    @Override // com.google.android.libraries.places.internal.zzaxe
    public void zzc() {
        this.zza.zzc();
    }

    @Override // com.google.android.libraries.places.internal.zzaxe
    public final void zzd() {
        this.zza.zzd();
    }
}
