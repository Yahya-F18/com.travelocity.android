package com.google.android.libraries.places.internal;

import java.io.IOException;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbkl extends zzbkp {
    final /* synthetic */ zzbkq zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbkl(zzbkq zzbkqVar) {
        super(zzbkqVar, null);
        this.zza = zzbkqVar;
        int i14 = zzbom.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbkp
    public final void zza() throws IOException {
        int iZzm;
        zzbov zzbovVar = new zzbov();
        int i14 = zzbom.zza;
        synchronized (this.zza.zzd()) {
            zzbkq zzbkqVar = this.zza;
            zzbovVar.zzc(zzbkqVar.zze(), zzbkqVar.zze().zzi());
            this.zza.zzg(false);
            iZzm = this.zza.zzm();
        }
        this.zza.zzi().zzc(zzbovVar, zzbovVar.getZzb());
        synchronized (this.zza.zzd()) {
            zzbkq zzbkqVar2 = this.zza;
            zzbkqVar2.zzn(zzbkqVar2.zzm() - iZzm);
        }
    }
}
