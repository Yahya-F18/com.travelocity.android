package com.google.android.gms.internal.auth;

import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
final class zzhg extends zzhi {
    public zzhg(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final double zza(Object obj, long j14) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j14));
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final float zzb(Object obj, long j14) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j14));
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final void zzc(Object obj, long j14, boolean z14) {
        if (zzhj.zza) {
            zzhj.zzi(obj, j14, z14);
        } else {
            zzhj.zzj(obj, j14, z14);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final void zzd(Object obj, long j14, double d14) {
        this.zza.putLong(obj, j14, Double.doubleToLongBits(d14));
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final void zze(Object obj, long j14, float f14) {
        this.zza.putInt(obj, j14, Float.floatToIntBits(f14));
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final boolean zzf(Object obj, long j14) {
        return zzhj.zza ? zzhj.zzq(obj, j14) : zzhj.zzr(obj, j14);
    }
}
