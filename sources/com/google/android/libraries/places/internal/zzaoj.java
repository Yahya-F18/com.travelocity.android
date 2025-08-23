package com.google.android.libraries.places.internal;

import java.io.IOException;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
class zzaoj extends zzaoi {
    protected final byte[] zza;

    public zzaoj(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.libraries.places.internal.zzaok
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzaok) || zzc() != ((zzaok) obj).zzc()) {
            return false;
        }
        if (zzc() == 0) {
            return true;
        }
        if (!(obj instanceof zzaoj)) {
            return obj.equals(this);
        }
        zzaoj zzaojVar = (zzaoj) obj;
        int iZzi = zzi();
        int iZzi2 = zzaojVar.zzi();
        if (iZzi != 0 && iZzi2 != 0 && iZzi != iZzi2) {
            return false;
        }
        int iZzc = zzc();
        if (iZzc > zzaojVar.zzc()) {
            int iZzc2 = zzc();
            StringBuilder sb4 = new StringBuilder(String.valueOf(iZzc).length() + 18 + String.valueOf(iZzc2).length());
            sb4.append("Length too large: ");
            sb4.append(iZzc);
            sb4.append(iZzc2);
            throw new IllegalArgumentException(sb4.toString());
        }
        if (iZzc > zzaojVar.zzc()) {
            int iZzc3 = zzaojVar.zzc();
            StringBuilder sb5 = new StringBuilder(String.valueOf(iZzc).length() + 27 + String.valueOf(iZzc3).length());
            sb5.append("Ran off end of other: 0, ");
            sb5.append(iZzc);
            sb5.append(", ");
            sb5.append(iZzc3);
            throw new IllegalArgumentException(sb5.toString());
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zzaojVar.zza;
        zzaojVar.zzd();
        int i14 = 0;
        int i15 = 0;
        while (i14 < iZzc) {
            if (bArr[i14] != bArr2[i15]) {
                return false;
            }
            i14++;
            i15++;
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzaok
    public byte zza(int i14) {
        return this.zza[i14];
    }

    @Override // com.google.android.libraries.places.internal.zzaok
    public byte zzb(int i14) {
        return this.zza[i14];
    }

    @Override // com.google.android.libraries.places.internal.zzaok
    public int zzc() {
        return this.zza.length;
    }

    public int zzd() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzaok
    public final zzaok zze(int i14, int i15) {
        int iZzj = zzaok.zzj(0, i15, zzc());
        return iZzj == 0 ? zzaok.zzb : new zzaog(this.zza, 0, iZzj);
    }

    @Override // com.google.android.libraries.places.internal.zzaok
    public final void zzf(zzaod zzaodVar) throws IOException {
        zzaodVar.zza(this.zza, 0, zzc());
    }

    @Override // com.google.android.libraries.places.internal.zzaok
    public final int zzg(int i14, int i15, int i16) {
        return zzapy.zzc(i14, this.zza, 0, i16);
    }
}
