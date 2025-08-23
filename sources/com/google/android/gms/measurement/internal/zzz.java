package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import com.google.android.gms.internal.measurement.zzgf;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
final class zzz {
    private String zza;
    private boolean zzb;
    private zzgf.zzm zzc;
    private BitSet zzd;
    private BitSet zze;
    private Map<Integer, Long> zzf;
    private Map<Integer, List<Long>> zzg;
    private final /* synthetic */ zzx zzh;

    @NonNull
    public final zzgf.zzd zza(int i14) {
        ArrayList arrayList;
        List list;
        zzgf.zzd.zza zzaVarZzb = zzgf.zzd.zzb();
        zzaVarZzb.zza(i14);
        zzaVarZzb.zza(this.zzb);
        zzgf.zzm zzmVar = this.zzc;
        if (zzmVar != null) {
            zzaVarZzb.zza(zzmVar);
        }
        zzgf.zzm.zza zzaVarZzd = zzgf.zzm.zze().zzb(zzpj.zza(this.zzd)).zzd(zzpj.zza(this.zze));
        if (this.zzf == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(this.zzf.size());
            for (Integer num : this.zzf.keySet()) {
                int iIntValue = num.intValue();
                Long l14 = this.zzf.get(num);
                if (l14 != null) {
                    arrayList.add((zzgf.zze) ((com.google.android.gms.internal.measurement.zzkg) zzgf.zze.zzc().zza(iIntValue).zza(l14.longValue()).zzaj()));
                }
            }
        }
        if (arrayList != null) {
            zzaVarZzd.zza(arrayList);
        }
        if (this.zzg == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList2 = new ArrayList(this.zzg.size());
            for (Integer num2 : this.zzg.keySet()) {
                zzgf.zzn.zza zzaVarZza = zzgf.zzn.zzc().zza(num2.intValue());
                List<Long> list2 = this.zzg.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    zzaVarZza.zza(list2);
                }
                arrayList2.add((zzgf.zzn) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZza.zzaj()));
            }
            list = arrayList2;
        }
        zzaVarZzd.zzc(list);
        zzaVarZzb.zza(zzaVarZzd);
        return (zzgf.zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZzb.zzaj());
    }

    private zzz(zzx zzxVar, String str) {
        this.zzh = zzxVar;
        this.zza = str;
        this.zzb = true;
        this.zzd = new BitSet();
        this.zze = new BitSet();
        this.zzf = new C1737a();
        this.zzg = new C1737a();
    }

    private zzz(zzx zzxVar, String str, zzgf.zzm zzmVar, BitSet bitSet, BitSet bitSet2, Map<Integer, Long> map, Map<Integer, Long> map2) {
        this.zzh = zzxVar;
        this.zza = str;
        this.zzd = bitSet;
        this.zze = bitSet2;
        this.zzf = map;
        this.zzg = new C1737a();
        if (map2 != null) {
            for (Integer num : map2.keySet()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(map2.get(num));
                this.zzg.put(num, arrayList);
            }
        }
        this.zzb = false;
        this.zzc = zzmVar;
    }

    public final void zza(@NonNull zzaa zzaaVar) {
        int iZza = zzaaVar.zza();
        Boolean bool = zzaaVar.zzc;
        if (bool != null) {
            this.zze.set(iZza, bool.booleanValue());
        }
        Boolean bool2 = zzaaVar.zzd;
        if (bool2 != null) {
            this.zzd.set(iZza, bool2.booleanValue());
        }
        if (zzaaVar.zze != null) {
            Long l14 = this.zzf.get(Integer.valueOf(iZza));
            long jLongValue = zzaaVar.zze.longValue() / 1000;
            if (l14 == null || jLongValue > l14.longValue()) {
                this.zzf.put(Integer.valueOf(iZza), Long.valueOf(jLongValue));
            }
        }
        if (zzaaVar.zzf != null) {
            List<Long> arrayList = this.zzg.get(Integer.valueOf(iZza));
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.zzg.put(Integer.valueOf(iZza), arrayList);
            }
            if (zzaaVar.zzc()) {
                arrayList.clear();
            }
            if (com.google.android.gms.internal.measurement.zzoh.zza() && this.zzh.zze().zzf(this.zza, zzbn.zzbz) && zzaaVar.zzb()) {
                arrayList.clear();
            }
            if (com.google.android.gms.internal.measurement.zzoh.zza() && this.zzh.zze().zzf(this.zza, zzbn.zzbz)) {
                long jLongValue2 = zzaaVar.zzf.longValue() / 1000;
                if (arrayList.contains(Long.valueOf(jLongValue2))) {
                    return;
                }
                arrayList.add(Long.valueOf(jLongValue2));
                return;
            }
            arrayList.add(Long.valueOf(zzaaVar.zzf.longValue() / 1000));
        }
    }
}
