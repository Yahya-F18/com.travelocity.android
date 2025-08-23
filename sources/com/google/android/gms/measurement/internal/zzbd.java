package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzjj;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzbd {
    private static final zzbd zza = new zzbd(null, 100);
    private final int zzb;
    private final String zzc;
    private final Boolean zzd;
    private final String zze;
    private final EnumMap<zzjj.zza, zzjm> zzf;

    public zzbd(Boolean bool, int i14) {
        this((Boolean) null, i14, (Boolean) null, (String) null);
    }

    private final String zzh() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.zzb);
        for (zzjj.zza zzaVar : zzjl.DMA.zza()) {
            sb4.append(":");
            sb4.append(zzjj.zza(this.zzf.get(zzaVar)));
        }
        return sb4.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbd)) {
            return false;
        }
        zzbd zzbdVar = (zzbd) obj;
        if (this.zzc.equalsIgnoreCase(zzbdVar.zzc) && Objects.equals(this.zzd, zzbdVar.zzd)) {
            return Objects.equals(this.zze, zzbdVar.zze);
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = this.zzd;
        int i14 = bool == null ? 3 : bool == Boolean.TRUE ? 7 : 13;
        String str = this.zze;
        return this.zzc.hashCode() + (i14 * 29) + ((str == null ? 17 : str.hashCode()) * 137);
    }

    public final String toString() {
        StringBuilder sb4 = new StringBuilder("source=");
        sb4.append(zzjj.zza(this.zzb));
        for (zzjj.zza zzaVar : zzjl.DMA.zza()) {
            sb4.append(",");
            sb4.append(zzaVar.zze);
            sb4.append("=");
            zzjm zzjmVar = this.zzf.get(zzaVar);
            if (zzjmVar == null) {
                sb4.append("uninitialized");
            } else {
                int i14 = zzbc.zza[zzjmVar.ordinal()];
                if (i14 == 1) {
                    sb4.append("uninitialized");
                } else if (i14 == 2) {
                    sb4.append("eu_consent_policy");
                } else if (i14 == 3) {
                    sb4.append("denied");
                } else if (i14 == 4) {
                    sb4.append("granted");
                }
            }
        }
        if (this.zzd != null) {
            sb4.append(",isDmaRegion=");
            sb4.append(this.zzd);
        }
        if (this.zze != null) {
            sb4.append(",cpsDisplayStr=");
            sb4.append(this.zze);
        }
        return sb4.toString();
    }

    public final int zza() {
        return this.zzb;
    }

    public final Bundle zzb() {
        Bundle bundle = new Bundle();
        Iterator it = this.zzf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String strZzb = zzjj.zzb((zzjm) entry.getValue());
            if (strZzb != null) {
                bundle.putString(((zzjj.zza) entry.getKey()).zze, strZzb);
            }
        }
        Boolean bool = this.zzd;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        String str = this.zze;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public final zzjm zzc() {
        zzjm zzjmVar = this.zzf.get(zzjj.zza.AD_USER_DATA);
        return zzjmVar == null ? zzjm.UNINITIALIZED : zzjmVar;
    }

    public final Boolean zzd() {
        return this.zzd;
    }

    public final String zze() {
        return this.zze;
    }

    public final String zzf() {
        return this.zzc;
    }

    public final boolean zzg() {
        Iterator<zzjm> it = this.zzf.values().iterator();
        while (it.hasNext()) {
            if (it.next() != zzjm.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public zzbd(Boolean bool, int i14, Boolean bool2, String str) {
        EnumMap<zzjj.zza, zzjm> enumMap = new EnumMap<>(zzjj.zza.class);
        this.zzf = enumMap;
        enumMap.put((EnumMap<zzjj.zza, zzjm>) zzjj.zza.AD_USER_DATA, (zzjj.zza) zzjj.zza(bool));
        this.zzb = i14;
        this.zzc = zzh();
        this.zzd = bool2;
        this.zze = str;
    }

    public static zzbd zza(Bundle bundle, int i14) {
        if (bundle == null) {
            return new zzbd(null, i14);
        }
        EnumMap enumMap = new EnumMap(zzjj.zza.class);
        for (zzjj.zza zzaVar : zzjl.DMA.zza()) {
            enumMap.put((EnumMap) zzaVar, (zzjj.zza) zzjj.zza(bundle.getString(zzaVar.zze)));
        }
        return new zzbd((EnumMap<zzjj.zza, zzjm>) enumMap, i14, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    private zzbd(EnumMap<zzjj.zza, zzjm> enumMap, int i14, Boolean bool, String str) {
        EnumMap<zzjj.zza, zzjm> enumMap2 = new EnumMap<>(zzjj.zza.class);
        this.zzf = enumMap2;
        enumMap2.putAll(enumMap);
        this.zzb = i14;
        this.zzc = zzh();
        this.zzd = bool;
        this.zze = str;
    }

    public static zzbd zza(zzjm zzjmVar, int i14) {
        EnumMap enumMap = new EnumMap(zzjj.zza.class);
        enumMap.put((EnumMap) zzjj.zza.AD_USER_DATA, (zzjj.zza) zzjmVar);
        return new zzbd((EnumMap<zzjj.zza, zzjm>) enumMap, -10, (Boolean) null, (String) null);
    }

    public static zzbd zza(String str) throws NumberFormatException {
        if (str != null && str.length() > 0) {
            String[] strArrSplit = str.split(":");
            int i14 = Integer.parseInt(strArrSplit[0]);
            EnumMap enumMap = new EnumMap(zzjj.zza.class);
            zzjj.zza[] zzaVarArrZza = zzjl.DMA.zza();
            int length = zzaVarArrZza.length;
            int i15 = 1;
            int i16 = 0;
            while (i16 < length) {
                enumMap.put((EnumMap) zzaVarArrZza[i16], (zzjj.zza) zzjj.zza(strArrSplit[i15].charAt(0)));
                i16++;
                i15++;
            }
            return new zzbd((EnumMap<zzjj.zza, zzjm>) enumMap, i14, (Boolean) null, (String) null);
        }
        return zza;
    }

    public static Boolean zza(Bundle bundle) {
        zzjm zzjmVarZza;
        if (bundle == null || (zzjmVarZza = zzjj.zza(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int i14 = zzbc.zza[zzjmVarZza.ordinal()];
        if (i14 == 3) {
            return Boolean.FALSE;
        }
        if (i14 != 4) {
            return null;
        }
        return Boolean.TRUE;
    }
}
