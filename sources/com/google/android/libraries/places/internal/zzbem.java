package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbem implements Runnable {
    final /* synthetic */ zzbfs zza;

    public zzbem(zzbfs zzbfsVar) {
        this.zza = zzbfsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbfs zzbfsVar = this.zza;
        if (zzbfsVar.zzN()) {
            return;
        }
        zzbfsVar.zzO(true);
        this.zza.zzi();
    }
}
