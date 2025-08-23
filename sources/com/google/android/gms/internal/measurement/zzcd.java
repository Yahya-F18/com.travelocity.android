package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzcd extends zzcn {
    private String zza;
    private zzcq zzb;
    private zzcp zzc;
    private byte zzd;

    @Override // com.google.android.gms.internal.measurement.zzcn
    public final zzcn zza(zzcq zzcqVar) {
        if (zzcqVar == null) {
            throw new NullPointerException("Null fileChecks");
        }
        this.zzb = zzcqVar;
        return this;
    }

    public final zzcn zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzcn
    public final zzcn zza(zzcp zzcpVar) {
        if (zzcpVar != null) {
            this.zzc = zzcpVar;
            return this;
        }
        throw new NullPointerException("Null filePurpose");
    }

    @Override // com.google.android.gms.internal.measurement.zzcn
    public final zzcn zza(boolean z14) {
        this.zzd = (byte) (this.zzd | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzcn
    public final zzco zza() {
        if (this.zzd == 1 && this.zza != null && this.zzb != null && this.zzc != null) {
            return new zzce(this.zza, this.zzb, this.zzc);
        }
        StringBuilder sb4 = new StringBuilder();
        if (this.zza == null) {
            sb4.append(" fileOwner");
        }
        if ((1 & this.zzd) == 0) {
            sb4.append(" hasDifferentDmaOwner");
        }
        if (this.zzb == null) {
            sb4.append(" fileChecks");
        }
        if (this.zzc == null) {
            sb4.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:" + String.valueOf(sb4));
    }
}
