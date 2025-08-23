package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzaop extends zzaot {
    final byte[] zza;
    final int zzb;
    int zzc;
    int zzd;

    public zzaop(int i14) {
        super(null);
        if (i14 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i14, 20)];
        this.zza = bArr;
        this.zzb = bArr.length;
    }

    @Override // com.google.android.libraries.places.internal.zzaot
    public final int zzc() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    public final void zzd(byte b14) {
        byte[] bArr = this.zza;
        int i14 = this.zzc;
        bArr[i14] = b14;
        this.zzc = i14 + 1;
        this.zzd++;
    }

    public final void zze(int i14) {
        if (!zzaot.zzb) {
            while ((i14 & (-128)) != 0) {
                byte[] bArr = this.zza;
                int i15 = this.zzc;
                this.zzc = i15 + 1;
                bArr[i15] = (byte) (i14 | 128);
                this.zzd++;
                i14 >>>= 7;
            }
            byte[] bArr2 = this.zza;
            int i16 = this.zzc;
            this.zzc = i16 + 1;
            bArr2[i16] = (byte) i14;
            this.zzd++;
            return;
        }
        long j14 = this.zzc;
        while ((i14 & (-128)) != 0) {
            byte[] bArr3 = this.zza;
            int i17 = this.zzc;
            this.zzc = i17 + 1;
            zzasb.zzp(bArr3, i17, (byte) (i14 | 128));
            i14 >>>= 7;
        }
        byte[] bArr4 = this.zza;
        int i18 = this.zzc;
        this.zzc = i18 + 1;
        zzasb.zzp(bArr4, i18, (byte) i14);
        this.zzd += (int) (this.zzc - j14);
    }

    public final void zzf(long j14) {
        if (zzaot.zzb) {
            long j15 = this.zzc;
            while (true) {
                int i14 = (int) j14;
                if ((j14 & (-128)) == 0) {
                    byte[] bArr = this.zza;
                    int i15 = this.zzc;
                    this.zzc = i15 + 1;
                    zzasb.zzp(bArr, i15, (byte) i14);
                    this.zzd += (int) (this.zzc - j15);
                    return;
                }
                byte[] bArr2 = this.zza;
                int i16 = this.zzc;
                this.zzc = i16 + 1;
                zzasb.zzp(bArr2, i16, (byte) (i14 | 128));
                j14 >>>= 7;
            }
        } else {
            while (true) {
                int i17 = (int) j14;
                if ((j14 & (-128)) == 0) {
                    byte[] bArr3 = this.zza;
                    int i18 = this.zzc;
                    this.zzc = i18 + 1;
                    bArr3[i18] = (byte) i17;
                    this.zzd++;
                    return;
                }
                byte[] bArr4 = this.zza;
                int i19 = this.zzc;
                this.zzc = i19 + 1;
                bArr4[i19] = (byte) (i17 | 128);
                this.zzd++;
                j14 >>>= 7;
            }
        }
    }

    public final void zzg(int i14) {
        int i15 = this.zzc;
        byte[] bArr = this.zza;
        bArr[i15] = (byte) i14;
        bArr[i15 + 1] = (byte) (i14 >> 8);
        bArr[i15 + 2] = (byte) (i14 >> 16);
        bArr[i15 + 3] = (byte) (i14 >> 24);
        this.zzc = i15 + 4;
        this.zzd += 4;
    }

    public final void zzh(long j14) {
        int i14 = this.zzc;
        byte[] bArr = this.zza;
        bArr[i14] = (byte) j14;
        bArr[i14 + 1] = (byte) (j14 >> 8);
        bArr[i14 + 2] = (byte) (j14 >> 16);
        bArr[i14 + 3] = (byte) (j14 >> 24);
        bArr[i14 + 4] = (byte) (j14 >> 32);
        bArr[i14 + 5] = (byte) (j14 >> 40);
        bArr[i14 + 6] = (byte) (j14 >> 48);
        bArr[i14 + 7] = (byte) (j14 >> 56);
        this.zzc = i14 + 8;
        this.zzd += 8;
    }
}
