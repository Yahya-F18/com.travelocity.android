package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
class zzjf extends zzjg {
    protected final byte[] zzb;

    public zzjf(byte[] bArr) {
        super();
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zziy) || zzb() != ((zziy) obj).zzb()) {
            return false;
        }
        if (zzb() == 0) {
            return true;
        }
        if (!(obj instanceof zzjf)) {
            return obj.equals(this);
        }
        zzjf zzjfVar = (zzjf) obj;
        int iZza = zza();
        int iZza2 = zzjfVar.zza();
        if (iZza == 0 || iZza2 == 0 || iZza == iZza2) {
            return zza(zzjfVar, 0, zzb());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public byte zza(int i14) {
        return this.zzb[i14];
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public byte zzb(int i14) {
        return this.zzb[i14];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final zziy zza(int i14, int i15) {
        int iZza = zziy.zza(0, i15, zzb());
        return iZza == 0 ? zziy.zza : new zzjc(this.zzb, zzc(), iZza);
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final int zzb(int i14, int i15, int i16) {
        return zzkj.zza(i14, this.zzb, zzc(), i16);
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final void zza(zziv zzivVar) throws IOException {
        zzivVar.zza(this.zzb, zzc(), zzb());
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final boolean zza(zziy zziyVar, int i14, int i15) {
        if (i15 <= zziyVar.zzb()) {
            if (i15 <= zziyVar.zzb()) {
                if (zziyVar instanceof zzjf) {
                    zzjf zzjfVar = (zzjf) zziyVar;
                    byte[] bArr = this.zzb;
                    byte[] bArr2 = zzjfVar.zzb;
                    int iZzc = zzc() + i15;
                    int iZzc2 = zzc();
                    int iZzc3 = zzjfVar.zzc();
                    while (iZzc2 < iZzc) {
                        if (bArr[iZzc2] != bArr2[iZzc3]) {
                            return false;
                        }
                        iZzc2++;
                        iZzc3++;
                    }
                    return true;
                }
                return zziyVar.zza(0, i15).equals(zza(0, i15));
            }
            throw new IllegalArgumentException("Ran off end of other: 0, " + i15 + ", " + zziyVar.zzb());
        }
        throw new IllegalArgumentException("Length too large: " + i15 + zzb());
    }
}
