package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import mm3.C52609q;
import okhttp3.internal.http2.Settings;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzblz {
    private final zzblx zza;
    private final zzbmu zzb;
    private int zzc = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
    private final zzblw zzd = new zzblw(this, 0, Settings.DEFAULT_INITIAL_WINDOW_SIZE, null);

    public zzblz(zzblx zzblxVar, zzbmu zzbmuVar) {
        this.zza = (zzblx) C52609q.m165297r(zzblxVar, "transport");
        this.zzb = (zzbmu) C52609q.m165297r(zzbmuVar, "frameWriter");
    }

    public final boolean zza(int i14) {
        if (i14 < 0) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(i14).length() + 29);
            sb4.append("Invalid initial window size: ");
            sb4.append(i14);
            throw new IllegalArgumentException(sb4.toString());
        }
        int i15 = i14 - this.zzc;
        this.zzc = i14;
        for (zzblw zzblwVar : this.zza.zzm()) {
            zzblwVar.zzf(i15);
        }
        return i15 > 0;
    }

    public final int zzb(zzblw zzblwVar, int i14) {
        if (zzblwVar == null) {
            int iZzf = this.zzd.zzf(i14);
            zzf();
            return iZzf;
        }
        int iZzf2 = zzblwVar.zzf(i14);
        zzbly zzblyVar = new zzbly(null);
        zzblwVar.zzi(zzblwVar.zzg(), zzblyVar);
        if (!zzblyVar.zza()) {
            return iZzf2;
        }
        zzd();
        return iZzf2;
    }

    public final void zzc(boolean z14, zzblw zzblwVar, zzbov zzbovVar, boolean z15) {
        C52609q.m165297r(zzbovVar, "source");
        int iZzg = zzblwVar.zzg();
        boolean zZzh = zzblwVar.zzh();
        int iZzb = (int) zzbovVar.getZzb();
        if (zZzh || iZzg < iZzb) {
            if (!zZzh && iZzg > 0) {
                zzblwVar.zzj(zzbovVar, iZzg, false);
            }
            zzblwVar.zzk(zzbovVar, (int) zzbovVar.getZzb(), z14);
        } else {
            zzblwVar.zzj(zzbovVar, iZzb, z14);
        }
        if (z15) {
            zzd();
        }
    }

    public final void zzd() {
        try {
            this.zzb.zze();
        } catch (IOException e14) {
            throw new RuntimeException(e14);
        }
    }

    public final zzblw zze(zzblv zzblvVar, int i14) {
        return new zzblw(this, i14, this.zzc, (zzblv) C52609q.m165297r(zzblvVar, "stream"));
    }

    public final void zzf() {
        int i14;
        zzblw[] zzblwVarArrZzm = this.zza.zzm();
        Collections.shuffle(Arrays.asList(zzblwVarArrZzm));
        int length = zzblwVarArrZzm.length;
        int iZza = this.zzd.zza();
        while (true) {
            i14 = 0;
            if (length <= 0 || iZza <= 0) {
                break;
            }
            int iCeil = (int) Math.ceil(iZza / length);
            for (int i15 = 0; i15 < length && iZza > 0; i15++) {
                zzblw zzblwVar = zzblwVarArrZzm[i15];
                int iMin = Math.min(iZza, Math.min(zzblwVar.zzd(), iCeil));
                if (iMin > 0) {
                    zzblwVar.zzb(iMin);
                    iZza -= iMin;
                }
                if (zzblwVar.zzd() > 0) {
                    zzblwVarArrZzm[i14] = zzblwVar;
                    i14++;
                }
            }
            length = i14;
        }
        zzbly zzblyVar = new zzbly(null);
        zzblw[] zzblwVarArrZzm2 = this.zza.zzm();
        int length2 = zzblwVarArrZzm2.length;
        while (i14 < length2) {
            zzblw zzblwVar2 = zzblwVarArrZzm2[i14];
            zzblwVar2.zzi(zzblwVar2.zzc(), zzblyVar);
            zzblwVar2.zze();
            i14++;
        }
        if (zzblyVar.zza()) {
            zzd();
        }
    }

    public final /* synthetic */ zzbmu zzg() {
        return this.zzb;
    }

    public final /* synthetic */ zzblw zzh() {
        return this.zzd;
    }
}
