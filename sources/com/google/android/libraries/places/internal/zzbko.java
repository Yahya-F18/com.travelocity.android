package com.google.android.libraries.places.internal;

import java.io.IOException;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbko extends zzbkt {
    final /* synthetic */ zzbkq zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbko(zzbkq zzbkqVar, zzbmu zzbmuVar) {
        super(zzbmuVar);
        this.zza = zzbkqVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbkt, com.google.android.libraries.places.internal.zzbmu
    public final void zza(zzbng zzbngVar) throws IOException {
        zzbkq zzbkqVar = this.zza;
        zzbkqVar.zzl(zzbkqVar.zzk() + 1);
        super.zza(zzbngVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbkt, com.google.android.libraries.places.internal.zzbmu
    public final void zzb(int i14, zzbmr zzbmrVar) throws IOException {
        zzbkq zzbkqVar = this.zza;
        zzbkqVar.zzl(zzbkqVar.zzk() + 1);
        super.zzb(i14, zzbmrVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbkt, com.google.android.libraries.places.internal.zzbmu
    public final void zzc(boolean z14, int i14, int i15) throws IOException {
        if (z14) {
            zzbkq zzbkqVar = this.zza;
            zzbkqVar.zzl(zzbkqVar.zzk() + 1);
        }
        super.zzc(z14, i14, i15);
    }
}
