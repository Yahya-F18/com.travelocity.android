package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzatn extends zzath {
    private final zzath zza;
    private final zzatm zzb;

    public /* synthetic */ zzatn(zzath zzathVar, zzatm zzatmVar, byte[] bArr) {
        this.zza = zzathVar;
        this.zzb = (zzatm) C52609q.m165297r(zzatmVar, "interceptor");
    }

    @Override // com.google.android.libraries.places.internal.zzath
    public final zzatl zza(zzawu zzawuVar, zzatg zzatgVar) {
        return this.zzb.zza(zzawuVar, zzatgVar, this.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzath
    public final String zzb() {
        return this.zza.zzb();
    }
}
