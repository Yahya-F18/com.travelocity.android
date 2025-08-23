package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbny implements zzatm {
    private final zzawq zza;

    public zzbny(zzawq zzawqVar) {
        this.zza = (zzawq) C52609q.m165297r(zzawqVar, "extraHeaders");
    }

    @Override // com.google.android.libraries.places.internal.zzatm
    public final zzatl zza(zzawu zzawuVar, zzatg zzatgVar, zzath zzathVar) {
        return new zzbnx(this, zzathVar.zza(zzawuVar, zzatgVar));
    }

    public final /* synthetic */ zzawq zzb() {
        return this.zza;
    }
}
