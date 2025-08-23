package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdo implements Runnable {
    final /* synthetic */ zzbac zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzbea zzc;

    public zzbdo(zzbea zzbeaVar, zzbac zzbacVar, boolean z14) {
        this.zza = zzbacVar;
        this.zzb = z14;
        this.zzc = zzbeaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zzz().zza(this.zza, this.zzb);
    }
}
