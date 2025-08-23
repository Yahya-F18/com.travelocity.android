package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Arrays;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbmx {
    zzbmv[] zza = new zzbmv[8];
    int zzb;
    private final zzbov zzc;
    private int zzd;
    private int zze;

    public zzbmx(int i14, boolean z14, zzbov zzbovVar) {
        this.zzd = r1.length - 1;
        this.zzc = zzbovVar;
    }

    private final void zzd(zzbmv zzbmvVar) {
        int i14;
        int i15 = zzbmvVar.zzh;
        if (i15 > 4096) {
            Arrays.fill(this.zza, (Object) null);
            this.zzd = this.zza.length - 1;
            this.zzb = 0;
            this.zze = 0;
            return;
        }
        int i16 = (this.zze + i15) - 4096;
        if (i16 > 0) {
            int length = this.zza.length - 1;
            int i17 = 0;
            while (true) {
                i14 = this.zzd;
                if (length < i14 || i16 <= 0) {
                    break;
                }
                int i18 = this.zza[length].zzh;
                i16 -= i18;
                this.zze -= i18;
                this.zzb--;
                i17++;
                length--;
            }
            zzbmv[] zzbmvVarArr = this.zza;
            int i19 = i14 + 1;
            System.arraycopy(zzbmvVarArr, i19, zzbmvVarArr, i19 + i17, this.zzb);
            this.zzd += i17;
        }
        int i24 = this.zzb + 1;
        zzbmv[] zzbmvVarArr2 = this.zza;
        int length2 = zzbmvVarArr2.length;
        if (i24 > length2) {
            zzbmv[] zzbmvVarArr3 = new zzbmv[length2 + length2];
            System.arraycopy(zzbmvVarArr2, 0, zzbmvVarArr3, length2, length2);
            this.zzd = this.zza.length - 1;
            this.zza = zzbmvVarArr3;
        }
        int i25 = this.zzd;
        this.zzd = i25 - 1;
        this.zza[i25] = zzbmvVar;
        this.zzb++;
        this.zze += i15;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(java.util.List r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbmx.zza(java.util.List):void");
    }

    public final void zzb(int i14, int i15, int i16) throws IOException {
        if (i14 < i15) {
            this.zzc.zzA(i14 | i16);
            return;
        }
        this.zzc.zzA(i16 | i15);
        int i17 = i14 - i15;
        while (i17 >= 128) {
            this.zzc.zzA(128 | (i17 & 127));
            i17 >>>= 7;
        }
        this.zzc.zzA(i17);
    }

    public final void zzc(zzboz zzbozVar) throws IOException {
        zzb(zzbozVar.zzj(), 127, 0);
        this.zzc.zzu(zzbozVar);
    }
}
