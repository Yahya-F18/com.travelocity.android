package com.google.android.libraries.places.internal;

import java.io.IOException;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbkm extends zzbkp {
    final /* synthetic */ zzbkq zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbkm(zzbkq zzbkqVar) {
        super(zzbkqVar, null);
        this.zza = zzbkqVar;
        int i14 = zzbom.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbkp
    public final void zza() throws IOException {
        zzbov zzbovVar = new zzbov();
        int i14 = zzbom.zza;
        synchronized (this.zza.zzd()) {
            zzbkq zzbkqVar = this.zza;
            zzbovVar.zzc(zzbkqVar.zze(), zzbkqVar.zze().getZzb());
            this.zza.zzh(false);
        }
        this.zza.zzi().zzc(zzbovVar, zzbovVar.getZzb());
        this.zza.zzi().flush();
    }
}
