package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaom extends zzaon {
    private final InputStream zzf;
    private final byte[] zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    public /* synthetic */ zzaom(InputStream inputStream, int i14, byte[] bArr) {
        super(null);
        this.zzm = Integer.MAX_VALUE;
        byte[] bArr2 = zzapy.zzb;
        this.zzf = inputStream;
        this.zzg = new byte[4096];
        this.zzh = 0;
        this.zzj = 0;
        this.zzl = 0;
    }

    private final void zzJ() {
        int i14 = this.zzh + this.zzi;
        this.zzh = i14;
        int i15 = this.zzl + i14;
        int i16 = this.zzm;
        if (i15 <= i16) {
            this.zzi = 0;
            return;
        }
        int i17 = i15 - i16;
        this.zzi = i17;
        this.zzh = i14 - i17;
    }

    private final void zzK(int i14) throws IOException {
        if (zzL(i14)) {
            return;
        }
        if (i14 <= (this.zzc - this.zzl) - this.zzj) {
            throw new zzaqa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zzaqa("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    private final boolean zzL(int i14) throws IOException {
        int i15 = this.zzj;
        int i16 = i15 + i14;
        int i17 = this.zzh;
        if (i16 <= i17) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(i14).length() + 66);
            sb4.append("refillBuffer() called when ");
            sb4.append(i14);
            sb4.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb4.toString());
        }
        int i18 = this.zzc;
        int i19 = this.zzl;
        if (i14 > (i18 - i19) - i15 || i19 + i15 + i14 > this.zzm) {
            return false;
        }
        if (i15 > 0) {
            if (i17 > i15) {
                byte[] bArr = this.zzg;
                System.arraycopy(bArr, i15, bArr, 0, i17 - i15);
            }
            i19 = this.zzl + i15;
            this.zzl = i19;
            i17 = this.zzh - i15;
            this.zzh = i17;
            this.zzj = 0;
        }
        try {
            int i24 = this.zzf.read(this.zzg, i17, Math.min(4096 - i17, (this.zzc - i19) - i17));
            if (i24 != 0 && i24 >= -1 && i24 <= 4096) {
                if (i24 <= 0) {
                    return false;
                }
                this.zzh += i24;
                zzJ();
                if (this.zzh >= i14) {
                    return true;
                }
                return zzL(i14);
            }
            String strValueOf = String.valueOf(this.zzf.getClass());
            StringBuilder sb5 = new StringBuilder(strValueOf.length() + 39 + String.valueOf(i24).length() + 41);
            sb5.append(strValueOf);
            sb5.append("#read(byte[]) returned invalid result: ");
            sb5.append(i24);
            sb5.append("\nThe InputStream implementation is buggy.");
            throw new IllegalStateException(sb5.toString());
        } catch (zzaqa e14) {
            e14.zza();
            throw e14;
        }
    }

    private final byte[] zzM(int i14, boolean z14) throws IOException {
        byte[] bArrZzN = zzN(i14);
        if (bArrZzN != null) {
            return bArrZzN;
        }
        int i15 = this.zzj;
        int i16 = this.zzh;
        int i17 = i16 - i15;
        this.zzl += i16;
        this.zzj = 0;
        this.zzh = 0;
        List<byte[]> listZzO = zzO(i14 - i17);
        byte[] bArr = new byte[i14];
        System.arraycopy(this.zzg, i15, bArr, 0, i17);
        for (byte[] bArr2 : listZzO) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i17, length);
            i17 += length;
        }
        return bArr;
    }

    private final byte[] zzN(int i14) throws IOException {
        if (i14 == 0) {
            return zzapy.zzb;
        }
        int i15 = this.zzl;
        int i16 = this.zzj;
        int i17 = i15 + i16 + i14;
        if (i17 - this.zzc > 0) {
            throw new zzaqa("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i18 = this.zzm;
        if (i17 > i18) {
            zzC((i18 - i15) - i16);
            throw new zzaqa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i19 = this.zzh - i16;
        int i24 = i14 - i19;
        if (i24 >= 4096) {
            try {
                if (i24 > this.zzf.available()) {
                    return null;
                }
            } catch (zzaqa e14) {
                e14.zza();
                throw e14;
            }
        }
        byte[] bArr = new byte[i14];
        System.arraycopy(this.zzg, this.zzj, bArr, 0, i19);
        this.zzl += this.zzh;
        this.zzj = 0;
        this.zzh = 0;
        while (i19 < i14) {
            try {
                int i25 = this.zzf.read(bArr, i19, i14 - i19);
                if (i25 == -1) {
                    throw new zzaqa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.zzl += i25;
                i19 += i25;
            } catch (zzaqa e15) {
                e15.zza();
                throw e15;
            }
        }
        return bArr;
    }

    private final List zzO(int i14) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i14 > 0) {
            int iMin = Math.min(i14, 4096);
            byte[] bArr = new byte[iMin];
            int i15 = 0;
            while (i15 < iMin) {
                int i16 = this.zzf.read(bArr, i15, iMin - i15);
                if (i16 == -1) {
                    throw new zzaqa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.zzl += i16;
                i15 += i16;
            }
            i14 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final boolean zzA() throws IOException {
        return this.zzj == this.zzh && !zzL(1);
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final int zzB() {
        return this.zzl + this.zzj;
    }

    public final void zzC(int i14) throws IOException {
        int i15 = this.zzh;
        int i16 = this.zzj;
        int i17 = i15 - i16;
        if (i14 <= i17 && i14 >= 0) {
            this.zzj = i16 + i14;
            return;
        }
        if (i14 < 0) {
            throw new zzaqa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i18 = this.zzl;
        int i19 = i18 + i16;
        int i24 = this.zzm;
        if (i19 + i14 > i24) {
            zzC((i24 - i18) - i16);
            throw new zzaqa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzl = i19;
        this.zzh = 0;
        this.zzj = 0;
        while (i17 < i14) {
            try {
                long j14 = i14 - i17;
                try {
                    long jSkip = this.zzf.skip(j14);
                    if (jSkip < 0 || jSkip > j14) {
                        String strValueOf = String.valueOf(this.zzf.getClass());
                        StringBuilder sb4 = new StringBuilder(strValueOf.length() + 31 + String.valueOf(jSkip).length() + 41);
                        sb4.append(strValueOf);
                        sb4.append("#skip returned invalid result: ");
                        sb4.append(jSkip);
                        sb4.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb4.toString());
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i17 += (int) jSkip;
                    }
                } catch (zzaqa e14) {
                    e14.zza();
                    throw e14;
                }
            } catch (Throwable th4) {
                this.zzl += i17;
                zzJ();
                throw th4;
            }
        }
        this.zzl += i17;
        zzJ();
        if (i17 >= i14) {
            return;
        }
        int i25 = this.zzh;
        int i26 = i25 - this.zzj;
        this.zzj = i25;
        zzK(1);
        while (true) {
            int i27 = i14 - i26;
            int i28 = this.zzh;
            if (i27 <= i28) {
                this.zzj = i27;
                return;
            } else {
                i26 += i28;
                this.zzj = i28;
                zzK(1);
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final int zza() throws IOException {
        if (zzA()) {
            this.zzk = 0;
            return 0;
        }
        int iZzt = zzt();
        this.zzk = iZzt;
        if ((iZzt >>> 3) != 0) {
            return iZzt;
        }
        throw new zzaqa("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final void zzb(int i14) throws zzaqa {
        if (this.zzk != 0) {
            throw new zzaqa("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final double zzc() throws IOException {
        return Double.longBitsToDouble(zzx());
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final float zzd() throws IOException {
        return Float.intBitsToFloat(zzw());
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final long zze() throws IOException {
        return zzu();
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final long zzf() throws IOException {
        return zzu();
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final int zzg() throws IOException {
        return zzt();
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final long zzh() throws IOException {
        return zzx();
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final int zzi() throws IOException {
        return zzw();
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final boolean zzj() throws IOException {
        return zzu() != 0;
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final String zzk() throws IOException {
        int iZzt = zzt();
        if (iZzt > 0) {
            int i14 = this.zzh;
            int i15 = this.zzj;
            if (iZzt <= i14 - i15) {
                String str = new String(this.zzg, i15, iZzt, zzapy.zza);
                this.zzj += iZzt;
                return str;
            }
        }
        if (iZzt == 0) {
            return "";
        }
        if (iZzt < 0) {
            throw new zzaqa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (iZzt > this.zzh) {
            return new String(zzM(iZzt, false), zzapy.zza);
        }
        zzK(iZzt);
        String str2 = new String(this.zzg, this.zzj, iZzt, zzapy.zza);
        this.zzj += iZzt;
        return str2;
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final String zzl() throws IOException {
        byte[] bArrZzM;
        int iZzt = zzt();
        int i14 = this.zzj;
        int i15 = this.zzh;
        if (iZzt <= i15 - i14 && iZzt > 0) {
            bArrZzM = this.zzg;
            this.zzj = i14 + iZzt;
        } else {
            if (iZzt == 0) {
                return "";
            }
            if (iZzt < 0) {
                throw new zzaqa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i14 = 0;
            if (iZzt <= i15) {
                zzK(iZzt);
                bArrZzM = this.zzg;
                this.zzj = iZzt;
            } else {
                bArrZzM = zzM(iZzt, false);
            }
        }
        return zzase.zzc(bArrZzM, i14, iZzt);
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final zzaok zzm() throws IOException {
        int iZzt = zzt();
        int i14 = this.zzh;
        int i15 = this.zzj;
        if (iZzt <= i14 - i15 && iZzt > 0) {
            zzaok zzaokVarZzh = zzaok.zzh(this.zzg, i15, iZzt);
            this.zzj += iZzt;
            return zzaokVarZzh;
        }
        if (iZzt == 0) {
            return zzaok.zzb;
        }
        if (iZzt < 0) {
            throw new zzaqa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrZzN = zzN(iZzt);
        if (bArrZzN != null) {
            return zzaok.zzh(bArrZzN, 0, bArrZzN.length);
        }
        int i16 = this.zzj;
        int i17 = this.zzh;
        int i18 = i17 - i16;
        this.zzl += i17;
        this.zzj = 0;
        this.zzh = 0;
        List<byte[]> listZzO = zzO(iZzt - i18);
        byte[] bArr = new byte[iZzt];
        System.arraycopy(this.zzg, i16, bArr, 0, i18);
        for (byte[] bArr2 : listZzO) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i18, length);
            i18 += length;
        }
        zzaok zzaokVar = zzaok.zzb;
        return new zzaoj(bArr);
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final int zzn() throws IOException {
        return zzt();
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final int zzo() throws IOException {
        return zzt();
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final int zzp() throws IOException {
        return zzw();
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final long zzq() throws IOException {
        return zzx();
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final int zzr() throws IOException {
        return zzaon.zzH(zzt());
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final long zzs() throws IOException {
        return zzaon.zzI(zzu());
    }

    public final int zzt() throws IOException {
        int i14;
        int i15 = this.zzj;
        int i16 = this.zzh;
        if (i16 != i15) {
            byte[] bArr = this.zzg;
            int i17 = i15 + 1;
            byte b14 = bArr[i15];
            if (b14 >= 0) {
                this.zzj = i17;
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
                this.zzj = i18;
                return i14;
            }
        }
        return (int) zzv();
    }

    public final long zzu() throws IOException {
        long j14;
        long j15;
        int i14 = this.zzj;
        int i15 = this.zzh;
        if (i15 != i14) {
            byte[] bArr = this.zzg;
            int i16 = i14 + 1;
            byte b14 = bArr[i14];
            if (b14 >= 0) {
                this.zzj = i16;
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
                    } else {
                        int i25 = i14 + 4;
                        int i26 = i24 ^ (bArr[i19] << 21);
                        if (i26 < 0) {
                            long j16 = (-2080896) ^ i26;
                            i17 = i25;
                            j14 = j16;
                        } else {
                            i19 = i14 + 5;
                            long j17 = (bArr[i25] << 28) ^ i26;
                            if (j17 >= 0) {
                                j14 = j17 ^ 266354560;
                            } else {
                                i17 = i14 + 6;
                                long j18 = (bArr[i19] << 35) ^ j17;
                                if (j18 < 0) {
                                    j15 = -34093383808L;
                                } else {
                                    int i27 = i14 + 7;
                                    long j19 = j18 ^ (bArr[i17] << 42);
                                    if (j19 >= 0) {
                                        j14 = j19 ^ 4363953127296L;
                                    } else {
                                        i17 = i14 + 8;
                                        j18 = j19 ^ (bArr[i27] << 49);
                                        if (j18 < 0) {
                                            j15 = -558586000294016L;
                                        } else {
                                            i27 = i14 + 9;
                                            long j24 = (j18 ^ (bArr[i17] << 56)) ^ 71499008037633920L;
                                            if (j24 < 0) {
                                                i17 = i14 + 10;
                                                if (bArr[i27] >= 0) {
                                                    j14 = j24;
                                                }
                                            } else {
                                                j14 = j24;
                                            }
                                        }
                                    }
                                    i17 = i27;
                                }
                                j14 = j18 ^ j15;
                            }
                        }
                    }
                    i17 = i19;
                }
                this.zzj = i17;
                return j14;
            }
        }
        return zzv();
    }

    public final long zzv() throws IOException {
        long j14 = 0;
        for (int i14 = 0; i14 < 64; i14 += 7) {
            if (this.zzj == this.zzh) {
                zzK(1);
            }
            byte[] bArr = this.zzg;
            int i15 = this.zzj;
            this.zzj = i15 + 1;
            j14 |= (r3 & Byte.MAX_VALUE) << i14;
            if ((bArr[i15] & 128) == 0) {
                return j14;
            }
        }
        throw new zzaqa("CodedInputStream encountered a malformed varint.");
    }

    public final int zzw() throws IOException {
        int i14 = this.zzj;
        if (this.zzh - i14 < 4) {
            zzK(4);
            i14 = this.zzj;
        }
        byte[] bArr = this.zzg;
        this.zzj = i14 + 4;
        return (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24);
    }

    public final long zzx() throws IOException {
        int i14 = this.zzj;
        if (this.zzh - i14 < 8) {
            zzK(8);
            i14 = this.zzj;
        }
        byte[] bArr = this.zzg;
        this.zzj = i14 + 8;
        long j14 = bArr[i14];
        long j15 = bArr[i14 + 2];
        long j16 = bArr[i14 + 3];
        return ((bArr[i14 + 6] & 255) << 48) | (j14 & 255) | ((bArr[i14 + 1] & 255) << 8) | ((j15 & 255) << 16) | ((j16 & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 7] & 255) << 56);
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final int zzy(int i14) throws zzaqa {
        if (i14 < 0) {
            throw new zzaqa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i15 = i14 + this.zzl + this.zzj;
        if (i15 < 0) {
            throw new zzaqa("Failed to parse the message.");
        }
        int i16 = this.zzm;
        if (i15 > i16) {
            throw new zzaqa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzm = i15;
        zzJ();
        return i16;
    }

    @Override // com.google.android.libraries.places.internal.zzaon
    public final void zzz(int i14) {
        this.zzm = i14;
        zzJ();
    }
}
