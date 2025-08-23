package com.google.android.libraries.places.internal;

import java.util.LinkedHashSet;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfi implements Runnable {
    final /* synthetic */ zzbfl zza;
    final /* synthetic */ zzbfm zzb;

    public zzbfi(zzbfm zzbfmVar, zzbfl zzbflVar) {
        this.zza = zzbflVar;
        this.zzb = zzbfmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzb.zzf().get() != zzbfs.zzh) {
            this.zza.zzl();
            return;
        }
        zzbfm zzbfmVar = this.zzb;
        if (zzbfmVar.zza.zzH() == null) {
            zzbfmVar.zza.zzI(new LinkedHashSet());
            zzbfs zzbfsVar = this.zzb.zza;
            zzbfsVar.zzf.zza(zzbfsVar.zzJ(), true);
        }
        zzbfm zzbfmVar2 = this.zzb;
        zzbfmVar2.zza.zzH().add(this.zza);
    }
}
