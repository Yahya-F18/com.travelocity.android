package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzaym implements zzayp, zzbgf {
    private zzbag zzr;
    private final Object zzs = new Object();
    private final zzbki zzt;
    private final zzbgi zzu;
    private int zzv;
    private boolean zzw;
    private boolean zzx;
    private final int zzy;

    public zzaym(int i14, zzbjy zzbjyVar, zzbki zzbkiVar) {
        this.zzt = (zzbki) C52609q.m165297r(zzbkiVar, "transportTracer");
        zzbgi zzbgiVar = new zzbgi(this, zzatv.zza, i14, zzbjyVar, zzbkiVar);
        this.zzu = zzbgiVar;
        this.zzr = zzbgiVar;
        this.zzy = 32768;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final boolean zzv() {
        boolean z14;
        synchronized (this.zzs) {
            try {
                z14 = false;
                if (this.zzw && this.zzv < this.zzy && !this.zzx) {
                    z14 = true;
                }
            } finally {
            }
        }
        return z14;
    }

    private final void zzc() {
        boolean zZzv;
        synchronized (this.zzs) {
            zZzv = zzv();
        }
        if (zZzv) {
            zzh().zzd();
        }
    }

    public abstract zzbkb zzh();

    public final void zzl() {
        this.zzu.zzf(this);
        this.zzr = this.zzu;
    }

    public final void zzm(int i14) {
        this.zzr.zza(i14);
    }

    @Override // com.google.android.libraries.places.internal.zzbgf
    public final void zzn(zzbka zzbkaVar) {
        zzh().zzb(zzbkaVar);
    }

    public final void zzo(boolean z14) {
        zzbag zzbagVar = this.zzr;
        if (z14) {
            zzbagVar.close();
        } else {
            zzbagVar.zze();
        }
    }

    public final void zzp(zzbhm zzbhmVar) {
        try {
            this.zzr.zzd(zzbhmVar);
        } catch (Throwable th4) {
            zzE(th4);
        }
    }

    public final void zzq(zzauk zzaukVar) {
        this.zzr.zzb(zzaukVar);
    }

    public final void zzr() {
        C52609q.m165302w(zzh() != null);
        synchronized (this.zzs) {
            C52609q.m165303x(!this.zzw, "Already allocated");
            this.zzw = true;
        }
        zzc();
    }

    public final void zzs() {
        synchronized (this.zzs) {
            this.zzx = true;
        }
    }

    public final void zzt(int i14) {
        boolean z14;
        synchronized (this.zzs) {
            C52609q.m165303x(this.zzw, "onStreamAllocated was not called, but it seems the stream is active");
            int i15 = this.zzv;
            int i16 = this.zzy;
            int i17 = i15 - i14;
            this.zzv = i17;
            z14 = false;
            if (i15 >= i16 && i17 < i16) {
                z14 = true;
            }
        }
        if (z14) {
            zzc();
        }
    }

    public final zzbki zzu() {
        return this.zzt;
    }

    public final /* synthetic */ void zzw(int i14) {
        synchronized (this.zzs) {
            this.zzv += i14;
        }
    }

    public final /* synthetic */ zzbag zzx() {
        return this.zzr;
    }
}
