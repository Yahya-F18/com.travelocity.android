package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbel implements Runnable {
    final /* synthetic */ zzbfs zza;

    public zzbel(zzbfs zzbfsVar) {
        this.zza = zzbfsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzV().zza(2, "Entering SHUTDOWN state");
        this.zza.zzA().zza(zzaub.SHUTDOWN);
    }
}
