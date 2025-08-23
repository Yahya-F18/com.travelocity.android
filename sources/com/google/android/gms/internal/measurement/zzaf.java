package com.google.android.gms.internal.measurement;

import com.expedia.bookings.utils.Constants;
import com.expedia.p125lx.common.MapConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzaf implements zzak, zzaq, Iterable<zzaq> {
    private final SortedMap<Integer, zzaq> zza;
    private final Map<String, zzaq> zzb;

    public zzaf() {
        this.zza = new TreeMap();
        this.zzb = new TreeMap();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzaf)) {
            return false;
        }
        zzaf zzafVar = (zzaf) obj;
        if (zzb() != zzafVar.zzb()) {
            return false;
        }
        if (this.zza.isEmpty()) {
            return zzafVar.zza.isEmpty();
        }
        for (int iIntValue = this.zza.firstKey().intValue(); iIntValue <= this.zza.lastKey().intValue(); iIntValue++) {
            if (!zza(iIntValue).equals(zzafVar.zza(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator<zzaq> iterator() {
        return new zzah(this);
    }

    public final String toString() {
        return zzb(",");
    }

    public final int zza() {
        return this.zza.size();
    }

    public final int zzb() {
        if (this.zza.isEmpty()) {
            return 0;
        }
        return this.zza.lastKey().intValue() + 1;
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final zzaq zzc() {
        zzaf zzafVar = new zzaf();
        for (Map.Entry<Integer, zzaq> entry : this.zza.entrySet()) {
            if (entry.getValue() instanceof zzak) {
                zzafVar.zza.put(entry.getKey(), entry.getValue());
            } else {
                zzafVar.zza.put(entry.getKey(), entry.getValue().zzc());
            }
        }
        return zzafVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Boolean zzd() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Double zze() {
        return this.zza.size() == 1 ? zza(0).zze() : this.zza.size() <= 0 ? Double.valueOf(MapConstants.DEFAULT_COORDINATE) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final String zzf() {
        return toString();
    }

    public final Iterator<Integer> zzg() {
        return this.zza.keySet().iterator();
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Iterator<zzaq> zzh() {
        return new zzae(this, this.zza.keySet().iterator(), this.zzb.keySet().iterator());
    }

    public final List<zzaq> zzi() {
        ArrayList arrayList = new ArrayList(zzb());
        for (int i14 = 0; i14 < zzb(); i14++) {
            arrayList.add(zza(i14));
        }
        return arrayList;
    }

    public final void zzj() {
        this.zza.clear();
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final zzaq zza(String str, zzh zzhVar, List<zzaq> list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || Constants.HOTEL_FILTER_SORT_KEY.equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? zzbe.zza(str, this, zzhVar, list) : zzan.zza(this, new zzas(str), zzhVar, list);
    }

    public final String zzb(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb4 = new StringBuilder();
        if (!this.zza.isEmpty()) {
            for (int i14 = 0; i14 < zzb(); i14++) {
                zzaq zzaqVarZza = zza(i14);
                sb4.append(str);
                if (!(zzaqVarZza instanceof zzax) && !(zzaqVarZza instanceof zzao)) {
                    sb4.append(zzaqVarZza.zzf());
                }
            }
            sb4.delete(0, str.length());
        }
        return sb4.toString();
    }

    public zzaf(List<zzaq> list) {
        this();
        if (list != null) {
            for (int i14 = 0; i14 < list.size(); i14++) {
                zzb(i14, list.get(i14));
            }
        }
    }

    public final boolean zzc(int i14) {
        if (i14 >= 0 && i14 <= this.zza.lastKey().intValue()) {
            return this.zza.containsKey(Integer.valueOf(i14));
        }
        throw new IndexOutOfBoundsException("Out of bounds index: " + i14);
    }

    public zzaf(zzaq... zzaqVarArr) {
        this((List<zzaq>) Arrays.asList(zzaqVarArr));
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    public final boolean zzc(String str) {
        return "length".equals(str) || this.zzb.containsKey(str);
    }

    public final void zzb(int i14) {
        int iIntValue = this.zza.lastKey().intValue();
        if (i14 > iIntValue || i14 < 0) {
            return;
        }
        this.zza.remove(Integer.valueOf(i14));
        if (i14 == iIntValue) {
            int i15 = i14 - 1;
            if (this.zza.containsKey(Integer.valueOf(i15)) || i15 < 0) {
                return;
            }
            this.zza.put(Integer.valueOf(i15), zzaq.zzc);
            return;
        }
        while (true) {
            i14++;
            if (i14 > this.zza.lastKey().intValue()) {
                return;
            }
            zzaq zzaqVar = this.zza.get(Integer.valueOf(i14));
            if (zzaqVar != null) {
                this.zza.put(Integer.valueOf(i14 - 1), zzaqVar);
                this.zza.remove(Integer.valueOf(i14));
            }
        }
    }

    public final void zzb(int i14, zzaq zzaqVar) {
        if (i14 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i14 < 0) {
            throw new IndexOutOfBoundsException("Out of bounds index: " + i14);
        }
        if (zzaqVar == null) {
            this.zza.remove(Integer.valueOf(i14));
        } else {
            this.zza.put(Integer.valueOf(i14), zzaqVar);
        }
    }

    public final zzaq zza(int i14) {
        zzaq zzaqVar;
        if (i14 < zzb()) {
            return (!zzc(i14) || (zzaqVar = this.zza.get(Integer.valueOf(i14))) == null) ? zzaq.zzc : zzaqVar;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    public final zzaq zza(String str) {
        zzaq zzaqVar;
        if ("length".equals(str)) {
            return new zzai(Double.valueOf(zzb()));
        }
        return (!zzc(str) || (zzaqVar = this.zzb.get(str)) == null) ? zzaq.zzc : zzaqVar;
    }

    public final void zza(zzaq zzaqVar) {
        zzb(zzb(), zzaqVar);
    }

    public final void zza(int i14, zzaq zzaqVar) {
        if (i14 >= 0) {
            if (i14 >= zzb()) {
                zzb(i14, zzaqVar);
                return;
            }
            for (int iIntValue = this.zza.lastKey().intValue(); iIntValue >= i14; iIntValue--) {
                zzaq zzaqVar2 = this.zza.get(Integer.valueOf(iIntValue));
                if (zzaqVar2 != null) {
                    zzb(iIntValue + 1, zzaqVar2);
                    this.zza.remove(Integer.valueOf(iIntValue));
                }
            }
            zzb(i14, zzaqVar);
            return;
        }
        throw new IllegalArgumentException("Invalid value index: " + i14);
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    public final void zza(String str, zzaq zzaqVar) {
        if (zzaqVar == null) {
            this.zzb.remove(str);
        } else {
            this.zzb.put(str, zzaqVar);
        }
    }
}
