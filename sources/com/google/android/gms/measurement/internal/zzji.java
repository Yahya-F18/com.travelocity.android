package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
abstract class zzji extends zzjf {
    private boolean zza;

    public zzji(zzic zzicVar) {
        super(zzicVar);
        this.zzu.zzac();
    }

    public final void zzad() {
        if (!zzag()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzae() {
        if (this.zza) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (zzh()) {
            return;
        }
        this.zzu.zzab();
        this.zza = true;
    }

    public final void zzaf() {
        if (this.zza) {
            throw new IllegalStateException("Can't initialize twice");
        }
        zzab();
        this.zzu.zzab();
        this.zza = true;
    }

    public final boolean zzag() {
        return this.zza;
    }

    public abstract boolean zzh();

    public void zzab() {
    }
}
