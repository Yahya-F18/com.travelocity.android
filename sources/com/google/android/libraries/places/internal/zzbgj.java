package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbgj extends OutputStream {
    final /* synthetic */ zzbgm zza;
    private final List zzb = new ArrayList();
    private zzbkj zzc;

    @Override // java.io.OutputStream
    public final void write(int i14) throws IOException {
        zzbkj zzbkjVar = this.zzc;
        byte b14 = (byte) i14;
        if (zzbkjVar == null || zzbkjVar.zzc() <= 0) {
            write(new byte[]{b14}, 0, 1);
        } else {
            zzbkjVar.zzb(b14);
        }
    }

    public final /* synthetic */ int zza() {
        Iterator it = this.zzb.iterator();
        int iZzd = 0;
        while (it.hasNext()) {
            iZzd += ((zzbkj) it.next()).zzd();
        }
        return iZzd;
    }

    public final /* synthetic */ List zzb() {
        return this.zzb;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i14, int i15) {
        if (this.zzc == null) {
            zzbkj zzbkjVarZza = this.zza.zzh().zza(i15);
            this.zzc = zzbkjVarZza;
            this.zzb.add(zzbkjVarZza);
        }
        while (i15 > 0) {
            int iMin = Math.min(i15, this.zzc.zzc());
            if (iMin == 0) {
                int iZzd = this.zzc.zzd();
                zzbkj zzbkjVarZza2 = this.zza.zzh().zza(Math.max(i15, iZzd + iZzd));
                this.zzc = zzbkjVarZza2;
                this.zzb.add(zzbkjVarZza2);
            } else {
                this.zzc.zza(bArr, i14, iMin);
                i14 += iMin;
                i15 -= iMin;
            }
        }
    }
}
