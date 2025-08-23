package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaze {
    private final zzbkd zza;
    private final zzbeg zzb = zzbeh.zza();
    private final zzbeg zzc = zzbeh.zza();
    private final zzbeg zzd = zzbeh.zza();
    private volatile long zze;

    public zzaze(zzbkd zzbkdVar) {
        this.zza = zzbkdVar;
    }

    public final void zza() {
        this.zzb.zza(1L);
        this.zze = this.zza.zza();
    }

    public final void zzb(boolean z14) {
        if (z14) {
            this.zzc.zza(1L);
        } else {
            this.zzd.zza(1L);
        }
    }
}
