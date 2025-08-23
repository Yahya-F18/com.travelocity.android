package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicInteger;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzazb extends zzbco {
    private final zzbac zza;
    private final AtomicInteger zzb = new AtomicInteger(-2147483647);
    private volatile zzaxs zzc;
    private zzaxs zzd;

    public zzazb(zzazc zzazcVar, zzbac zzbacVar, String str) {
        this.zza = (zzbac) C52609q.m165297r(zzbacVar, "delegate");
    }

    @Override // com.google.android.libraries.places.internal.zzbco
    public final zzbac zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbco, com.google.android.libraries.places.internal.zzazr
    public final zzazo zzb(zzawu zzawuVar, zzawq zzawqVar, zzatg zzatgVar, zzats[] zzatsVarArr) {
        return this.zzb.get() >= 0 ? new zzbck(this.zzc, zzazp.PROCESSED, zzatsVarArr) : this.zza.zzb(zzawuVar, zzawqVar, zzatgVar, zzatsVarArr);
    }

    @Override // com.google.android.libraries.places.internal.zzbco, com.google.android.libraries.places.internal.zzbge
    public final void zzd(zzaxs zzaxsVar) {
        C52609q.m165297r(zzaxsVar, "status");
        synchronized (this) {
            try {
                if (this.zzb.get() < 0) {
                    this.zzc = zzaxsVar;
                    this.zzb.addAndGet(Integer.MAX_VALUE);
                    if (this.zzb.get() != 0) {
                        return;
                    }
                    super.zzd(zzaxsVar);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbco, com.google.android.libraries.places.internal.zzbge
    public final void zze(zzaxs zzaxsVar) {
        C52609q.m165297r(zzaxsVar, "status");
        synchronized (this) {
            try {
                if (this.zzb.get() < 0) {
                    this.zzc = zzaxsVar;
                    this.zzb.addAndGet(Integer.MAX_VALUE);
                } else if (this.zzd != null) {
                    return;
                }
                if (this.zzb.get() != 0) {
                    this.zzd = zzaxsVar;
                } else {
                    super.zze(zzaxsVar);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
