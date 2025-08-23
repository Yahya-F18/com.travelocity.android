package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zzjj extends zzjk {
    private final byte[] zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    private final long zzaa() throws IOException {
        long j14;
        long j15;
        long j16;
        int i14 = this.zzg;
        int i15 = this.zze;
        if (i15 != i14) {
            byte[] bArr = this.zzd;
            int i16 = i14 + 1;
            byte b14 = bArr[i14];
            if (b14 >= 0) {
                this.zzg = i16;
                return b14;
            }
            if (i15 - i16 >= 9) {
                int i17 = i14 + 2;
                int i18 = (bArr[i16] << 7) ^ b14;
                if (i18 < 0) {
                    j14 = i18 ^ (-128);
                } else {
                    int i19 = i14 + 3;
                    int i24 = (bArr[i17] << 14) ^ i18;
                    if (i24 >= 0) {
                        j14 = i24 ^ 16256;
                        i17 = i19;
                    } else {
                        int i25 = i14 + 4;
                        int i26 = i24 ^ (bArr[i19] << 21);
                        if (i26 < 0) {
                            long j17 = (-2080896) ^ i26;
                            i17 = i25;
                            j14 = j17;
                        } else {
                            long j18 = i26;
                            i17 = i14 + 5;
                            long j19 = j18 ^ (bArr[i25] << 28);
                            if (j19 >= 0) {
                                j16 = 266354560;
                            } else {
                                int i27 = i14 + 6;
                                long j24 = j19 ^ (bArr[i17] << 35);
                                if (j24 < 0) {
                                    j15 = -34093383808L;
                                } else {
                                    i17 = i14 + 7;
                                    j19 = j24 ^ (bArr[i27] << 42);
                                    if (j19 >= 0) {
                                        j16 = 4363953127296L;
                                    } else {
                                        i27 = i14 + 8;
                                        j24 = j19 ^ (bArr[i17] << 49);
                                        if (j24 < 0) {
                                            j15 = -558586000294016L;
                                        } else {
                                            i17 = i14 + 9;
                                            long j25 = (j24 ^ (bArr[i27] << 56)) ^ 71499008037633920L;
                                            if (j25 < 0) {
                                                int i28 = i14 + 10;
                                                if (bArr[i17] >= 0) {
                                                    i17 = i28;
                                                }
                                            }
                                            j14 = j25;
                                        }
                                    }
                                }
                                j14 = j24 ^ j15;
                                i17 = i27;
                            }
                            j14 = j19 ^ j16;
                        }
                    }
                }
                this.zzg = i17;
                return j14;
            }
        }
        return zzm();
    }

    private final void zzab() {
        int i14 = this.zze + this.zzf;
        this.zze = i14;
        int i15 = i14 - this.zzh;
        int i16 = this.zzj;
        if (i15 <= i16) {
            this.zzf = 0;
            return;
        }
        int i17 = i15 - i16;
        this.zzf = i17;
        this.zze = i14 - i17;
    }

    private final byte zzw() throws IOException {
        int i14 = this.zzg;
        if (i14 == this.zze) {
            throw zzkp.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i14 + 1;
        return bArr[i14];
    }

    private final int zzx() throws IOException {
        int i14 = this.zzg;
        if (this.zze - i14 < 4) {
            throw zzkp.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i14 + 4;
        return (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24);
    }

    private final int zzy() throws IOException {
        int i14;
        int i15 = this.zzg;
        int i16 = this.zze;
        if (i16 != i15) {
            byte[] bArr = this.zzd;
            int i17 = i15 + 1;
            byte b14 = bArr[i15];
            if (b14 >= 0) {
                this.zzg = i17;
                return b14;
            }
            if (i16 - i17 >= 9) {
                int i18 = i15 + 2;
                int i19 = (bArr[i17] << 7) ^ b14;
                if (i19 < 0) {
                    i14 = i19 ^ (-128);
                } else {
                    int i24 = i15 + 3;
                    int i25 = (bArr[i18] << 14) ^ i19;
                    if (i25 >= 0) {
                        i14 = i25 ^ 16256;
                    } else {
                        int i26 = i15 + 4;
                        int i27 = i25 ^ (bArr[i24] << 21);
                        if (i27 < 0) {
                            i14 = (-2080896) ^ i27;
                        } else {
                            i24 = i15 + 5;
                            byte b15 = bArr[i26];
                            int i28 = (i27 ^ (b15 << 28)) ^ 266354560;
                            if (b15 < 0) {
                                i26 = i15 + 6;
                                if (bArr[i24] < 0) {
                                    i24 = i15 + 7;
                                    if (bArr[i26] < 0) {
                                        i26 = i15 + 8;
                                        if (bArr[i24] < 0) {
                                            i24 = i15 + 9;
                                            if (bArr[i26] < 0) {
                                                int i29 = i15 + 10;
                                                if (bArr[i24] >= 0) {
                                                    i18 = i29;
                                                    i14 = i28;
                                                }
                                            }
                                        }
                                    }
                                }
                                i14 = i28;
                            }
                            i14 = i28;
                        }
                        i18 = i26;
                    }
                    i18 = i24;
                }
                this.zzg = i18;
                return i14;
            }
        }
        return (int) zzm();
    }

    private final long zzz() throws IOException {
        int i14 = this.zzg;
        if (this.zze - i14 < 8) {
            throw zzkp.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i14 + 8;
        return ((bArr[i14 + 7] & 255) << 56) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48);
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzz());
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzx());
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzc() {
        return this.zzg - this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzd() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zze() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzf() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzg() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzh() throws IOException {
        return zzjk.zze(zzy());
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzi() throws IOException {
        if (zzt()) {
            this.zzi = 0;
            return 0;
        }
        int iZzy = zzy();
        this.zzi = iZzy;
        if ((iZzy >>> 3) != 0) {
            return iZzy;
        }
        throw zzkp.zzc();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzj() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final long zzk() throws IOException {
        return zzz();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final long zzl() throws IOException {
        return zzaa();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final long zzm() throws IOException {
        long j14 = 0;
        for (int i14 = 0; i14 < 64; i14 += 7) {
            j14 |= (r3 & Byte.MAX_VALUE) << i14;
            if ((zzw() & 128) == 0) {
                return j14;
            }
        }
        throw zzkp.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final long zzn() throws IOException {
        return zzz();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final long zzo() throws IOException {
        return zzjk.zza(zzaa());
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final long zzp() throws IOException {
        return zzaa();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @Override // com.google.android.gms.internal.measurement.zzjk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.zziy zzq() throws java.io.IOException {
        /*
            r3 = this;
            int r0 = r3.zzy()
            if (r0 <= 0) goto L19
            int r1 = r3.zze
            int r2 = r3.zzg
            int r1 = r1 - r2
            if (r0 > r1) goto L19
            byte[] r1 = r3.zzd
            com.google.android.gms.internal.measurement.zziy r1 = com.google.android.gms.internal.measurement.zziy.zza(r1, r2, r0)
            int r2 = r3.zzg
            int r2 = r2 + r0
            r3.zzg = r2
            return r1
        L19:
            if (r0 != 0) goto L1e
            com.google.android.gms.internal.measurement.zziy r3 = com.google.android.gms.internal.measurement.zziy.zza
            return r3
        L1e:
            if (r0 <= 0) goto L31
            int r1 = r3.zze
            int r2 = r3.zzg
            int r1 = r1 - r2
            if (r0 > r1) goto L31
            int r0 = r0 + r2
            r3.zzg = r0
            byte[] r3 = r3.zzd
            byte[] r3 = java.util.Arrays.copyOfRange(r3, r2, r0)
            goto L37
        L31:
            if (r0 > 0) goto L41
            if (r0 != 0) goto L3c
            byte[] r3 = com.google.android.gms.internal.measurement.zzkj.zzb
        L37:
            com.google.android.gms.internal.measurement.zziy r3 = com.google.android.gms.internal.measurement.zziy.zzb(r3)
            return r3
        L3c:
            com.google.android.gms.internal.measurement.zzkp r3 = com.google.android.gms.internal.measurement.zzkp.zzf()
            throw r3
        L41:
            com.google.android.gms.internal.measurement.zzkp r3 = com.google.android.gms.internal.measurement.zzkp.zzi()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjj.zzq():com.google.android.gms.internal.measurement.zziy");
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final String zzr() throws IOException {
        int iZzy = zzy();
        if (iZzy > 0) {
            int i14 = this.zze;
            int i15 = this.zzg;
            if (iZzy <= i14 - i15) {
                String str = new String(this.zzd, i15, iZzy, zzkj.zza);
                this.zzg += iZzy;
                return str;
            }
        }
        if (iZzy == 0) {
            return "";
        }
        if (iZzy < 0) {
            throw zzkp.zzf();
        }
        throw zzkp.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final String zzs() throws IOException {
        int iZzy = zzy();
        if (iZzy > 0) {
            int i14 = this.zze;
            int i15 = this.zzg;
            if (iZzy <= i14 - i15) {
                String strZzb = zzna.zzb(this.zzd, i15, iZzy);
                this.zzg += iZzy;
                return strZzb;
            }
        }
        if (iZzy == 0) {
            return "";
        }
        if (iZzy <= 0) {
            throw zzkp.zzf();
        }
        throw zzkp.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final boolean zzt() throws IOException {
        return this.zzg == this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final boolean zzu() throws IOException {
        return zzaa() != 0;
    }

    private zzjj(byte[] bArr, int i14, int i15, boolean z14) {
        super();
        this.zzj = Integer.MAX_VALUE;
        this.zzd = bArr;
        this.zze = i15 + i14;
        this.zzg = i14;
        this.zzh = i14;
    }

    private final void zzf(int i14) throws IOException {
        if (i14 >= 0) {
            int i15 = this.zze;
            int i16 = this.zzg;
            if (i14 <= i15 - i16) {
                this.zzg = i16 + i14;
                return;
            }
        }
        if (i14 >= 0) {
            throw zzkp.zzi();
        }
        throw zzkp.zzf();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zza(int i14) throws zzkp {
        if (i14 < 0) {
            throw zzkp.zzf();
        }
        int iZzc = i14 + zzc();
        if (iZzc < 0) {
            throw zzkp.zzg();
        }
        int i15 = this.zzj;
        if (iZzc > i15) {
            throw zzkp.zzi();
        }
        this.zzj = iZzc;
        zzab();
        return i15;
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final void zzb(int i14) throws zzkp {
        if (this.zzi != i14) {
            throw zzkp.zzb();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final void zzc(int i14) {
        this.zzj = i14;
        zzab();
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final boolean zzd(int i14) throws IOException {
        boolean zZzd;
        int i15 = i14 & 7;
        int i16 = 0;
        if (i15 == 0) {
            if (this.zze - this.zzg < 10) {
                while (i16 < 10) {
                    if (zzw() < 0) {
                        i16++;
                    }
                }
                throw zzkp.zze();
            }
            while (i16 < 10) {
                byte[] bArr = this.zzd;
                int i17 = this.zzg;
                this.zzg = i17 + 1;
                if (bArr[i17] < 0) {
                    i16++;
                }
            }
            throw zzkp.zze();
            return true;
        }
        if (i15 == 1) {
            zzf(8);
            return true;
        }
        if (i15 == 2) {
            zzf(zzy());
            return true;
        }
        if (i15 != 3) {
            if (i15 == 4) {
                if (this.zzb == 0) {
                    zzb(0);
                }
                return false;
            }
            if (i15 != 5) {
                throw zzkp.zza();
            }
            zzf(4);
            return true;
        }
        do {
            int iZzi = zzi();
            if (iZzi == 0) {
                break;
            }
            zzv();
            this.zzb++;
            zZzd = zzd(iZzi);
            this.zzb--;
        } while (zZzd);
        zzb(((i14 >>> 3) << 3) | 4);
        return true;
    }
}
