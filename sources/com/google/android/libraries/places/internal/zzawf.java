package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzawf {
    private static final Logger zza = Logger.getLogger(zzawf.class.getName());
    private static zzawf zzb;
    private static final Iterable zzc;
    private final LinkedHashSet zzd = new LinkedHashSet();
    private final LinkedHashMap zze = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList();
        try {
            int i14 = zzbhh.zza;
            arrayList.add(zzbhh.class);
        } catch (ClassNotFoundException e14) {
            zza.logp(Level.WARNING, "io.grpc.LoadBalancerRegistry", "getHardCodedClasses", "Unable to find pick-first LoadBalancer", (Throwable) e14);
        }
        try {
            int i15 = zzboj.f61275a;
            arrayList.add(zzboj.class);
        } catch (ClassNotFoundException e15) {
            zza.logp(Level.FINE, "io.grpc.LoadBalancerRegistry", "getHardCodedClasses", "Unable to find round-robin LoadBalancer", (Throwable) e15);
        }
        zzc = Collections.unmodifiableList(arrayList);
    }

    public static synchronized zzawf zza() {
        try {
            if (zzb == null) {
                List<zzawd> listZza = zzaxo.zza(zzawd.class, zzc, zzawd.class.getClassLoader(), new zzawe());
                zzb = new zzawf();
                for (zzawd zzawdVar : listZza) {
                    zza.logp(Level.FINE, "io.grpc.LoadBalancerRegistry", "getDefaultRegistry", "Service loader found ".concat(String.valueOf(zzawdVar)));
                    zzb.zzc(zzawdVar);
                }
                zzb.zzd();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return zzb;
    }

    private final synchronized void zzc(zzawd zzawdVar) {
        zzawdVar.zzb();
        C52609q.m165284e(true, "isAvailable() returned false");
        this.zzd.add(zzawdVar);
    }

    private final synchronized void zzd() {
        try {
            this.zze.clear();
            Iterator it = this.zzd.iterator();
            while (it.hasNext()) {
                zzawd zzawdVar = (zzawd) it.next();
                String strZzd = zzawdVar.zzd();
                if (((zzawd) this.zze.get(strZzd)) != null) {
                    zzawdVar.zzc();
                } else {
                    this.zze.put(strZzd, zzawdVar);
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public final synchronized zzawd zzb(String str) {
        return (zzawd) this.zze.get(C52609q.m165297r(str, "policy"));
    }
}
