package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
public abstract class zzjk {
    private static volatile int zzd = 100;
    int zza;
    int zzb;
    zzjl zzc;
    private int zze;

    public static long zza(long j14) {
        return (-(j14 & 1)) ^ (j14 >>> 1);
    }

    public static int zze(int i14) {
        return (-(i14 & 1)) ^ (i14 >>> 1);
    }

    public abstract double zza() throws IOException;

    public abstract int zza(int i14) throws zzkp;

    public abstract float zzb() throws IOException;

    public abstract void zzb(int i14) throws zzkp;

    public abstract int zzc();

    public abstract void zzc(int i14);

    public abstract int zzd() throws IOException;

    public abstract boolean zzd(int i14) throws IOException;

    public abstract int zze() throws IOException;

    public abstract int zzf() throws IOException;

    public abstract int zzg() throws IOException;

    public abstract int zzh() throws IOException;

    public abstract int zzi() throws IOException;

    public abstract int zzj() throws IOException;

    public abstract long zzk() throws IOException;

    public abstract long zzl() throws IOException;

    public abstract long zzm() throws IOException;

    public abstract long zzn() throws IOException;

    public abstract long zzo() throws IOException;

    public abstract long zzp() throws IOException;

    public abstract zziy zzq() throws IOException;

    public abstract String zzr() throws IOException;

    public abstract String zzs() throws IOException;

    public abstract boolean zzt() throws IOException;

    public abstract boolean zzu() throws IOException;

    public final void zzv() throws zzkp {
        if (this.zza + this.zzb >= this.zze) {
            throw zzkp.zzh();
        }
    }

    private zzjk() {
        this.zze = zzd;
    }

    public static zzjk zza(byte[] bArr, int i14, int i15, boolean z14) {
        zzjj zzjjVar = new zzjj(bArr, i15);
        try {
            zzjjVar.zza(i15);
            return zzjjVar;
        } catch (zzkp e14) {
            throw new IllegalArgumentException(e14);
        }
    }
}
