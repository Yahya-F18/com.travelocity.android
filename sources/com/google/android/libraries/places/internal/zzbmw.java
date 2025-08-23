package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbmw {
    int zzb;
    private final zzbox zzf;
    private final List zze = new ArrayList();
    zzbmv[] zza = new zzbmv[8];
    int zzc = 0;
    int zzd = 0;
    private int zzg = 4096;
    private int zzh = 4096;

    public zzbmw(int i14, int i15, zzbpl zzbplVar) {
        this.zzb = r1.length - 1;
        this.zzf = zzbpb.zzc(zzbplVar);
    }

    private final void zzf() {
        int i14 = this.zzh;
        int i15 = this.zzd;
        if (i14 < i15) {
            if (i14 == 0) {
                zzg();
            } else {
                zzh(i15 - i14);
            }
        }
    }

    private final void zzg() {
        Arrays.fill(this.zza, (Object) null);
        this.zzb = this.zza.length - 1;
        this.zzc = 0;
        this.zzd = 0;
    }

    private final int zzh(int i14) {
        int i15;
        int i16 = 0;
        if (i14 > 0) {
            int length = this.zza.length;
            while (true) {
                length--;
                i15 = this.zzb;
                if (length < i15 || i14 <= 0) {
                    break;
                }
                int i17 = this.zza[length].zzh;
                i14 -= i17;
                this.zzd -= i17;
                this.zzc--;
                i16++;
            }
            zzbmv[] zzbmvVarArr = this.zza;
            int i18 = i15 + 1;
            System.arraycopy(zzbmvVarArr, i18, zzbmvVarArr, i18 + i16, this.zzc);
            this.zzb += i16;
        }
        return i16;
    }

    private final int zzi(int i14) {
        return this.zzb + 1 + i14;
    }

    private final zzboz zzj(int i14) throws IOException {
        if (zzm(i14)) {
            return zzbmy.zzb[i14].zzf;
        }
        int length = zzbmy.zzb.length;
        int iZzi = zzi(i14 - 61);
        if (iZzi >= 0) {
            zzbmv[] zzbmvVarArr = this.zza;
            if (iZzi < zzbmvVarArr.length) {
                return zzbmvVarArr[iZzi].zzf;
            }
        }
        int i15 = i14 + 1;
        StringBuilder sb4 = new StringBuilder(String.valueOf(i15).length() + 23);
        sb4.append("Header index too large ");
        sb4.append(i15);
        throw new IOException(sb4.toString());
    }

    private final void zzk(int i14, zzbmv zzbmvVar) {
        this.zze.add(zzbmvVar);
        int i15 = zzbmvVar.zzh;
        int i16 = this.zzh;
        if (i15 > i16) {
            zzg();
            return;
        }
        zzh((this.zzd + i15) - i16);
        int i17 = this.zzc + 1;
        zzbmv[] zzbmvVarArr = this.zza;
        int length = zzbmvVarArr.length;
        if (i17 > length) {
            zzbmv[] zzbmvVarArr2 = new zzbmv[length + length];
            System.arraycopy(zzbmvVarArr, 0, zzbmvVarArr2, length, length);
            this.zzb = this.zza.length - 1;
            this.zza = zzbmvVarArr2;
        }
        int i18 = this.zzb;
        this.zzb = i18 - 1;
        this.zza[i18] = zzbmvVar;
        this.zzc++;
        this.zzd += i15;
    }

    private final int zzl() throws IOException {
        return this.zzf.zzj() & 255;
    }

    private static final boolean zzm(int i14) {
        if (i14 < 0) {
            return false;
        }
        int length = zzbmy.zzb.length;
        return i14 <= 60;
    }

    public final void zza(int i14) {
        this.zzg = i14;
        this.zzh = i14;
        zzf();
    }

    public final void zzb() throws IOException {
        while (!this.zzf.zzf()) {
            byte bZzj = this.zzf.zzj();
            int i14 = bZzj & 255;
            if (i14 == 128) {
                throw new IOException("index == 0");
            }
            if ((bZzj & 128) == 128) {
                int iZzd = zzd(i14, 127);
                int i15 = iZzd - 1;
                if (!zzm(i15)) {
                    int length = zzbmy.zzb.length;
                    int iZzi = zzi(iZzd - 62);
                    if (iZzi >= 0) {
                        zzbmv[] zzbmvVarArr = this.zza;
                        if (iZzi <= zzbmvVarArr.length - 1) {
                            this.zze.add(zzbmvVarArr[iZzi]);
                        }
                    }
                    StringBuilder sb4 = new StringBuilder(String.valueOf(iZzd).length() + 23);
                    sb4.append("Header index too large ");
                    sb4.append(iZzd);
                    throw new IOException(sb4.toString());
                }
                this.zze.add(zzbmy.zzb[i15]);
            } else if (i14 == 64) {
                zzboz zzbozVarZze = zze();
                zzbmy.zza(zzbozVarZze);
                zzk(-1, new zzbmv(zzbozVarZze, zze()));
            } else if ((bZzj & 64) == 64) {
                zzk(-1, new zzbmv(zzj(zzd(i14, 63) - 1), zze()));
            } else if ((bZzj & 32) == 32) {
                int iZzd2 = zzd(i14, 31);
                this.zzh = iZzd2;
                if (iZzd2 < 0 || iZzd2 > this.zzg) {
                    StringBuilder sb5 = new StringBuilder(String.valueOf(iZzd2).length() + 34);
                    sb5.append("Invalid dynamic table size update ");
                    sb5.append(iZzd2);
                    throw new IOException(sb5.toString());
                }
                zzf();
            } else if (i14 == 16 || i14 == 0) {
                zzboz zzbozVarZze2 = zze();
                zzbmy.zza(zzbozVarZze2);
                this.zze.add(new zzbmv(zzbozVarZze2, zze()));
            } else {
                this.zze.add(new zzbmv(zzj(zzd(i14, 15) - 1), zze()));
            }
        }
    }

    public final List zzc() {
        ArrayList arrayList = new ArrayList(this.zze);
        this.zze.clear();
        return arrayList;
    }

    public final int zzd(int i14, int i15) throws IOException {
        int i16 = i14 & i15;
        if (i16 < i15) {
            return i16;
        }
        int i17 = 0;
        while (true) {
            int iZzl = zzl();
            if ((iZzl & 128) == 0) {
                return i15 + (iZzl << i17);
            }
            i15 += (iZzl & 127) << i17;
            i17 += 7;
        }
    }

    public final zzboz zze() throws IOException {
        int iZzl = zzl();
        int i14 = iZzl & 128;
        long jZzd = zzd(iZzl, 127);
        if (i14 != 128) {
            return this.zzf.zzn(jZzd);
        }
        byte[] bArrZzb = zzbnf.zza().zzb(this.zzf.zzr(jZzd));
        zzboz zzbozVar = zzboz.zza;
        return zzboy.zzb(bArrZzb);
    }
}
