package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbki {
    private static final zzbkg zza = new zzbkg(zzbkd.zza);
    private final zzbkd zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private long zzf;
    private final zzbeg zzg;
    private volatile long zzh;

    public zzbki() {
        this.zzg = zzbeh.zza();
        this.zzb = zzbkd.zza;
    }

    public static zzbkg zze() {
        return zza;
    }

    public final void zza() {
        this.zzc++;
        this.zzb.zza();
    }

    public final void zzb(boolean z14) {
        if (z14) {
            this.zzd++;
        } else {
            this.zze++;
        }
    }

    public final void zzc(int i14) {
        if (i14 == 0) {
            return;
        }
        this.zzf += i14;
        this.zzb.zza();
    }

    public final void zzd() {
        this.zzg.zza(1L);
        this.zzh = this.zzb.zza();
    }

    public /* synthetic */ zzbki(zzbkd zzbkdVar, byte[] bArr) {
        this.zzg = zzbeh.zza();
        this.zzb = zzbkdVar;
    }
}
