package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import org.msgpack.core.MessagePack;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes10.dex */
public final class zzhm extends zzhp {
    private final int zza;
    private final zzcj zzb;

    public zzhm(zzcj zzcjVar) throws zzhf {
        zzcjVar.getClass();
        this.zzb = zzcjVar;
        zzdc it = zzcjVar.entrySet().iterator();
        int i14 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iZzb = ((zzhp) entry.getKey()).zzb();
            i14 = i14 < iZzb ? iZzb : i14;
            int iZzb2 = ((zzhp) entry.getValue()).zzb();
            if (i14 < iZzb2) {
                i14 = iZzb2;
            }
        }
        int i15 = i14 + 1;
        this.zza = i15;
        if (i15 > 8) {
            throw new zzhf("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        int iCompareTo;
        zzhp zzhpVar = (zzhp) obj;
        if (zzhp.zzd(MessagePack.Code.FIXSTR_PREFIX) != zzhpVar.zza()) {
            return zzhp.zzd(MessagePack.Code.FIXSTR_PREFIX) - zzhpVar.zza();
        }
        zzhm zzhmVar = (zzhm) zzhpVar;
        if (this.zzb.size() != zzhmVar.zzb.size()) {
            return this.zzb.size() - zzhmVar.zzb.size();
        }
        zzdc it = this.zzb.entrySet().iterator();
        zzdc it4 = zzhmVar.zzb.entrySet().iterator();
        do {
            if (!it.hasNext() && !it4.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it4.next();
            int iCompareTo2 = ((zzhp) entry.getKey()).compareTo((zzhp) entry2.getKey());
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
            iCompareTo = ((zzhp) entry.getValue()).compareTo((zzhp) entry2.getValue());
        } while (iCompareTo == 0);
        return iCompareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzhm.class == obj.getClass()) {
            return this.zzb.equals(((zzhm) obj).zzb);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zzhp.zzd(MessagePack.Code.FIXSTR_PREFIX)), this.zzb});
    }

    public final String toString() {
        if (this.zzb.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        zzdc it = this.zzb.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(((zzhp) entry.getKey()).toString().replace("\n", "\n  "), ((zzhp) entry.getValue()).toString().replace("\n", "\n  "));
        }
        zzbd zzbdVarZza = zzbd.zza(",\n  ");
        StringBuilder sb4 = new StringBuilder("{\n  ");
        try {
            zzbc.zza(sb4, linkedHashMap.entrySet().iterator(), zzbdVarZza, " : ");
            sb4.append("\n}");
            return sb4.toString();
        } catch (IOException e14) {
            throw new AssertionError(e14);
        }
    }

    @Override // com.google.android.gms.internal.fido.zzhp
    public final int zza() {
        return zzhp.zzd(MessagePack.Code.FIXSTR_PREFIX);
    }

    @Override // com.google.android.gms.internal.fido.zzhp
    public final int zzb() {
        return this.zza;
    }

    public final zzcj zzc() {
        return this.zzb;
    }
}
