package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbgy {
    private final zzavy zza;
    private zzaub zzb;
    private boolean zzc = false;
    private zzauc zzd = zzauc.zza(zzaub.IDLE);

    public zzbgy(zzavy zzavyVar, zzaub zzaubVar) {
        this.zza = zzavyVar;
        this.zzb = zzaubVar;
    }

    public final zzavy zza() {
        return this.zza;
    }

    public final zzaub zzb() {
        return this.zzb;
    }

    public final boolean zzc() {
        return this.zzc;
    }

    public final /* synthetic */ void zzd(zzaub zzaubVar) {
        boolean z14;
        this.zzb = zzaubVar;
        if (zzaubVar == zzaub.READY || zzaubVar == zzaub.TRANSIENT_FAILURE) {
            z14 = true;
        } else if (zzaubVar != zzaub.IDLE) {
            return;
        } else {
            z14 = false;
        }
        this.zzc = z14;
    }

    public final /* synthetic */ zzaub zze() {
        return this.zzd.zzc();
    }

    public final /* synthetic */ zzavy zzf() {
        return this.zza;
    }

    public final /* synthetic */ zzaub zzg() {
        return this.zzb;
    }

    public final /* synthetic */ zzauc zzh() {
        return this.zzd;
    }

    public final /* synthetic */ void zzi(zzauc zzaucVar) {
        this.zzd = zzaucVar;
    }
}
