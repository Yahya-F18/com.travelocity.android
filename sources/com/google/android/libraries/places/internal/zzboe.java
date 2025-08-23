package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52609q;
import nm3.C55549z0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzboe extends zzawb {
    private static final Logger zzi = Logger.getLogger(zzboe.class.getName());
    protected boolean zzf;
    protected zzaub zzh;
    private final zzavs zzk;
    private List zzj = new ArrayList(0);
    protected final zzawd zzg = new zzbhh();

    public zzboe(zzavs zzavsVar) {
        this.zzk = (zzavs) C52609q.m165297r(zzavsVar, "helper");
        zzi.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "<init>", "Created");
    }

    @Override // com.google.android.libraries.places.internal.zzawb
    public final zzaxs zzb(zzavx zzavxVar) {
        ArrayList arrayList;
        zzaxs zzaxsVarZze;
        try {
            this.zzf = true;
            zzi.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "acceptResolvedAddressesInternal", "Received resolution result: {0}", zzavxVar);
            LinkedHashMap linkedHashMapM173295g = C55549z0.m173295g(zzavxVar.zzc().size());
            Iterator it = zzavxVar.zzc().iterator();
            while (true) {
                arrayList = null;
                if (!it.hasNext()) {
                    break;
                }
                zzauo zzauoVar = (zzauo) it.next();
                zzavw zzavwVarZzb = zzavxVar.zzb();
                zzavwVarZzb.zza(Collections.singletonList(zzauoVar));
                zzata zzataVarZzb = zzatc.zzb();
                zzataVarZzb.zza(zzawb.zze, Boolean.TRUE);
                zzavwVarZzb.zzb(zzataVarZzb.zzc());
                zzavwVarZzb.zzc(null);
                linkedHashMapM173295g.put(new zzbod(zzauoVar), zzavwVarZzb.zzd());
            }
            if (linkedHashMapM173295g.isEmpty()) {
                zzaxsVarZze = zzaxs.zzi.zze("NameResolver returned no usable address. ".concat(String.valueOf(zzavxVar)));
                zzc(zzaxsVarZze);
            } else {
                LinkedHashMap linkedHashMapM173295g2 = C55549z0.m173295g(this.zzj.size());
                for (zzboc zzbocVar : this.zzj) {
                    linkedHashMapM173295g2.put(zzbocVar.zzc(), zzbocVar);
                }
                ArrayList arrayList2 = new ArrayList(linkedHashMapM173295g.size());
                for (Map.Entry entry : linkedHashMapM173295g.entrySet()) {
                    zzboc zzbocVarZzg = (zzboc) linkedHashMapM173295g2.remove(entry.getKey());
                    if (zzbocVarZzg == null) {
                        zzbocVarZzg = zzg(entry.getKey());
                    }
                    arrayList2.add(zzbocVarZzg);
                    if (entry.getValue() != null) {
                        C52609q.m165297r((zzavx) entry.getValue(), "Missing address list for child");
                        zzbocVarZzg.zzg().zza((zzavx) entry.getValue());
                    }
                }
                this.zzj = arrayList2;
                arrayList = new ArrayList(linkedHashMapM173295g2.values());
                zzaxsVarZze = zzaxs.zza;
            }
            if (zzaxsVarZze.zzj()) {
                zzf();
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    ((zzboc) it4.next()).zzb();
                }
            }
            return zzaxsVarZze;
        } finally {
            this.zzf = false;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzawb
    public final void zzc(zzaxs zzaxsVar) {
        if (this.zzh != zzaub.READY) {
            this.zzk.zzb(zzaub.TRANSIENT_FAILURE, new zzavr(zzavu.zzb(zzaxsVar)));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzawb
    public final void zzd() {
        zzi.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "shutdown", "Shutdown");
        Iterator it = this.zzj.iterator();
        while (it.hasNext()) {
            ((zzboc) it.next()).zzb();
        }
        this.zzj.clear();
    }

    public abstract void zzf();

    public zzboc zzg(Object obj) {
        throw null;
    }

    public final zzavs zzh() {
        return this.zzk;
    }

    public final Collection zzi() {
        return this.zzj;
    }

    public final List zzj() {
        ArrayList arrayList = new ArrayList();
        for (zzboc zzbocVar : this.zzj) {
            if (zzbocVar.zzf() == zzaub.READY) {
                arrayList.add(zzbocVar);
            }
        }
        return arrayList;
    }

    public final /* synthetic */ zzavs zzl() {
        return this.zzk;
    }
}
