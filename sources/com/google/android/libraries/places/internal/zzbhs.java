package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbhs implements Runnable {
    final /* synthetic */ zzbht zza;

    public /* synthetic */ zzbhs(zzbht zzbhtVar, byte[] bArr) {
        this.zza = zzbhtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbht zzbhtVar = this.zza;
        zzbhr zzbhrVar = new zzbhr(zzbhtVar, null);
        zzaya zzayaVar = (zzaya) zzbhtVar.zze();
        zzayaVar.zzb(zzbhrVar);
        zzayaVar.zza();
    }
}
