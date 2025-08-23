package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
final class zzu extends zzal {
    private boolean zzk;
    private boolean zzl;
    private final /* synthetic */ zzr zzm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzu(zzr zzrVar, boolean z14, boolean z15) {
        super("log");
        this.zzm = zzrVar;
        this.zzk = z14;
        this.zzl = z15;
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final zzaq zza(zzh zzhVar, List<zzaq> list) {
        zzg.zzb("log", 1, list);
        if (list.size() == 1) {
            this.zzm.zzk.zza(zzs.INFO, zzhVar.zza(list.get(0)).zzf(), Collections.EMPTY_LIST, this.zzk, this.zzl);
            return zzaq.zzc;
        }
        zzs zzsVarZza = zzs.zza(zzg.zzb(zzhVar.zza(list.get(0)).zze().doubleValue()));
        String strZzf = zzhVar.zza(list.get(1)).zzf();
        if (list.size() == 2) {
            this.zzm.zzk.zza(zzsVarZza, strZzf, Collections.EMPTY_LIST, this.zzk, this.zzl);
            return zzaq.zzc;
        }
        ArrayList arrayList = new ArrayList();
        for (int i14 = 2; i14 < Math.min(list.size(), 5); i14++) {
            arrayList.add(zzhVar.zza(list.get(i14)).zzf());
        }
        this.zzm.zzk.zza(zzsVarZza, strZzf, arrayList, this.zzk, this.zzl);
        return zzaq.zzc;
    }
}
