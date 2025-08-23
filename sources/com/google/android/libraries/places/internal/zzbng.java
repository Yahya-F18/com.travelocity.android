package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbng {
    private int zza;
    private final int[] zzb = new int[10];

    public final zzbng zza(int i14, int i15, int i16) {
        if (i14 >= 10) {
            return this;
        }
        this.zza = (1 << i14) | this.zza;
        this.zzb[i14] = i16;
        return this;
    }

    public final boolean zzb(int i14) {
        return (this.zza & (1 << i14)) != 0;
    }

    public final int zzc(int i14) {
        return this.zzb[i14];
    }

    public final int zzd() {
        return Integer.bitCount(this.zza);
    }

    public final int zze() {
        if ((this.zza & 2) != 0) {
            return this.zzb[1];
        }
        return -1;
    }

    public final int zzf(int i14) {
        return (this.zza & 32) != 0 ? this.zzb[5] : i14;
    }
}
