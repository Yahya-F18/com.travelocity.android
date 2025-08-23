package com.google.android.libraries.places.internal;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mm3.C52609q;
import mm3.C52615w;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbjj extends zzaxd {
    private final boolean zza;
    private final zzayy zzb;

    public zzbjj(boolean z14, int i14, int i15, zzayy zzayyVar) {
        this.zza = z14;
        this.zzb = (zzayy) C52609q.m165297r(zzayyVar, "autoLoadBalancerFactory");
    }

    @Override // com.google.android.libraries.places.internal.zzaxd
    public final zzawy zza(Map map) {
        Object objZzc;
        zzbjc zzbjcVar;
        zzbgc zzbgcVar;
        Map mapZzd;
        try {
            zzawy zzawyVarZza = this.zzb.zza(map);
            zzbga zzbgaVar = null;
            if (zzawyVarZza == null) {
                objZzc = null;
            } else {
                if (zzawyVarZza.zzd() != null) {
                    return zzawy.zzb(zzawyVarZza.zzd());
                }
                objZzc = zzawyVarZza.zzc();
            }
            boolean z14 = this.zza;
            if (!z14 || map == null || (mapZzd = zzbed.zzd(map, "retryThrottling")) == null) {
                zzbjcVar = null;
            } else {
                float fFloatValue = zzbed.zze(mapZzd, "maxTokens").floatValue();
                float fFloatValue2 = zzbed.zze(mapZzd, "tokenRatio").floatValue();
                C52609q.m165303x(fFloatValue > 0.0f, "maxToken should be greater than zero");
                C52609q.m165303x(fFloatValue2 > 0.0f, "tokenRatio should be greater than zero");
                zzbjcVar = new zzbjc(fFloatValue, fFloatValue2);
            }
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            Map mapZzd2 = map == null ? null : zzbed.zzd(map, "healthCheckConfig");
            List<Map> listZzb = zzbed.zzb(map, "methodConfig");
            if (listZzb == null) {
                zzbgcVar = new zzbgc(null, map2, map3, zzbjcVar, objZzc, mapZzd2);
            } else {
                for (Map map4 : listZzb) {
                    zzbga zzbgaVar2 = new zzbga(map4, z14, 5, 5);
                    List<Map> listZzb2 = zzbed.zzb(map4, "name");
                    if (listZzb2 != null && !listZzb2.isEmpty()) {
                        for (Map map5 : listZzb2) {
                            String strZzg = zzbed.zzg(map5, "service");
                            String strZzg2 = zzbed.zzg(map5, "method");
                            if (C52615w.m165334b(strZzg)) {
                                C52609q.m165291l(C52615w.m165334b(strZzg2), "missing service name for method %s", strZzg2);
                                C52609q.m165291l(zzbgaVar == null, "Duplicate default method config in service config %s", map);
                                zzbgaVar = zzbgaVar2;
                            } else if (C52615w.m165334b(strZzg2)) {
                                C52609q.m165291l(!map3.containsKey(strZzg), "Duplicate service %s", strZzg);
                                map3.put(strZzg, zzbgaVar2);
                            } else {
                                String strZzf = zzawu.zzf(strZzg, strZzg2);
                                C52609q.m165291l(!map2.containsKey(strZzf), "Duplicate method name %s", strZzf);
                                map2.put(strZzf, zzbgaVar2);
                            }
                        }
                    }
                }
                zzbgcVar = new zzbgc(zzbgaVar, map2, map3, zzbjcVar, objZzc, mapZzd2);
            }
            return zzawy.zza(zzbgcVar);
        } catch (RuntimeException e14) {
            return zzawy.zzb(zzaxs.zzc.zze("failed to parse service config").zzd(e14));
        }
    }
}
