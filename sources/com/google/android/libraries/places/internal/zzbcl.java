package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbcl implements zzazr {
    final zzaxs zza;
    private final zzazp zzb;

    public zzbcl(zzaxs zzaxsVar, zzazp zzazpVar) {
        C52609q.m165284e(!zzaxsVar.zzj(), "error must not be OK");
        this.zza = zzaxsVar;
        this.zzb = zzazpVar;
    }

    @Override // com.google.android.libraries.places.internal.zzazr
    public final zzazo zzb(zzawu zzawuVar, zzawq zzawqVar, zzatg zzatgVar, zzats[] zzatsVarArr) {
        return new zzbck(this.zza, this.zzb, zzatsVarArr);
    }

    @Override // com.google.android.libraries.places.internal.zzavl
    public final zzavg zzc() {
        throw new UnsupportedOperationException("Not a real transport");
    }
}
