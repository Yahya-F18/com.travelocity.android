package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzbaf implements Runnable {
    private final zzaug zza;

    public zzbaf(zzaug zzaugVar) {
        this.zza = zzaugVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaug zzaugVarZzb = this.zza.zzb();
        try {
            zza();
        } finally {
            this.zza.zzc(zzaugVarZzb);
        }
    }

    public abstract void zza();
}
