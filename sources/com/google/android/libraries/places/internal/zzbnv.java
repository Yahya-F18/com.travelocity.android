package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbnv extends zzbnt {
    private final zzbns zza;
    private Object zzb;
    private boolean zzc;

    public zzbnv(zzbns zzbnsVar) {
        super(null);
        this.zzc = false;
        this.zza = zzbnsVar;
    }

    @Override // com.google.android.libraries.places.internal.zzatk
    public final void zzb(Object obj) {
        if (this.zzc) {
            throw new zzaxv(zzaxs.zzh.zze("More than one value received for unary call"), null);
        }
        this.zzb = obj;
        this.zzc = true;
    }

    @Override // com.google.android.libraries.places.internal.zzatk
    public final void zzc(zzaxs zzaxsVar, zzawq zzawqVar) {
        if (!zzaxsVar.zzj()) {
            this.zza.setException(new zzaxv(zzaxsVar, zzawqVar));
            return;
        }
        if (!this.zzc) {
            this.zza.setException(new zzaxv(zzaxs.zzh.zze("No value received for unary call"), zzawqVar));
        }
        this.zza.set(this.zzb);
    }

    @Override // com.google.android.libraries.places.internal.zzbnt
    public final void zze() {
        this.zza.zza().zzb(2);
    }

    @Override // com.google.android.libraries.places.internal.zzatk
    public final void zza(zzawq zzawqVar) {
    }
}
