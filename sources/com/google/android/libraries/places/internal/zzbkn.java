package com.google.android.libraries.places.internal;

import java.io.IOException;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbkn implements Runnable {
    final /* synthetic */ zzbkq zza;

    public zzbkn(zzbkq zzbkqVar) {
        this.zza = zzbkqVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        try {
            zzbkq zzbkqVar = this.zza;
            if (zzbkqVar.zzi() != null && zzbkqVar.zze().getZzb() > 0) {
                zzbkqVar.zzi().zzc(zzbkqVar.zze(), zzbkqVar.zze().getZzb());
            }
        } catch (IOException e14) {
            this.zza.zzf().zzg(e14);
        }
        try {
            zzbkq zzbkqVar2 = this.zza;
            if (zzbkqVar2.zzi() != null) {
                zzbkqVar2.zzi().close();
            }
        } catch (IOException e15) {
            this.zza.zzf().zzg(e15);
        }
        try {
            zzbkq zzbkqVar3 = this.zza;
            if (zzbkqVar3.zzj() != null) {
                zzbkqVar3.zzj().close();
            }
        } catch (IOException e16) {
            this.zza.zzf().zzg(e16);
        }
    }
}
