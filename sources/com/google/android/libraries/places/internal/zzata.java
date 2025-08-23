package com.google.android.libraries.places.internal;

import java.util.IdentityHashMap;
import java.util.Map;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzata {
    private zzatc zza;
    private IdentityHashMap zzb;

    public /* synthetic */ zzata(zzatc zzatcVar, byte[] bArr) {
        this.zza = zzatcVar;
    }

    public final zzata zza(zzatb zzatbVar, Object obj) {
        if (this.zzb == null) {
            this.zzb = new IdentityHashMap(1);
        }
        this.zzb.put(zzatbVar, obj);
        return this;
    }

    public final zzata zzb(zzatb zzatbVar) {
        if (this.zza.zzd().containsKey(zzatbVar)) {
            IdentityHashMap identityHashMap = new IdentityHashMap(this.zza.zzd());
            identityHashMap.remove(zzatbVar);
            this.zza = new zzatc(identityHashMap, null);
        }
        IdentityHashMap identityHashMap2 = this.zzb;
        if (identityHashMap2 != null) {
            identityHashMap2.remove(zzatbVar);
        }
        return this;
    }

    public final zzatc zzc() {
        if (this.zzb != null) {
            for (Map.Entry entry : this.zza.zzd().entrySet()) {
                if (!this.zzb.containsKey(entry.getKey())) {
                    this.zzb.put((zzatb) entry.getKey(), entry.getValue());
                }
            }
            this.zza = new zzatc(this.zzb, null);
            this.zzb = null;
        }
        return this.zza;
    }
}
