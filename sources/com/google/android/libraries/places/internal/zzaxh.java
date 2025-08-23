package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52609q;
import nm3.AbstractC55510m0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaxh {
    private static final Logger zza = Logger.getLogger(zzaxh.class.getName());
    private static zzaxh zzb;
    private String zzc = "unknown";
    private final LinkedHashSet zzd = new LinkedHashSet();
    private AbstractC55510m0 zze = AbstractC55510m0.m172918o();

    public static synchronized zzaxh zzc() {
        if (zzb == null) {
            ArrayList arrayList = new ArrayList();
            try {
                int i14 = zzbch.f61274a;
                arrayList.add(zzbch.class);
            } catch (ClassNotFoundException e14) {
                zza.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getHardCodedClasses", "Unable to find DNS NameResolver", (Throwable) e14);
            }
            List<zzaxf> listZza = zzaxo.zza(zzaxf.class, Collections.unmodifiableList(arrayList), zzaxf.class.getClassLoader(), new zzaxg(null));
            if (listZza.isEmpty()) {
                zza.logp(Level.WARNING, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
            }
            zzb = new zzaxh();
            for (zzaxf zzaxfVar : listZza) {
                zza.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "Service loader found ".concat(String.valueOf(zzaxfVar)));
                zzb.zze(zzaxfVar);
            }
            zzb.zzf();
        }
        return zzb;
    }

    private final synchronized void zze(zzaxf zzaxfVar) {
        zzaxfVar.zzc();
        C52609q.m165284e(true, "isAvailable() returned false");
        this.zzd.add(zzaxfVar);
    }

    private final synchronized void zzf() {
        try {
            HashMap map = new HashMap();
            Iterator it = this.zzd.iterator();
            String strZzb = "unknown";
            char c14 = 0;
            while (it.hasNext()) {
                zzaxf zzaxfVar = (zzaxf) it.next();
                String strZzb2 = zzaxfVar.zzb();
                if (((zzaxf) map.get(strZzb2)) != null) {
                    zzaxfVar.zzd();
                } else {
                    map.put(strZzb2, zzaxfVar);
                }
                zzaxfVar.zzd();
                if (c14 < 5) {
                    zzaxfVar.zzd();
                    strZzb = zzaxfVar.zzb();
                }
                c14 = 5;
            }
            this.zze = AbstractC55510m0.m172917d(map);
            this.zzc = strZzb;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public final synchronized String zza() {
        return this.zzc;
    }

    public final zzaxf zzb(String str) {
        if (str == null) {
            return null;
        }
        return (zzaxf) zzd().get(str.toLowerCase(Locale.US));
    }

    public final synchronized Map zzd() {
        return this.zze;
    }
}
