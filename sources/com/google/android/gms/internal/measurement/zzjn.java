package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
public abstract class zzjn extends zziv {
    private static final Logger zzb = Logger.getLogger(zzjn.class.getName());
    private static final boolean zzc = zzmz.zzc();
    zzjp zza;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
    public static class zza extends IOException {
        public zza() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public zza(Throwable th4) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th4);
        }

        private zza(String str, Throwable th4) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th4);
        }

        public zza(int i14, int i15, int i16, Throwable th4) {
            this(i14, i15, i16, th4);
        }

        private zza(long j14, long j15, int i14, Throwable th4) {
            this(String.format(Locale.US, "Pos: %d, limit: %d, len: %d", Long.valueOf(j14), Long.valueOf(j15), Integer.valueOf(i14)), th4);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
    public static class zzb extends zzjn {
        private final byte[] zzb;
        private final int zzc;
        private int zzd;

        public zzb(byte[] bArr, int i14, int i15) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if (((bArr.length - i15) | i15) < 0) {
                throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i15)));
            }
            this.zzb = bArr;
            this.zzd = 0;
            this.zzc = i15;
        }

        private final void zzc(byte[] bArr, int i14, int i15) throws IOException {
            try {
                System.arraycopy(bArr, i14, this.zzb, this.zzd, i15);
                this.zzd += i15;
            } catch (IndexOutOfBoundsException e14) {
                throw new zza(this.zzd, this.zzc, i15, (Throwable) e14);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final int zza() {
            return this.zzc - this.zzd;
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzb(int i14, boolean z14) throws IOException {
            zzj(i14, 0);
            zza(z14 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzd(int i14, zziy zziyVar) throws IOException {
            zzj(1, 3);
            zzk(2, i14);
            zzc(3, zziyVar);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzf(int i14, long j14) throws IOException {
            zzj(i14, 1);
            zzf(j14);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzg(int i14, int i15) throws IOException {
            zzj(i14, 5);
            zzh(i15);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzh(int i14) throws IOException {
            int i15 = this.zzd;
            try {
                byte[] bArr = this.zzb;
                bArr[i15] = (byte) i14;
                bArr[i15 + 1] = (byte) (i14 >> 8);
                bArr[i15 + 2] = (byte) (i14 >> 16);
                bArr[i15 + 3] = i14 >> 24;
                this.zzd = i15 + 4;
            } catch (IndexOutOfBoundsException e14) {
                throw new zza(i15, this.zzc, 4, (Throwable) e14);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzi(int i14) throws IOException {
            if (i14 >= 0) {
                zzk(i14);
            } else {
                zzh(i14);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzj(int i14, int i15) throws IOException {
            zzk((i14 << 3) | i15);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzk(int i14, int i15) throws IOException {
            zzj(i14, 0);
            zzk(i15);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zza(byte b14) throws IOException {
            int i14 = this.zzd;
            try {
                int i15 = i14 + 1;
                try {
                    this.zzb[i14] = b14;
                    this.zzd = i15;
                } catch (IndexOutOfBoundsException e14) {
                    e = e14;
                    i14 = i15;
                    throw new zza(i14, this.zzc, 1, (Throwable) e);
                }
            } catch (IndexOutOfBoundsException e15) {
                e = e15;
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzb(byte[] bArr, int i14, int i15) throws IOException {
            zzk(i15);
            zzc(bArr, 0, i15);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzf(long j14) throws IOException {
            int i14 = this.zzd;
            try {
                byte[] bArr = this.zzb;
                bArr[i14] = (byte) j14;
                bArr[i14 + 1] = (byte) (j14 >> 8);
                bArr[i14 + 2] = (byte) (j14 >> 16);
                bArr[i14 + 3] = (byte) (j14 >> 24);
                bArr[i14 + 4] = (byte) (j14 >> 32);
                bArr[i14 + 5] = (byte) (j14 >> 40);
                bArr[i14 + 6] = (byte) (j14 >> 48);
                bArr[i14 + 7] = (byte) (j14 >> 56);
                this.zzd = i14 + 8;
            } catch (IndexOutOfBoundsException e14) {
                throw new zza(i14, this.zzc, 8, (Throwable) e14);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzk(int i14) throws IOException {
            int i15;
            int i16 = this.zzd;
            while ((i14 & (-128)) != 0) {
                try {
                    i15 = i16 + 1;
                    try {
                        this.zzb[i16] = (byte) (i14 | 128);
                        i14 >>>= 7;
                        i16 = i15;
                    } catch (IndexOutOfBoundsException e14) {
                        e = e14;
                        i16 = i15;
                        throw new zza(i16, this.zzc, 1, (Throwable) e);
                    }
                } catch (IndexOutOfBoundsException e15) {
                    e = e15;
                    throw new zza(i16, this.zzc, 1, (Throwable) e);
                }
            }
            i15 = i16 + 1;
            this.zzb[i16] = (byte) i14;
            this.zzd = i15;
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzc(int i14, zziy zziyVar) throws IOException {
            zzj(i14, 2);
            zzb(zziyVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzb(zziy zziyVar) throws IOException {
            zzk(zziyVar.zzb());
            zziyVar.zza(this);
        }

        @Override // com.google.android.gms.internal.measurement.zziv
        public final void zza(byte[] bArr, int i14, int i15) throws IOException {
            zzc(bArr, i14, i15);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzc(int i14, zzlm zzlmVar, zzme zzmeVar) throws IOException {
            zzj(i14, 2);
            zzk(((zzio) zzlmVar).zza(zzmeVar));
            zzmeVar.zza((zzme) zzlmVar, (zznl) this.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzb(int i14, zzlm zzlmVar) throws IOException {
            zzj(1, 3);
            zzk(2, i14);
            zzj(3, 2);
            zzc(zzlmVar);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzh(int i14, int i15) throws IOException {
            zzj(i14, 0);
            zzi(i15);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzc(zzlm zzlmVar) throws IOException {
            zzk(zzlmVar.zzcf());
            zzlmVar.zza(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzh(int i14, long j14) throws IOException {
            zzj(i14, 0);
            zzh(j14);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzb(int i14, String str) throws IOException {
            zzj(i14, 2);
            zzb(str);
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzh(long j14) throws IOException {
            int i14;
            int i15;
            int i16 = this.zzd;
            if (zzjn.zzc && zza() >= 10) {
                while ((j14 & (-128)) != 0) {
                    zzmz.zza(this.zzb, i16, (byte) (((int) j14) | 128));
                    j14 >>>= 7;
                    i16++;
                }
                i14 = i16 + 1;
                zzmz.zza(this.zzb, i16, (byte) j14);
            } else {
                while ((j14 & (-128)) != 0) {
                    try {
                        i15 = i16 + 1;
                    } catch (IndexOutOfBoundsException e14) {
                        e = e14;
                    }
                    try {
                        this.zzb[i16] = (byte) (((int) j14) | 128);
                        j14 >>>= 7;
                        i16 = i15;
                    } catch (IndexOutOfBoundsException e15) {
                        e = e15;
                        i16 = i15;
                        throw new zza(i16, this.zzc, 1, (Throwable) e);
                    }
                }
                i14 = i16 + 1;
                try {
                    this.zzb[i16] = (byte) j14;
                } catch (IndexOutOfBoundsException e16) {
                    e = e16;
                    i16 = i14;
                    throw new zza(i16, this.zzc, 1, (Throwable) e);
                }
            }
            this.zzd = i14;
        }

        @Override // com.google.android.gms.internal.measurement.zzjn
        public final void zzb(String str) throws IOException {
            int i14 = this.zzd;
            try {
                int iZzg = zzjn.zzg(str.length() * 3);
                int iZzg2 = zzjn.zzg(str.length());
                if (iZzg2 == iZzg) {
                    int i15 = i14 + iZzg2;
                    this.zzd = i15;
                    int iZza = zzna.zza(str, this.zzb, i15, zza());
                    this.zzd = i14;
                    zzk((iZza - i14) - iZzg2);
                    this.zzd = iZza;
                    return;
                }
                zzk(zzna.zza(str));
                this.zzd = zzna.zza(str, this.zzb, this.zzd, zza());
            } catch (zznd e14) {
                this.zzd = i14;
                zza(str, e14);
            } catch (IndexOutOfBoundsException e15) {
                throw new zza(e15);
            }
        }
    }

    public static int zza(double d14) {
        return 8;
    }

    public static int zzb(int i14) {
        return 4;
    }

    public static int zzc(long j14) {
        return 8;
    }

    public static int zzd(int i14) {
        return 4;
    }

    public static int zze(int i14, int i15) {
        return zzg(i14 << 3) + zzg(zzl(i15));
    }

    public static int zzf(int i14) {
        return zzg(i14 << 3);
    }

    public static int zzg(int i14) {
        return (352 - (Integer.numberOfLeadingZeros(i14) * 9)) >>> 6;
    }

    private static long zzi(long j14) {
        return (j14 >> 63) ^ (j14 << 1);
    }

    private static int zzl(int i14) {
        return (i14 >> 31) ^ (i14 << 1);
    }

    public abstract int zza();

    public abstract void zza(byte b14) throws IOException;

    public abstract void zzb(int i14, zzlm zzlmVar) throws IOException;

    public abstract void zzb(int i14, String str) throws IOException;

    public abstract void zzb(int i14, boolean z14) throws IOException;

    public abstract void zzb(zziy zziyVar) throws IOException;

    public abstract void zzb(String str) throws IOException;

    public abstract void zzb(byte[] bArr, int i14, int i15) throws IOException;

    public abstract void zzc(int i14, zziy zziyVar) throws IOException;

    public abstract void zzc(int i14, zzlm zzlmVar, zzme zzmeVar) throws IOException;

    public abstract void zzc(zzlm zzlmVar) throws IOException;

    public abstract void zzd(int i14, zziy zziyVar) throws IOException;

    public abstract void zzf(int i14, long j14) throws IOException;

    public abstract void zzf(long j14) throws IOException;

    public abstract void zzg(int i14, int i15) throws IOException;

    public abstract void zzh(int i14) throws IOException;

    public abstract void zzh(int i14, int i15) throws IOException;

    public abstract void zzh(int i14, long j14) throws IOException;

    public abstract void zzh(long j14) throws IOException;

    public abstract void zzi(int i14) throws IOException;

    public final void zzj(int i14) throws IOException {
        zzk(zzl(i14));
    }

    public abstract void zzj(int i14, int i15) throws IOException;

    public abstract void zzk(int i14) throws IOException;

    public abstract void zzk(int i14, int i15) throws IOException;

    private zzjn() {
    }

    public static int zza(float f14) {
        return 4;
    }

    public static int zzb(int i14, int i15) {
        return zzg(i14 << 3) + 4;
    }

    public static int zzd(int i14, int i15) {
        return zzg(i14 << 3) + 4;
    }

    public static int zzf(int i14, int i15) {
        return zzg(i14 << 3) + zzg(i15);
    }

    public final void zzg(int i14, long j14) throws IOException {
        zzh(i14, zzi(j14));
    }

    public final void zzi(int i14, int i15) throws IOException {
        zzk(i14, zzl(i15));
    }

    public static int zza(long j14) {
        return 8;
    }

    public static int zzb(int i14, long j14) {
        return zzg(i14 << 3) + zze(j14);
    }

    public static int zzc(int i14, int i15) {
        return zzg(i14 << 3) + zze(i15);
    }

    public static int zzd(int i14, long j14) {
        return zzg(i14 << 3) + zze(zzi(j14));
    }

    public static int zze(int i14) {
        return zzg(zzl(i14));
    }

    public final void zzg(long j14) throws IOException {
        zzh(zzi(j14));
    }

    public static int zza(boolean z14) {
        return 1;
    }

    public static int zze(int i14, long j14) {
        return zzg(i14 << 3) + zze(j14);
    }

    public static int zza(int i14, boolean z14) {
        return zzg(i14 << 3) + 1;
    }

    public static int zzb(long j14) {
        return zze(j14);
    }

    public static int zzc(int i14) {
        return zze(i14);
    }

    public static int zzd(long j14) {
        return zze(zzi(j14));
    }

    public static int zza(byte[] bArr) {
        int length = bArr.length;
        return zzg(length) + length;
    }

    public static int zzb(int i14, zzku zzkuVar) {
        int iZzg = zzg(i14 << 3);
        int iZza = zzkuVar.zza();
        return iZzg + zzg(iZza) + iZza;
    }

    public static int zzc(int i14, long j14) {
        return zzg(i14 << 3) + 8;
    }

    public static int zze(long j14) {
        return (640 - (Long.numberOfLeadingZeros(j14) * 9)) >>> 6;
    }

    public static int zza(int i14, zziy zziyVar) {
        int iZzg = zzg(i14 << 3);
        int iZzb = zziyVar.zzb();
        return iZzg + zzg(iZzb) + iZzb;
    }

    public static int zzb(int i14, zzlm zzlmVar, zzme zzmeVar) {
        return zzg(i14 << 3) + zza(zzlmVar, zzmeVar);
    }

    public static int zza(zziy zziyVar) {
        int iZzb = zziyVar.zzb();
        return zzg(iZzb) + iZzb;
    }

    public static int zzb(zzlm zzlmVar) {
        int iZzcf = zzlmVar.zzcf();
        return zzg(iZzcf) + iZzcf;
    }

    public static int zza(int i14, double d14) {
        return zzg(i14 << 3) + 8;
    }

    public static int zzb(int i14, zziy zziyVar) {
        return (zzg(8) << 1) + zzf(2, i14) + zza(3, zziyVar);
    }

    public static int zza(int i14, int i15) {
        return zzg(i14 << 3) + zze(i15);
    }

    public static int zza(int i14) {
        return zze(i14);
    }

    public static zzjn zzb(byte[] bArr) {
        return new zzb(bArr, 0, bArr.length);
    }

    public static int zza(int i14, long j14) {
        return zzg(i14 << 3) + 8;
    }

    public static int zza(int i14, float f14) {
        return zzg(i14 << 3) + 4;
    }

    public final void zzb() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    @Deprecated
    public static int zza(int i14, zzlm zzlmVar, zzme zzmeVar) {
        return (zzg(i14 << 3) << 1) + ((zzio) zzlmVar).zza(zzmeVar);
    }

    public final void zzb(boolean z14) throws IOException {
        zza(z14 ? (byte) 1 : (byte) 0);
    }

    @Deprecated
    public static int zza(zzlm zzlmVar) {
        return zzlmVar.zzcf();
    }

    public final void zzb(int i14, double d14) throws IOException {
        zzf(i14, Double.doubleToRawLongBits(d14));
    }

    public static int zza(int i14, zzku zzkuVar) {
        return (zzg(8) << 1) + zzf(2, i14) + zzb(3, zzkuVar);
    }

    public final void zzb(double d14) throws IOException {
        zzf(Double.doubleToRawLongBits(d14));
    }

    public final void zzb(int i14, float f14) throws IOException {
        zzg(i14, Float.floatToRawIntBits(f14));
    }

    public final void zzb(float f14) throws IOException {
        zzh(Float.floatToRawIntBits(f14));
    }

    public static int zza(zzku zzkuVar) {
        int iZza = zzkuVar.zza();
        return zzg(iZza) + iZza;
    }

    public static int zza(int i14, zzlm zzlmVar) {
        return (zzg(8) << 1) + zzf(2, i14) + zzg(24) + zzb(zzlmVar);
    }

    public static int zza(zzlm zzlmVar, zzme zzmeVar) {
        int iZza = ((zzio) zzlmVar).zza(zzmeVar);
        return zzg(iZza) + iZza;
    }

    public static int zza(int i14, String str) {
        return zzg(i14 << 3) + zza(str);
    }

    public static int zza(String str) {
        int length;
        try {
            length = zzna.zza(str);
        } catch (zznd unused) {
            length = str.getBytes(zzkj.zza).length;
        }
        return zzg(length) + length;
    }

    public final void zza(String str, zznd zzndVar) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzndVar);
        byte[] bytes = str.getBytes(zzkj.zza);
        try {
            zzk(bytes.length);
            zza(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e14) {
            throw new zza(e14);
        }
    }
}
